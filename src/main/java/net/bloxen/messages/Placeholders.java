package net.bloxen.messages;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

/**
 * Helpers for building the placeholder values passed to {@link MessageService#render}.
 *
 * <p>Prefer {@link #of(String, String)} for anything a player controls (names, reasons, chat, party
 * names). It inserts the value <em>literally</em>, so a player typing {@code <red>} or a {@code <click>}
 * tag into a report reason can't inject formatting or actions into a staff-facing message — the same
 * MiniMessage-injection guard BloxenCore already applies with {@code Placeholder.unparsed}.
 */
public final class Placeholders {

    private Placeholders() {
    }

    /** Untrusted text — inserted literally, never interpreted as MiniMessage. Use this by default. */
    public static TagResolver of(String key, String value) {
        return Placeholder.unparsed(key, value == null ? "" : value);
    }

    /** Trusted text you intentionally want parsed as MiniMessage (a nested template, a prefix, …). */
    public static TagResolver parsed(String key, String value) {
        return Placeholder.parsed(key, value == null ? "" : value);
    }

    /** Inserts an already-rendered {@link Component} (e.g. a tag display) as the tag's value. */
    public static TagResolver component(String key, Component value) {
        return Placeholder.component(key, value);
    }
}
