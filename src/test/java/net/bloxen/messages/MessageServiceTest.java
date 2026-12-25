package net.bloxen.messages;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises the render pipeline end-to-end against the real bundled {@code /messages/core.yml}: template
 * lookup, placeholder substitution, the auto {@code <prefix>}, on-disk override shadowing, injection
 * safety, and the never-throw behaviour for missing keys. Assertions serialize the rendered Component
 * back to MiniMessage so they read the actual output text.
 */
class MessageServiceTest {

    private static final MiniMessage MM = MiniMessage.miniMessage();

    private MessageService service(Path override) {
        return new MiniMessageMessageService(new MessageCatalog(List.of("/messages/core.yml"), override));
    }

    private static String plain(Component c) {
        // Serialize back to a MiniMessage string so we can assert on the literal content/tags.
        return MM.serialize(c);
    }

    /**
     * The text a player actually reads, with all styling dropped. Needed wherever an assertion is about
     * wording rather than markup: a gradient serializes to one colour span per character, so the word
     * it spells never appears as a substring of the MiniMessage form.
     *
     * <p>Flattened by hand rather than with {@code PlainTextComponentSerializer}, which lives in a
     * separate Adventure artifact. This library deliberately depends on almost nothing, and every
     * template here is plain text, so a six-line walk beats widening the dependency set for a test.
     */
    private static String words(Component c) {
        StringBuilder out = new StringBuilder();
        appendContent(c, out);
        return out.toString();
    }

    private static void appendContent(Component c, StringBuilder out) {
        if (c instanceof net.kyori.adventure.text.TextComponent text) {
            out.append(text.content());
        }
        for (Component child : c.children()) {
            appendContent(child, out);
        }
    }

    @Test
    void rendersTemplateWithPlaceholders() {
        Component line = service(null).render(MessageKeys.STAFFCHAT_FORMAT,
                Placeholders.of("server", "lobby-1"),
                Placeholders.of("sender", "Notch"),
                Placeholders.of("message", "hello team"));
        String out = plain(line);
        assertTrue(out.contains("lobby-1"), out);
        assertTrue(out.contains("Notch"), out);
        assertTrue(out.contains("hello team"), out);
    }

    @Test
    void autoPrefixIsAvailableToTemplates() {
        // core.messaging.muted starts with <prefix>, so the rendered output must carry the branding
        // as well as the message body.
        String out = words(service(null).render(MessageKeys.MESSAGING_MUTED));
        assertTrue(out.contains("CORE"), out);
        assertTrue(out.contains("can't send private messages"), out);
    }

    /** Global chat hands over the rank of the writer as {@code <prefix>}; the branding must not replace it. */
    @Test
    void aPrefixFromTheCallerWinsOverTheNetworkPrefix() {
        String out = words(service(null).render(MessageKeys.GLOBALCHAT_FORMAT,
                Placeholders.component("prefix", Component.text("[Admin] ")),
                Placeholders.of("suffix", ""),
                Placeholders.of("player", "Notch"),
                Placeholders.of("message", "hello")));
        assertEquals("[G] [Admin] Notch » hello", out);
    }

    /** The other half: a player without a rank gets no prefix at all, not the branding. */
    @Test
    void anEmptyPrefixFromTheCallerStaysEmpty() {
        String out = words(service(null).render(MessageKeys.GLOBALCHAT_FORMAT,
                Placeholders.component("prefix", Component.empty()),
                Placeholders.of("suffix", ""),
                Placeholders.of("player", "Notch"),
                Placeholders.of("message", "hello")));
        assertEquals("[G] Notch » hello", out);
    }

    /**
     * The catalogue is deserialized by MiniMessage and nothing handles legacy {@code &} codes, so an
     * {@code &}-coded value is not a styling choice — it reaches players as literal text. The prefix is
     * the worst place for that: 165 keys start with it.
     *
     * <p>Checks the rendered output rather than the raw YAML, because that is what a player sees, and
     * it stays true regardless of how the template was authored.
     */
    /**
     * Every constant must resolve. A key that exists in Java but not in the YAML is the worst kind of
     * failure here: it compiles, it ships, and it reaches players as a missing-message placeholder.
     */
    @Test
    void everyDeclaredKeyExistsInTheCatalogue() throws Exception {
        MessageService service = service(null);
        List<String> missing = new java.util.ArrayList<>();
        for (java.lang.reflect.Field field : MessageKeys.class.getDeclaredFields()) {
            if (field.getType() != String.class || !java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            String key = (String) field.get(null);
            if (!service.has(key)) {
                missing.add(field.getName() + " -> " + key);
            }
        }
        assertTrue(missing.isEmpty(), "MessageKeys constants with no entry in core.yml: " + missing);
    }

    @Test
    void noTemplateLeaksLegacyColourCodes() throws Exception {
        MessageService service = service(null);
        int checked = 0;

        // Every key the catalogue declares, not a sample: this library is pinned and shared, so one bad
        // value ships to the whole network at once. Keys MessageKeys names but core.yml does not carry
        // are skipped — the proxy legitimately ships some in its own overlay files.
        for (java.lang.reflect.Field field : MessageKeys.class.getDeclaredFields()) {
            if (field.getType() != String.class || !java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            String key = (String) field.get(null);
            if (!service.has(key)) {
                continue;
            }
            checked++;
            for (Component line : service.renderList(key,
                    Placeholders.of("server", "lobby-1"),
                    Placeholders.of("sender", "Notch"),
                    Placeholders.of("message", "hello team"))) {
                String out = words(line);
                assertFalse(LEGACY_CODE.matcher(out).find(),
                        key + " renders an unparsed legacy colour code — MiniMessage does not read '&': " + out);
            }
        }
        assertTrue(checked > 50, "expected to sweep the whole catalogue, only saw " + checked + " keys");
    }

    /** A legacy colour/format code, including the hex form {@code &#rrggbb}. */
    private static final java.util.regex.Pattern LEGACY_CODE =
            java.util.regex.Pattern.compile("&(#[0-9a-fA-F]{6}|[0-9a-fk-orA-FK-OR])");

    @Test
    void overrideFileShadowsTheDefault() throws Exception {
        Path override = Files.createTempFile("bloxen-msg-override", ".yml");
        Files.writeString(override, """
                core:
                  messaging:
                    muted: "<prefix><yellow>Custom muted line for THIS server.</yellow>"
                """);
        try {
            String out = plain(service(override).render(MessageKeys.MESSAGING_MUTED));
            assertTrue(out.contains("Custom muted line for THIS server."), out);
            assertFalse(out.contains("can't send private messages"), out);
        } finally {
            Files.deleteIfExists(override);
        }
    }

    @Test
    void untrustedPlaceholderCannotInjectFormatting() {
        // A player putting a MiniMessage tag into a value must NOT be parsed as formatting.
        Component line = service(null).render(MessageKeys.STAFFCHAT_FORMAT,
                Placeholders.of("server", "x"),
                Placeholders.of("sender", "x"),
                Placeholders.of("message", "<red><bold>hacked</bold></red>"));
        String out = plain(line);
        assertTrue(out.contains("hacked"), out);
        // Inserted literally: the serialized form escapes the leading angle bracket (\<red>) instead of
        // turning the player's input into a real red/bold child.
        assertTrue(out.contains("\\<red>"), out);
    }

    @Test
    void missingKeyIsMarkedNotThrown() {
        String out = plain(service(null).render("core.does.not.exist"));
        assertTrue(out.contains("missing message"), out);
        assertTrue(out.contains("core.does.not.exist"), out);
    }

    /** MiniMessage throws on a section sign, and a ban screen that throws lets the banned player in. */
    @Test
    void anOverrideWithSectionCodesFallsBackToTheDefault() throws Exception {
        Path override = Files.createTempFile("bloxen-msg-override", ".yml");
        Files.writeString(override, """
                core:
                  prefix: "\u00a7a[Bloxen] "
                  punishments:
                    ban-screen: "\u00a7cYou are banned: <reason>"
                  messaging:
                    muted: "<prefix>Custom muted line."
                """);
        try {
            MessageService service = service(override);
            assertEquals("CORE • Custom muted line.", words(service.render(MessageKeys.MESSAGING_MUTED)));
            assertTrue(words(service.render("core.punishments.ban-screen", Placeholders.of("reason", "xray")))
                    .contains("You are banned from the network"));
        } finally {
            Files.deleteIfExists(override);
        }
    }
}
