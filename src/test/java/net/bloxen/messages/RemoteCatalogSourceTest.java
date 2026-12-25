package net.bloxen.messages;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The part of the remote layer worth being certain about: what is accepted into the cache, and that a
 * rejected body leaves the previous cache untouched. Exercised without a network — the HTTP call is a
 * thin wrapper over this, and a test that needed the internet would be the flakiest thing in the suite.
 */
class RemoteCatalogSourceTest {

    private static final byte[] GOOD = """
            core:
              prefix: "<red>REMOTE</red> "
              messaging:
                muted: "<prefix>Remote muted line."
            """.getBytes(StandardCharsets.UTF_8);

    private RemoteCatalogSource source(Path cache) {
        return new RemoteCatalogSource(URI.create("https://example.invalid/core.yml"), cache, Duration.ofSeconds(5));
    }

    @Test
    void acceptsValidYamlAndCachesIt(@org.junit.jupiter.api.io.TempDir Path dir) throws Exception {
        Path cache = dir.resolve("remote.yml");
        assertEquals(RemoteCatalogSource.Result.UPDATED, source(cache).accept(GOOD));
        assertArrayEquals(GOOD, Files.readAllBytes(cache));
    }

    @Test
    void reportsUnchangedWhenTheBodyMatchesTheCache(@org.junit.jupiter.api.io.TempDir Path dir) {
        Path cache = dir.resolve("remote.yml");
        RemoteCatalogSource s = source(cache);
        assertEquals(RemoteCatalogSource.Result.UPDATED, s.accept(GOOD));
        assertEquals(RemoteCatalogSource.Result.UNCHANGED, s.accept(GOOD),
                "a second identical fetch should not report a change");
    }

    /**
     * The failure that actually happens in production: a proxy, a 404 page or a rate-limit notice comes
     * back as HTML with a 200. It must not become the catalogue.
     */
    @Test
    void rejectsAnHtmlErrorPageAndKeepsTheCache(@org.junit.jupiter.api.io.TempDir Path dir) throws Exception {
        Path cache = dir.resolve("remote.yml");
        RemoteCatalogSource s = source(cache);
        s.accept(GOOD);

        byte[] html = "<!DOCTYPE html><html><body>404 not found</body></html>".getBytes(StandardCharsets.UTF_8);
        assertEquals(RemoteCatalogSource.Result.FAILED, s.accept(html));
        assertArrayEquals(GOOD, Files.readAllBytes(cache), "a rejected body must leave the cache untouched");
    }

    @Test
    void rejectsEmptyAndMalformedBodies(@org.junit.jupiter.api.io.TempDir Path dir) throws Exception {
        Path cache = dir.resolve("remote.yml");
        RemoteCatalogSource s = source(cache);
        s.accept(GOOD);

        assertEquals(RemoteCatalogSource.Result.FAILED, s.accept(new byte[0]));
        assertEquals(RemoteCatalogSource.Result.FAILED, s.accept("   ".getBytes(StandardCharsets.UTF_8)));
        // Valid YAML, but a bare scalar rather than the map a catalogue must be.
        assertEquals(RemoteCatalogSource.Result.FAILED, s.accept("just a string".getBytes(StandardCharsets.UTF_8)));
        assertEquals(RemoteCatalogSource.Result.FAILED,
                s.accept("core:\n  bad: \"unterminated".getBytes(StandardCharsets.UTF_8)));

        assertArrayEquals(GOOD, Files.readAllBytes(cache), "no rejected body may disturb the cache");
    }

    @Test
    void aFirstFetchThatFailsLeavesNoCacheBehind(@org.junit.jupiter.api.io.TempDir Path dir) {
        Path cache = dir.resolve("remote.yml");
        assertEquals(RemoteCatalogSource.Result.FAILED, source(cache).accept("nope".getBytes(StandardCharsets.UTF_8)));
        assertFalse(Files.exists(cache), "a rejected first fetch must not create a half-written cache");
    }

    @Test
    void anUnreachableUrlFailsWithoutThrowing(@org.junit.jupiter.api.io.TempDir Path dir) {
        // .invalid never resolves (RFC 2606), so this exercises the real failure path quickly.
        RemoteCatalogSource s = new RemoteCatalogSource(
                URI.create("https://bloxen.invalid/core.yml"), dir.resolve("remote.yml"), Duration.ofSeconds(2));
        assertEquals(RemoteCatalogSource.Result.FAILED, s.fetch(),
                "an unreachable host must be a failed fetch, not an exception");
    }

    // --- how the layer behaves once the catalogue reads it ---------------------------------------

    @Test
    void remoteShadowsTheBundledDefaultButNotTheLocalOverride(@org.junit.jupiter.api.io.TempDir Path dir)
            throws Exception {
        Path remote = dir.resolve("remote.yml");
        Files.write(remote, GOOD);

        MessageCatalog remoteOnly = new MessageCatalog(List.of("/messages/core.yml"), remote, null);
        remoteOnly.load();
        assertEquals("Remote muted line.",
                remoteOnly.string(MessageKeys.MESSAGING_MUTED).replace("<prefix>", ""),
                "the remote copy should win over the jar's bundled default");

        // The operator's own file is the per-server escape hatch, so it has to beat the network.
        Path override = dir.resolve("messages-overrides.yml");
        Files.writeString(override, """
                core:
                  messaging:
                    muted: "<prefix>Local wins."
                """);
        MessageCatalog both = new MessageCatalog(List.of("/messages/core.yml"), remote, override);
        both.load();
        assertEquals("Local wins.", both.string(MessageKeys.MESSAGING_MUTED).replace("<prefix>", ""));
    }

    @Test
    void aMissingRemoteCacheIsSimplyNotALayer(@org.junit.jupiter.api.io.TempDir Path dir) {
        MessageCatalog catalog = new MessageCatalog(
                List.of("/messages/core.yml"), dir.resolve("never-fetched.yml"), null);
        catalog.load();
        assertTrue(catalog.has(MessageKeys.MESSAGING_MUTED),
                "with nothing cached the bundled defaults must still load");
    }

    /** Velocity ships SnakeYAML 1.33, whose default loader builds any Java class a document names. */
    @Test
    void aBodyThatNamesAJavaClassIsRejected(@org.junit.jupiter.api.io.TempDir Path dir) {
        Path cache = dir.resolve("remote.yml");
        byte[] body = "core:\n  prefix: !!java.util.concurrent.atomic.AtomicInteger [7]\n".getBytes(StandardCharsets.UTF_8);
        assertEquals(RemoteCatalogSource.Result.FAILED, source(cache).accept(body));
        assertFalse(Files.exists(cache));
    }

    @Test
    void aDownloadThatStallsHalfwayFailsAfterTheTimeout(@org.junit.jupiter.api.io.TempDir Path dir) throws Exception {
        var server = com.sun.net.httpserver.HttpServer.create(
                new java.net.InetSocketAddress(java.net.InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/", exchange -> {
            exchange.sendResponseHeaders(200, 1000);
            exchange.getResponseBody().write(GOOD);
            exchange.getResponseBody().flush(); // the rest never comes
        });
        server.start();
        try {
            RemoteCatalogSource s = new RemoteCatalogSource(
                    URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/core.yml"),
                    dir.resolve("remote.yml"), Duration.ofSeconds(1));
            assertEquals(RemoteCatalogSource.Result.FAILED,
                    org.junit.jupiter.api.Assertions.assertTimeoutPreemptively(Duration.ofSeconds(10), s::fetch));
        } finally {
            server.stop(0);
        }
    }
}
