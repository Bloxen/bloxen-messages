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
        // core.messaging.muted starts with <prefix>; the rendered output must carry the Bloxen branding.
        // (The gradient serializes to per-character color spans, so assert on the prefix's gradient
        // colour rather than the literal word "Bloxen".)
        String out = plain(service(null).render(MessageKeys.MESSAGING_MUTED));
        assertTrue(out.contains("5e9bff"), out);
        assertTrue(out.contains("can't send private messages"), out);
    }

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
}
