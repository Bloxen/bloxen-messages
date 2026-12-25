package net.bloxen.messages;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Pulls the catalogue from a URL — the repo copy, typically — into a local cache file that
 * {@link MessageCatalog} then layers like any other source. That is what lets a copy edit go live from
 * git without cutting a release or rebuilding a consumer.
 *
 * <p>Deliberately split from {@link MessageCatalog#load()}: loading stays local, synchronous and
 * always-succeeds, and the network only happens when someone asks for it. A reload that cannot reach
 * the network is therefore still a reload, not an outage.
 *
 * <p>Nothing is replaced until the body has been read whole, parsed as YAML, and confirmed to be a map.
 * The cache file is then swapped atomically. Any failure leaves the previous cache exactly as it was,
 * so a bad push or a truncated download costs nothing — the network keeps the last good copy.
 *
 * <p>Because this makes a push to the tracked ref land on production, point {@code url} at a ref you
 * control deliberately. It is off unless a consumer configures it.
 */
public final class RemoteCatalogSource {

    private static final System.Logger LOG = System.getLogger("bloxen-messages");

    /** Refuse anything larger; the catalogue is tens of KB and this guards against a wrong URL. */
    private static final int MAX_BYTES = 2 * 1024 * 1024;

    /** What a fetch did, so a command can tell an operator something true. */
    public enum Result {
        /** Downloaded and the cache now differs from what it held. */
        UPDATED,
        /** Downloaded successfully and it was byte-identical to the cache. */
        UNCHANGED,
        /** Could not fetch or the body was not usable. The previous cache is intact. */
        FAILED
    }

    private final URI url;
    private final Path cacheFile;
    private final Duration timeout;

    public RemoteCatalogSource(URI url, Path cacheFile, Duration timeout) {
        this.url = url;
        this.cacheFile = cacheFile;
        this.timeout = timeout;
    }

    /** Where the fetched copy is cached. Feed this to {@link MessageCatalog} as a layer. */
    public Path cacheFile() {
        return cacheFile;
    }

    /**
     * Downloads and caches the catalogue. Blocking — call it off whatever thread must not stall, and
     * reload the catalogue afterwards to pick the result up.
     */
    public Result fetch() {
        try (HttpClient client = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build()) {

            HttpRequest request = HttpRequest.newBuilder(url)
                    .timeout(timeout)
                    .header("Accept", "text/plain, application/x-yaml, */*")
                    .GET()
                    .build();

            // The timeout of the request ends at the headers; this one also covers a body that stalls.
            var pending = client.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray());
            HttpResponse<byte[]> response;
            try {
                response = pending.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
            } finally {
                pending.cancel(true); // or closing the client waits for the download anyway
            }
            if (response.statusCode() != 200) {
                LOG.log(System.Logger.Level.WARNING,
                        "Remote catalog fetch returned HTTP {0} from {1}; keeping the cached copy",
                        response.statusCode(), url);
                return Result.FAILED;
            }
            return accept(response.body());
        } catch (Exception e) {
            LOG.log(System.Logger.Level.WARNING,
                    "Remote catalog fetch from " + url + " failed; keeping the cached copy", e);
            return Result.FAILED;
        }
    }

    /**
     * Validates a downloaded body and swaps it into the cache atomically.
     *
     * <p>Package-private so the validation and replace semantics — the part worth being sure about —
     * can be tested without a network.
     */
    Result accept(byte[] body) {
        if (body == null || body.length == 0) {
            LOG.log(System.Logger.Level.WARNING, "Remote catalog from {0} was empty; keeping the cached copy", url);
            return Result.FAILED;
        }
        if (body.length > MAX_BYTES) {
            LOG.log(System.Logger.Level.WARNING,
                    "Remote catalog from {0} was {1} bytes, over the {2} byte limit; keeping the cached copy",
                    url, body.length, MAX_BYTES);
            return Result.FAILED;
        }
        // Parse before writing: a half-written or HTML error page must never become the catalogue.
        try {
            Object parsed = MessageCatalog.yaml().load(new String(body, StandardCharsets.UTF_8));
            if (!(parsed instanceof Map<?, ?> map) || map.isEmpty()) {
                LOG.log(System.Logger.Level.WARNING,
                        "Remote catalog from {0} did not parse as a non-empty YAML map; keeping the cached copy", url);
                return Result.FAILED;
            }
        } catch (Exception e) {
            LOG.log(System.Logger.Level.WARNING, "Remote catalog from " + url + " is not valid YAML; keeping the cached copy", e);
            return Result.FAILED;
        }

        try {
            boolean changed = !Files.exists(cacheFile) || !java.util.Arrays.equals(Files.readAllBytes(cacheFile), body);
            if (!changed) {
                return Result.UNCHANGED;
            }
            Path parent = cacheFile.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Path temp = Files.createTempFile(parent, "catalog", ".tmp");
            Files.write(temp, body);
            try {
                Files.move(temp, cacheFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (java.nio.file.AtomicMoveNotSupportedException e) {
                Files.move(temp, cacheFile, StandardCopyOption.REPLACE_EXISTING);
            }
            LOG.log(System.Logger.Level.INFO, "Remote catalog updated from {0}", url);
            return Result.UPDATED;
        } catch (Exception e) {
            LOG.log(System.Logger.Level.ERROR, "Could not write the remote catalog cache " + cacheFile, e);
            return Result.FAILED;
        }
    }

    /** Reads the cached copy, or null when nothing has been cached yet. */
    public InputStream openCache() {
        try {
            return Files.isReadable(cacheFile) ? Files.newInputStream(cacheFile) : null;
        } catch (Exception e) {
            return null;
        }
    }
}
