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
    public static final String MESSAGING_PLAYERS_ONLY = "core.messaging.players-only";
    public static final String MESSAGING_TO_SENDER = "core.messaging.to-sender";
    public static final String MESSAGING_TO_RECEIVER = "core.messaging.to-receiver";
    public static final String MESSAGING_TARGET_OFFLINE = "core.messaging.target-offline";
    public static final String MESSAGING_CANNOT_MESSAGE_SELF = "core.messaging.cannot-message-self";
    public static final String MESSAGING_NO_REPLY_TARGET = "core.messaging.no-reply-target";
    public static final String MESSAGING_TARGET_MESSAGES_OFF = "core.messaging.target-messages-off";
    public static final String MESSAGING_TOGGLED_ON = "core.messaging.toggled-on";
    public static final String MESSAGING_TOGGLED_OFF = "core.messaging.toggled-off";
    public static final String MESSAGING_IGNORE_ADDED = "core.messaging.ignore-added";
    public static final String MESSAGING_IGNORE_ALREADY = "core.messaging.ignore-already";
    public static final String MESSAGING_IGNORE_REMOVED = "core.messaging.ignore-removed";
    public static final String MESSAGING_IGNORE_NOT_IGNORED = "core.messaging.ignore-not-ignored";
    public static final String MESSAGING_IGNORE_SELF = "core.messaging.ignore-self";
    public static final String MESSAGING_IGNORE_LIST_HEADER = "core.messaging.ignore-list-header";
    public static final String MESSAGING_IGNORE_LIST_ENTRY = "core.messaging.ignore-list-entry";
    public static final String MESSAGING_IGNORE_LIST_EMPTY = "core.messaging.ignore-list-empty";

    // --- punishments ---
    public static final String PUNISH_MUTE_NOTIFY = "core.punishments.mute-notify";

    // --- maintenance ---
    public static final String MAINTENANCE_KICK = "core.maintenance.kick";
    public static final String MAINTENANCE_ENABLED = "core.maintenance.enabled";
    public static final String MAINTENANCE_DISABLED = "core.maintenance.disabled";
    public static final String MAINTENANCE_STATUS_ON = "core.maintenance.status-on";
    public static final String MAINTENANCE_STATUS_OFF = "core.maintenance.status-off";
    public static final String MAINTENANCE_SAVE_FAILED = "core.maintenance.save-failed";

    // --- alerts ---
    public static final String ALERTS_FORMAT = "core.alerts.format";

    // --- clearchat ---
    public static final String CLEARCHAT_CLEARED = "core.clearchat.cleared";

    // --- motd ---
    public static final String MOTD_LINE1 = "core.motd.line1";
    public static final String MOTD_LINE2 = "core.motd.line2";
    public static final String MOTD_MAINTENANCE_LINE1 = "core.motd.maintenance-line1";
    public static final String MOTD_MAINTENANCE_LINE2 = "core.motd.maintenance-line2";

    // --- join/leave ---
    public static final String JOINLEAVE_JOIN = "core.joinleave.join";
    public static final String JOINLEAVE_QUIT = "core.joinleave.quit";
    public static final String JOINLEAVE_FIRST_JOIN = "core.joinleave.first-join";

    // --- mail ---
    public static final String MAIL_PLAYERS_ONLY = "core.mail.players-only";
    public static final String MAIL_SENT = "core.mail.sent";
    public static final String MAIL_TARGET_OFFLINE = "core.mail.target-offline";
    public static final String MAIL_CANNOT_MAIL_SELF = "core.mail.cannot-mail-self";
    public static final String MAIL_EMPTY = "core.mail.empty";
    public static final String MAIL_TOO_LONG = "core.mail.too-long";
    public static final String MAIL_MUTED = "core.mail.muted";
    public static final String MAIL_INBOX_EMPTY = "core.mail.inbox-empty";
    public static final String MAIL_INBOX_HEADER = "core.mail.inbox-header";
    public static final String MAIL_INBOX_ENTRY = "core.mail.inbox-entry";
    public static final String MAIL_CLEARED = "core.mail.cleared";
    public static final String MAIL_NEW_MAIL = "core.mail.new-mail";
    public static final String MAIL_UNREAD_ON_JOIN = "core.mail.unread-on-join";
}
