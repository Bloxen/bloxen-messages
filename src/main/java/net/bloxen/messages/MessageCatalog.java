package net.bloxen.messages;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Holds the message templates: the <b>canonical defaults</b> bundled in this library (the source of
 * truth, versioned in git) with an optional <b>on-disk override file</b> layered on top so an operator
 * can tweak copy on a single server without a redeploy.
 *
 * <p>Nested YAML is flattened to dotted keys, so
 * <pre>{@code
 * core:
 *   staffchat:
 *     format: "..."
 * }</pre>
 * is addressed as {@code core.staffchat.format}. Loading is reload-safe: a broken override file is
 * logged and skipped, leaving the last good state intact.
 */
public final class MessageCatalog {

    private static final System.Logger LOG = System.getLogger("bloxen-messages");

    /** Classpath resources holding the canonical defaults, e.g. {@code /messages/core.yml}. */
    private final List<String> defaultResources;
    /** Optional on-disk overrides layered over the defaults; {@code null} to disable. */
    private final Path overrideFile;
    /**
     * Optional cache of a remotely-fetched catalogue (see {@link RemoteCatalogSource}), layered between
     * the bundled defaults and {@link #overrideFile}. Network-wide copy sits above the jar's defaults;
     * the operator's local file still wins, so one server can always be tweaked in isolation.
     */
    private final Path remoteCacheFile;

    /** Flat dotted-key -> value (String or {@code List<String>}). Swapped wholesale on reload. */
    private volatile Map<String, Object> entries = Map.of();

    public MessageCatalog(List<String> defaultResources, Path overrideFile) {
        this(defaultResources, null, overrideFile);
    }

    /**
     * @param remoteCacheFile cache written by {@link RemoteCatalogSource}, or {@code null} for local-only
     */
    public MessageCatalog(List<String> defaultResources, Path remoteCacheFile, Path overrideFile) {
        this.defaultResources = List.copyOf(defaultResources);
        this.remoteCacheFile = remoteCacheFile;
        this.overrideFile = overrideFile;
    }

    /** (Re)loads defaults then overrides into a fresh map and atomically swaps it in. */
    public void load() {
        Map<String, Object> merged = new LinkedHashMap<>();
        for (String resource : defaultResources) {
            try (InputStream in = MessageCatalog.class.getResourceAsStream(resource)) {
                if (in == null) {
                    LOG.log(System.Logger.Level.WARNING, "Bundled catalog resource not found: {0}", resource);
                    continue;
                }
                flatten(yaml().load(in), "", merged);
            } catch (Exception e) {
                LOG.log(System.Logger.Level.ERROR, "Failed to read bundled catalog " + resource, e);
            }
        }
        layer(remoteCacheFile, merged, "remote catalog cache");
        if (overrideFile != null && Files.isReadable(overrideFile)) {
            try (InputStream in = Files.newInputStream(overrideFile)) {
                flatten(yaml().load(in), "", merged); // overrides shadow defaults for the same key
            } catch (Exception e) {
                // Keep the defaults rather than crash: a bad override must not blank out every message.
                LOG.log(System.Logger.Level.ERROR, "Ignoring unreadable override file " + overrideFile, e);
            }
        }
        this.entries = merged;
    }

    /** The template for {@code key}, or {@code null} if undefined. A list value is joined with newlines. */
    public String string(String key) {
        Object value = entries.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof List<?> list) {
            return list.stream().map(String::valueOf).collect(Collectors.joining("\n"));
        }
        return String.valueOf(value);
    }

    /** The template lines for {@code key}. A scalar becomes a single-element list; unknown key -> empty. */
    public List<String> list(String key) {
        Object value = entries.get(key);
        if (value == null) {
            return List.of();
        }
        if (value instanceof List<?> list) {
            return list.stream().map(String::valueOf).toList();
        }
        return List.of(String.valueOf(value));
    }

    public boolean has(String key) {
        return entries.containsKey(key);
    }

    /**
     * Layers one optional on-disk file over what is already merged.
     *
     * <p>A broken file is logged and skipped rather than thrown: the whole point of layering is that a
     * bad edit costs you that layer, not every message on the server.
     */
    private static void layer(Path file, Map<String, Object> merged, String what) {
        if (file == null || !Files.isReadable(file)) {
            return;
        }
        try (InputStream in = Files.newInputStream(file)) {
            flatten(yaml().load(in), "", merged);
        } catch (Exception e) {
            LOG.log(System.Logger.Level.ERROR, "Ignoring unreadable " + what + " " + file, e);
        }
    }

    /** Plain data only: the SnakeYAML 1.33 of Velocity would otherwise build any class the file names. */
    static Yaml yaml() {
        return new Yaml(new SafeConstructor(new LoaderOptions()));
    }

    /** Recursively flattens a parsed YAML node into {@code out} under dotted keys. */
    @SuppressWarnings("unchecked")
    private static void flatten(Object node, String prefix, Map<String, Object> out) {
        if (node instanceof Map<?, ?> map) {
            for (Map.Entry<?, ?> entry : ((Map<Object, Object>) map).entrySet()) {
                String key = prefix.isEmpty() ? String.valueOf(entry.getKey())
                        : prefix + "." + entry.getKey();
                flatten(entry.getValue(), key, out);
            }
        } else if (String.valueOf(node).indexOf('\u00a7') >= 0) {
            // MiniMessage throws on a section sign, on every render: keep the line of the layer below instead.
            LOG.log(System.Logger.Level.ERROR,
                    "Ignoring {0}: it has legacy section-sign codes, use MiniMessage tags", prefix);
        } else if (node != null && !prefix.isEmpty()) {
            out.put(prefix, node); // leaf: String or List<String>
        }
    }
}
