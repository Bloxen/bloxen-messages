package net.bloxen.messages;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

import java.util.List;

/**
 * The default {@link MessageService}: looks a key up in a {@link MessageCatalog} and deserializes the
 * template with MiniMessage.
 *
 * <p>Every render also exposes a {@code <prefix>} tag, sourced from the catalog's prefix key (default
 * {@code core.prefix}), so any template can start with {@code <prefix>} to get the network branding —
 * replacing the ad-hoc {@code coreConfig.general.prefix + msg} concatenation scattered across modules.
 */
public final class MiniMessageMessageService implements MessageService {

    private static final System.Logger LOG = System.getLogger("bloxen-messages");
    private static final String DEFAULT_PREFIX_KEY = "core.prefix";

    private final MessageCatalog catalog;
    private final MiniMessage miniMessage;
    private final String prefixKey;

    public MiniMessageMessageService(MessageCatalog catalog) {
        this(catalog, MiniMessage.miniMessage(), DEFAULT_PREFIX_KEY);
    }

    public MiniMessageMessageService(MessageCatalog catalog, MiniMessage miniMessage, String prefixKey) {
        this.catalog = catalog;
        this.miniMessage = miniMessage;
        this.prefixKey = prefixKey;
        catalog.load();
    }

    @Override
    public Component render(String key, TagResolver... placeholders) {
        String template = catalog.string(key);
        if (template == null) {
            return missing(key);
        }
        return miniMessage.deserialize(template, withPrefix(placeholders));
    }

    @Override
    public List<Component> renderList(String key, TagResolver... placeholders) {
        if (!catalog.has(key)) {
            return List.of(missing(key));
        }
        TagResolver resolver = withPrefix(placeholders);
        return catalog.list(key).stream()
                .map(line -> (Component) miniMessage.deserialize(line, resolver))
                .toList();
    }

    @Override
    public boolean has(String key) {
        return catalog.has(key);
    }

    @Override
    public void reload() {
        catalog.load();
    }

    /** Bundles the caller's placeholders with the auto-injected {@code <prefix>} (when defined). */
    private TagResolver withPrefix(TagResolver... placeholders) {
        TagResolver caller = TagResolver.resolver(placeholders);
        String prefix = prefixKey == null ? null : catalog.string(prefixKey);
        if (prefix == null) {
            return caller;
        }
        // Caller placeholders LAST: MiniMessage lets the later of two resolvers with the same tag win, so an
        // explicit <prefix> from a call site beats the auto network prefix (e.g. globalchat uses <prefix>
        // for the sender's LuckPerms prefix). The network prefix is the fallback for the common case where a
        // template just wants the branding. Trusted admin copy, so parse it (it carries gradients/formatting).
        return TagResolver.resolver(Placeholder.parsed("prefix", prefix), caller);
    }

    private Component missing(String key) {
        LOG.log(System.Logger.Level.WARNING, "Missing message key: {0}", key);
        return miniMessage.deserialize("<red>⚠ missing message: <k>", Placeholder.unparsed("k", key));
    }
}
