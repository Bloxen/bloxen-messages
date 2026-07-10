package net.bloxen.messages;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

import java.util.List;

/**
 * The single entry point plugins use to turn a message <em>key</em> into a ready-to-send Adventure
 * {@link Component}. The template behind each key lives in the shared catalog (the one source of truth);
 * rendering happens locally, in the calling plugin, with that plugin's own runtime placeholders.
 *
 * <p>Deliberately platform-agnostic: it returns {@link Component}, which every Bloxen target
 * ({@code Velocity}, {@code Paper}, {@code Folia}) can send via {@code audience.sendMessage(...)}. That's
 * why one library serves the proxy and the backends without a runtime dependency between them.
 *
 * <p>Obtain an instance once (e.g. bind it in Guice) and inject it wherever text is produced.
 */
public interface MessageService {

    /**
     * Renders a single-line message. Unknown keys never throw — they return a visible
     * {@code missing message} marker and log a warning, so a typo is obvious in-game rather than an NPE.
     *
     * @param key          dotted catalog key, e.g. {@code core.staffchat.format}
     * @param placeholders values for the template's tags (build them with {@link Placeholders})
     */
    Component render(String key, TagResolver... placeholders);

    /**
     * Renders a multi-line message (a YAML list value) to one {@link Component} per line — for inventory
     * lore, {@code /help} bodies, list commands, etc. A scalar value yields a single-element list.
     */
    List<Component> renderList(String key, TagResolver... placeholders);

    /** Whether the catalog currently defines {@code key} (default or override). */
    boolean has(String key);

    /**
     * Re-reads the catalog (bundled defaults + on-disk overrides). Wire this to {@code /reload} and,
     * if you want live edits network-wide, to a Redis {@code messages:reload} push.
     */
    void reload();
}
