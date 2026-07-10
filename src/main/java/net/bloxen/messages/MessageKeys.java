package net.bloxen.messages;

/**
 * Canonical message keys, so call sites reference a constant instead of a stringly-typed key that can
 * drift from the catalog. One constant per template; keep this in step with {@code /messages/*.yml}.
 *
 * <p>Only a handful are shown here as the pattern — every module's messages get an entry as they migrate.
 */
public final class MessageKeys {

    private MessageKeys() {
    }

    /** The network prefix, auto-exposed to every template as {@code <prefix>}. */
    public static final String PREFIX = "core.prefix";

    // --- staff chat ---
    public static final String STAFFCHAT_FORMAT = "core.staffchat.format";
    public static final String STAFFCHAT_TOGGLED_ON = "core.staffchat.toggled-on";
    public static final String STAFFCHAT_TOGGLED_OFF = "core.staffchat.toggled-off";
    public static final String STAFFCHAT_PLAYERS_ONLY = "core.staffchat.players-only";

    // --- private messages ---
    public static final String MESSAGING_MUTED = "core.messaging.muted";

    // --- punishments ---
    public static final String PUNISH_MUTE_NOTIFY = "core.punishments.mute-notify";

    // --- maintenance ---
    public static final String MAINTENANCE_KICK = "core.maintenance.kick";
    public static final String MAINTENANCE_ENABLED = "core.maintenance.enabled";
    public static final String MAINTENANCE_DISABLED = "core.maintenance.disabled";
    public static final String MAINTENANCE_STATUS_ON = "core.maintenance.status-on";
    public static final String MAINTENANCE_STATUS_OFF = "core.maintenance.status-off";
    public static final String MAINTENANCE_SAVE_FAILED = "core.maintenance.save-failed";
}
