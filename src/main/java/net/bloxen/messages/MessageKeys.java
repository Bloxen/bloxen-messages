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
    public static final String PUNISH_BAN_SCREEN = "core.punishments.ban-screen";
    public static final String PUNISH_KICK_SCREEN = "core.punishments.kick-screen";
    public static final String PUNISH_MUTE_NOTIFY = "core.punishments.mute-notify";
    public static final String PUNISH_UNMUTE_NOTIFY = "core.punishments.unmute-notify";
    public static final String PUNISH_WARN_NOTIFY = "core.punishments.warn-notify";
    public static final String PUNISH_BROADCAST_BAN = "core.punishments.broadcast-ban";
    public static final String PUNISH_BROADCAST_MUTE = "core.punishments.broadcast-mute";
    public static final String PUNISH_BROADCAST_KICK = "core.punishments.broadcast-kick";
    public static final String PUNISH_BROADCAST_WARN = "core.punishments.broadcast-warn";
    public static final String PUNISH_BROADCAST_UNBAN = "core.punishments.broadcast-unban";
    public static final String PUNISH_BROADCAST_UNMUTE = "core.punishments.broadcast-unmute";
    public static final String PUNISH_TARGET_NOT_FOUND = "core.punishments.target-not-found";
    public static final String PUNISH_ALREADY_BANNED = "core.punishments.already-banned";
    public static final String PUNISH_NOT_BANNED = "core.punishments.not-banned";
    public static final String PUNISH_ALREADY_MUTED = "core.punishments.already-muted";
    public static final String PUNISH_NOT_MUTED = "core.punishments.not-muted";
    public static final String PUNISH_EXEMPT_MSG = "core.punishments.exempt";
    public static final String PUNISH_BAD_DURATION = "core.punishments.bad-duration";
    public static final String PUNISH_NO_IP = "core.punishments.no-ip";
    public static final String PUNISH_IP_TRACKING_DISABLED = "core.punishments.ip-tracking-disabled";
    public static final String PUNISH_IP_HISTORY_HEADER = "core.punishments.ip-history-header";
    public static final String PUNISH_DUPEIP_HEADER = "core.punishments.dupeip-header";
    public static final String PUNISH_CONFIRM = "core.punishments.confirm";
    public static final String PUNISH_ERROR_GENERIC = "core.punishments.error-generic";
    public static final String PUNISH_APPLY_FAILED = "core.punishments.apply-failed";
    public static final String PUNISH_REVOKE_FAILED = "core.punishments.revoke-failed";
    public static final String PUNISH_IPBAN_FAILED = "core.punishments.ipban-failed";
    public static final String PUNISH_HISTORY_HEADER = "core.punishments.history-header";
    public static final String PUNISH_HISTORY_EMPTY = "core.punishments.history-empty";
    public static final String PUNISH_HISTORY_ENTRY = "core.punishments.history-entry";
    public static final String PUNISH_HISTORY_STATUS_ACTIVE = "core.punishments.history-status-active";
    public static final String PUNISH_HISTORY_STATUS_INACTIVE = "core.punishments.history-status-inactive";
    public static final String PUNISH_IP_HISTORY_ENTRY = "core.punishments.ip-history-entry";
    public static final String PUNISH_DUPEIP_ENTRY = "core.punishments.dupeip-entry";
    public static final String PUNISH_DUPEIP_STATUS_ONLINE = "core.punishments.dupeip-status-online";
    public static final String PUNISH_DUPEIP_STATUS_OFFLINE = "core.punishments.dupeip-status-offline";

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

    // --- reports ---
    public static final String REPORTS_STAFF_FORMAT = "core.reports.staff-format";
    public static final String REPORTS_REPORTER_CONFIRM = "core.reports.reporter-confirm";
    public static final String REPORTS_TARGET_NOT_FOUND = "core.reports.target-not-found";
    public static final String REPORTS_ON_COOLDOWN = "core.reports.on-cooldown";
    public static final String REPORTS_BAD_REASON = "core.reports.bad-reason";
    public static final String REPORTS_PLAYERS_ONLY = "core.reports.players-only";
    public static final String REPORTS_ERROR_GENERIC = "core.reports.error-generic";
    public static final String REPORTS_SAVE_FAILED = "core.reports.save-failed";
    public static final String REPORTS_LIST_FAILED = "core.reports.list-failed";
    public static final String REPORTS_CLOSE_FAILED = "core.reports.close-failed";
    public static final String REPORTS_LIST_HEADER = "core.reports.list-header";
    public static final String REPORTS_LIST_ENTRY = "core.reports.list-entry";
    public static final String REPORTS_LIST_EMPTY = "core.reports.list-empty";
    public static final String REPORTS_CLOSED = "core.reports.closed";
    public static final String REPORTS_CLOSE_NOT_FOUND = "core.reports.close-not-found";
    public static final String REPORTS_CLOSE_BROADCAST = "core.reports.close-broadcast";

    // --- friends ---
    public static final String FRIENDS_NOT_FOUND = "core.friends.not-found";
    public static final String FRIENDS_CANNOT_SELF = "core.friends.cannot-self";
    public static final String FRIENDS_REQUEST_SENT = "core.friends.request-sent";
    public static final String FRIENDS_ALREADY_REQUESTED = "core.friends.already-requested";
    public static final String FRIENDS_ALREADY_FRIENDS = "core.friends.already-friends";
    public static final String FRIENDS_NOW_FRIENDS = "core.friends.now-friends";
    public static final String FRIENDS_REMOVED = "core.friends.removed";
    public static final String FRIENDS_NOT_FRIENDS = "core.friends.not-friends";
    public static final String FRIENDS_DENIED = "core.friends.denied";
    public static final String FRIENDS_NO_REQUEST = "core.friends.no-request";
    public static final String FRIENDS_NOTIFY_REQUEST = "core.friends.notify-request";
    public static final String FRIENDS_NOTIFY_ACCEPTED = "core.friends.notify-accepted";
    public static final String FRIENDS_PENDING_ON_JOIN = "core.friends.pending-on-join";
    public static final String FRIENDS_LIST_HEADER = "core.friends.list-header";
    public static final String FRIENDS_LIST_ONLINE = "core.friends.list-online";
    public static final String FRIENDS_LIST_OFFLINE = "core.friends.list-offline";
    public static final String FRIENDS_LIST_EMPTY = "core.friends.list-empty";
    public static final String FRIENDS_REQUESTS_HEADER = "core.friends.requests-header";
    public static final String FRIENDS_REQUESTS_ENTRY = "core.friends.requests-entry";
    public static final String FRIENDS_REQUESTS_EMPTY = "core.friends.requests-empty";
    public static final String FRIENDS_PLAYERS_ONLY = "core.friends.players-only";

    // --- linking ---
    public static final String LINK_ALREADY_LINKED = "core.linking.already-linked";
    public static final String LINK_CODE_GENERATED = "core.linking.code-generated";
    public static final String LINK_LINK_SUCCESS = "core.linking.link-success";
    public static final String LINK_UNLINKED = "core.linking.unlinked";
    public static final String LINK_NOT_LINKED = "core.linking.not-linked";
    public static final String LINK_COOLDOWN = "core.linking.cooldown";
    public static final String LINK_PLAYERS_ONLY_LINK = "core.linking.players-only-link";
    public static final String LINK_PLAYERS_ONLY_UNLINK = "core.linking.players-only-unlink";
    public static final String LINK_UNAVAILABLE = "core.linking.unavailable";
    public static final String LINK_FAILED = "core.linking.failed";
    public static final String LINK_CODE_FAILED = "core.linking.code-failed";
    public static final String LINK_UNLINK_FAILED = "core.linking.unlink-failed";
    public static final String LINK_UNLINK_FAILED_GENERIC = "core.linking.unlink-failed-generic";

    // --- economy ---
    public static final String ECON_BALANCE_SELF = "core.economy.balance-self";
    public static final String ECON_BALANCE_OTHER = "core.economy.balance-other";
    public static final String ECON_PAY_SENT = "core.economy.pay-sent";
    public static final String ECON_PAY_RECEIVED = "core.economy.pay-received";
    public static final String ECON_PAY_DISABLED = "core.economy.pay-disabled";
    public static final String ECON_PAY_INSUFFICIENT = "core.economy.pay-insufficient";
    public static final String ECON_PAY_SELF = "core.economy.pay-self";
    public static final String ECON_PAY_TOO_LITTLE = "core.economy.pay-too-little";
    public static final String ECON_PAY_TOO_MUCH = "core.economy.pay-too-much";
    public static final String ECON_PAY_FAILED = "core.economy.pay-failed";
    public static final String ECON_ADMIN_GAVE = "core.economy.admin-gave";
    public static final String ECON_ADMIN_TOOK = "core.economy.admin-took";
    public static final String ECON_ADMIN_SET = "core.economy.admin-set";
    public static final String ECON_ADMIN_TAKE_INSUFFICIENT = "core.economy.admin-take-insufficient";
    public static final String ECON_TOP_HEADER = "core.economy.top-header";
    public static final String ECON_TOP_LINE = "core.economy.top-line";
    public static final String ECON_TOP_EMPTY = "core.economy.top-empty";
    public static final String ECON_TARGET_NOT_FOUND = "core.economy.target-not-found";
    public static final String ECON_BAD_AMOUNT = "core.economy.bad-amount";
    public static final String ECON_PLAYERS_ONLY = "core.economy.players-only";
    public static final String ECON_NO_PERMISSION_OTHERS = "core.economy.no-permission-others";
    public static final String ECON_COMMAND_FAILED = "core.economy.command-failed";

    // --- global chat ---
    public static final String GLOBALCHAT_FORMAT = "core.globalchat.format";
    public static final String GLOBALCHAT_PLAYERS_ONLY = "core.globalchat.players-only";
    public static final String GLOBALCHAT_TOGGLED_ON = "core.globalchat.toggled-on";
    public static final String GLOBALCHAT_TOGGLED_OFF = "core.globalchat.toggled-off";
    public static final String GLOBALCHAT_UNAVAILABLE_HERE = "core.globalchat.unavailable-here";
    public static final String GLOBALCHAT_MUTED = "core.globalchat.muted";
    public static final String GLOBALCHAT_COOLDOWN = "core.globalchat.cooldown";
    public static final String GLOBALCHAT_RATE_LIMITED = "core.globalchat.rate-limited";
    public static final String GLOBALCHAT_REPEAT_BLOCKED = "core.globalchat.repeat-blocked";
    public static final String GLOBALCHAT_SIMILAR_BLOCKED = "core.globalchat.similar-blocked";
    public static final String GLOBALCHAT_CAPS_BLOCKED = "core.globalchat.caps-blocked";
    public static final String GLOBALCHAT_WORD_BLOCKED = "core.globalchat.word-blocked";
    public static final String GLOBALCHAT_LINK_BLOCKED = "core.globalchat.link-blocked";
    public static final String GLOBALCHAT_CHAT_LOCKED = "core.globalchat.chat-locked";
    public static final String GLOBALCHAT_CHAT_MUTED = "core.globalchat.chat-muted";
    public static final String GLOBALCHAT_NEWCOMER_BLOCKED = "core.globalchat.newcomer-blocked";
    public static final String GLOBALCHAT_LOCKED_BY_STAFF = "core.globalchat.locked-by-staff";
    public static final String GLOBALCHAT_UNLOCKED_BY_STAFF = "core.globalchat.unlocked-by-staff";
    public static final String GLOBALCHAT_LOCK_STATUS_LOCKED = "core.globalchat.lock-status-locked";
    public static final String GLOBALCHAT_LOCK_STATUS_UNLOCKED = "core.globalchat.lock-status-unlocked";

    // --- chat mute ---
    public static final String CHATMUTE_MUTED_BY_STAFF = "core.chatmute.muted-by-staff";
    public static final String CHATMUTE_UNMUTED_BY_STAFF = "core.chatmute.unmuted-by-staff";

    // --- chat toggle ---
    public static final String CHATTOGGLE_HIDDEN = "core.chattoggle.hidden";
    public static final String CHATTOGGLE_SHOWN = "core.chattoggle.shown";
    public static final String CHATTOGGLE_PLAYERS_ONLY = "core.chattoggle.players-only";

    // --- social spy ---
    public static final String SOCIALSPY_FORMAT = "core.socialspy.format";
    public static final String SOCIALSPY_TOGGLED_ON = "core.socialspy.toggled-on";
    public static final String SOCIALSPY_TOGGLED_OFF = "core.socialspy.toggled-off";
    public static final String SOCIALSPY_PLAYERS_ONLY = "core.socialspy.players-only";

    // --- vanish ---
    public static final String VANISH_ON = "core.vanish.vanished-on";
    public static final String VANISH_OFF = "core.vanish.vanished-off";
    public static final String VANISH_NOT_STAFF = "core.vanish.not-staff";
    public static final String VANISH_PLAYERS_ONLY = "core.vanish.players-only";

    // --- freeze ---
    public static final String FREEZE_FROZE = "core.freeze.froze";
    public static final String FREEZE_UNFROZE = "core.freeze.unfroze";
    public static final String FREEZE_NOT_ONLINE = "core.freeze.not-online";

    // --- staff mode ---
    public static final String STAFFMODE_ENABLED = "core.staffmode.enabled";
    public static final String STAFFMODE_DISABLED = "core.staffmode.disabled";
    public static final String STAFFMODE_PLAYERS_ONLY = "core.staffmode.players-only";

    // --- notes ---
    public static final String NOTES_ADDED = "core.notes.added";
    public static final String NOTES_TARGET_OFFLINE = "core.notes.target-offline";
    public static final String NOTES_EMPTY = "core.notes.empty";
    public static final String NOTES_TOO_LONG = "core.notes.too-long";
    public static final String NOTES_NO_NOTES = "core.notes.no-notes";
    public static final String NOTES_HEADER = "core.notes.header";
    public static final String NOTES_ENTRY = "core.notes.entry";
    public static final String NOTES_REMOVED = "core.notes.removed";
    public static final String NOTES_REMOVE_NOT_FOUND = "core.notes.remove-not-found";
    public static final String NOTES_ERROR_GENERIC = "core.notes.error-generic";

    // --- glist ---
    public static final String GLIST_HEADER = "core.glist.header";
    public static final String GLIST_SERVER_LINE = "core.glist.server-line";
    public static final String GLIST_EMPTY = "core.glist.empty";

    // --- stafflist ---
    public static final String STAFFLIST_HEADER = "core.stafflist.header";
    public static final String STAFFLIST_RANK_LINE = "core.stafflist.rank-line";
    public static final String STAFFLIST_EMPTY = "core.stafflist.empty";

    // --- player finder ---
    public static final String FIND_NOT_ONLINE = "core.playerfinder.not-online";
    public static final String FIND_ON_SERVER = "core.playerfinder.on-server";

    // --- queue ---
    public static final String QUEUE_JOINED = "core.queue.joined";
    public static final String QUEUE_ALREADY_QUEUED = "core.queue.already-queued";
    public static final String QUEUE_LEFT = "core.queue.left";
    public static final String QUEUE_NOT_QUEUED = "core.queue.not-queued";
    public static final String QUEUE_SENDING = "core.queue.sending";
    public static final String QUEUE_STATUS = "core.queue.status";
    public static final String QUEUE_PLAYERS_ONLY = "core.queue.players-only";
    public static final String QUEUE_LIST_HEADER = "core.queue.list-header";
    public static final String QUEUE_LIST_LINE = "core.queue.list-line";
    public static final String QUEUE_LIST_EMPTY = "core.queue.list-empty";
    public static final String QUEUE_ACTIONBAR_STARTING = "core.queue.actionbar.starting";
    public static final String QUEUE_ACTIONBAR_WAITING = "core.queue.actionbar.waiting";

    // --- send commands ---
    public static final String SEND_SERVER_PLAYERS_ONLY = "core.send.server-players-only";
    public static final String SEND_UNKNOWN_SERVER_SHORT = "core.send.unknown-server-short";
    public static final String SEND_UNKNOWN_SERVER = "core.send.unknown-server";
    public static final String SEND_SENDALL_CONFIRM = "core.send.sendall-confirm";
    public static final String SEND_SENT = "core.send.sent";
    public static final String SEND_NOT_ONLINE = "core.send.not-online";
    public static final String SEND_REQUESTED = "core.send.send-requested";
    public static final String SEND_SENDALL_NONE = "core.send.sendall-none";
    public static final String SEND_SENDALL_COMPLETE = "core.send.sendall-complete";
    public static final String SEND_SENDALL_PROGRESS = "core.send.sendall-progress";

    // --- /bloxen core commands ---
    public static final String COMMANDS_PING = "core.commands.ping";
    public static final String COMMANDS_MODULES = "core.commands.modules";
    public static final String COMMANDS_RELOADED_ALL = "core.commands.reloaded-all";
    public static final String COMMANDS_RELOADED_ALL_PARTIAL = "core.commands.reloaded-all-partial";
    public static final String COMMANDS_NO_SUCH_MODULE = "core.commands.no-such-module";
    public static final String COMMANDS_RELOADED = "core.commands.reloaded";
    public static final String COMMANDS_RECOVERED = "core.commands.recovered";
    public static final String COMMANDS_STILL_FAILED = "core.commands.still-failed";
    public static final String COMMANDS_STATUS = "core.commands.status";

    // --- rejoin ---
    public static final String REJOIN_PROMPT = "core.rejoin.prompt";
    public static final String REJOIN_SENDING = "core.rejoin.sending";
    public static final String REJOIN_NONE = "core.rejoin.none";
    public static final String REJOIN_UNAVAILABLE = "core.rejoin.unavailable";

    // --- progression ---
    public static final String PROGRESSION_LEVEL = "core.progression.level";
    public static final String PROGRESSION_LEVEL_OTHER = "core.progression.level-other";
    public static final String PROGRESSION_LEVEL_UP = "core.progression.level-up";
    public static final String PROGRESSION_STATS_HEADER = "core.progression.stats-header";
    public static final String PROGRESSION_STATS_ENTRY = "core.progression.stats-entry";
    public static final String PROGRESSION_STATS_EMPTY = "core.progression.stats-empty";
    public static final String PROGRESSION_LB_HEADER = "core.progression.lb-header";
    public static final String PROGRESSION_LB_ENTRY = "core.progression.lb-entry";
    public static final String PROGRESSION_LB_EMPTY = "core.progression.lb-empty";
    public static final String PROGRESSION_UNKNOWN_BOARD = "core.progression.unknown-board";
    public static final String PROGRESSION_PLAYERS_ONLY = "core.progression.players-only";
    public static final String PROGRESSION_PLAYER_NOT_FOUND = "core.progression.player-not-found";

    // --- announcements ---
    public static final String ANNOUNCEMENTS_TOGGLED_ON = "core.announcements.toggled-on";
    public static final String ANNOUNCEMENTS_TOGGLED_OFF = "core.announcements.toggled-off";
    public static final String ANNOUNCEMENTS_PLAYERS_ONLY = "core.announcements.players-only";

    // --- chat log ---
    public static final String CHATLOG_HEADER = "core.chatlog.header";
    public static final String CHATLOG_ENTRY = "core.chatlog.entry";
    public static final String CHATLOG_EMPTY = "core.chatlog.empty";

    // --- parties ---
    public static final String PARTIES_NOT_ONLINE = "core.parties.not-online";
    public static final String PARTIES_CANNOT_SELF = "core.parties.cannot-self";
    public static final String PARTIES_ONLY_LEADER = "core.parties.only-leader";
    public static final String PARTIES_NOT_IN_PARTY = "core.parties.not-in-party";
    public static final String PARTIES_MUTED = "core.parties.muted";
    public static final String PARTIES_ALREADY_IN_PARTY = "core.parties.already-in-party";
    public static final String PARTIES_YOU_ARE_IN_PARTY = "core.parties.you-are-in-party";
    public static final String PARTIES_INVITED = "core.parties.invited";
    public static final String PARTIES_INVITE_RECEIVED = "core.parties.invite-received";
    public static final String PARTIES_NO_INVITE = "core.parties.no-invite";
    public static final String PARTIES_INVITE_EXPIRED = "core.parties.invite-expired";
    public static final String PARTIES_JOINED = "core.parties.joined";
    public static final String PARTIES_LEFT = "core.parties.left";
    public static final String PARTIES_KICKED = "core.parties.kicked";
    public static final String PARTIES_NOT_IN_YOUR_PARTY = "core.parties.not-in-your-party";
    public static final String PARTIES_DISBANDED = "core.parties.disbanded";
    public static final String PARTIES_PROMOTED = "core.parties.promoted";
    public static final String PARTIES_QUEUED = "core.parties.queued";
    public static final String PARTIES_QUEUE_USAGE = "core.parties.queue-usage";
    public static final String PARTIES_LIST_HEADER = "core.parties.list-header";
    public static final String PARTIES_LIST_LEADER = "core.parties.list-leader";
    public static final String PARTIES_LIST_MEMBER = "core.parties.list-member";
    public static final String PARTIES_CHAT_FORMAT = "core.parties.chat-format";
    public static final String PARTIES_PLAYERS_ONLY = "core.parties.players-only";
    public static final String PARTIES_FOLLOW_PROMPT = "core.parties.follow-prompt";
    public static final String PARTIES_FOLLOW_SENDING = "core.parties.follow-sending";
    public static final String PARTIES_FOLLOW_ALREADY_THERE = "core.parties.follow-already-there";
    public static final String PARTIES_FOLLOW_LEADER_UNAVAILABLE = "core.parties.follow-leader-unavailable";
    public static final String PARTIES_FOLLOW_YOU_ARE_LEADER = "core.parties.follow-you-are-leader";
    public static final String PARTIES_FOLLOW_SERVER_UNAVAILABLE = "core.parties.follow-server-unavailable";
    public static final String PARTIES_FOLLOW_AUTO_ON = "core.parties.follow-auto-on";
    public static final String PARTIES_FOLLOW_AUTO_OFF = "core.parties.follow-auto-off";

    // --- tags ---
    public static final String TAGS_PLAYERS_ONLY = "core.tags.players-only";
    public static final String TAGS_CURRENT = "core.tags.current";
    public static final String TAGS_NONE = "core.tags.none";
    public static final String TAGS_LIST_HEADER = "core.tags.list-header";
    public static final String TAGS_LIST_ENTRY = "core.tags.list-entry";
    public static final String TAGS_OWNED_STATUS = "core.tags.owned-status";
    public static final String TAGS_LOCKED_STATUS = "core.tags.locked-status";
    public static final String TAGS_SET = "core.tags.set";
    public static final String TAGS_CLEARED = "core.tags.cleared";
    public static final String TAGS_UNKNOWN = "core.tags.unknown";
    public static final String TAGS_NO_PERMISSION = "core.tags.no-permission";
    public static final String TAGS_UNAVAILABLE = "core.tags.unavailable";
    public static final String TAGS_ERROR = "core.tags.error";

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

    // --- cosmetics ---
    public static final String COSMETICS_PLAYERS_ONLY = "core.cosmetics.players-only";
    public static final String COSMETICS_LIST_HEADER = "core.cosmetics.list-header";
    public static final String COSMETICS_LIST_CATEGORY = "core.cosmetics.list-category";
    public static final String COSMETICS_LIST_ENTRY = "core.cosmetics.list-entry";
    public static final String COSMETICS_OWNED_STATUS = "core.cosmetics.owned-status";
    public static final String COSMETICS_LOCKED_STATUS = "core.cosmetics.locked-status";
    public static final String COSMETICS_EQUIPPED_STATUS = "core.cosmetics.equipped-status";
    public static final String COSMETICS_EQUIPPED = "core.cosmetics.equipped";
    public static final String COSMETICS_ALREADY_EQUIPPED = "core.cosmetics.already-equipped";
    public static final String COSMETICS_UNEQUIPPED = "core.cosmetics.unequipped";
    public static final String COSMETICS_NOT_EQUIPPED = "core.cosmetics.not-equipped";
    public static final String COSMETICS_UNKNOWN = "core.cosmetics.unknown";
    public static final String COSMETICS_UNKNOWN_CATEGORY = "core.cosmetics.unknown-category";
    public static final String COSMETICS_NO_PERMISSION = "core.cosmetics.no-permission";
    public static final String COSMETICS_TARGET_NOT_FOUND = "core.cosmetics.target-not-found";
    public static final String COSMETICS_ADMIN_GRANTED = "core.cosmetics.admin-granted";
    public static final String COSMETICS_ADMIN_ALREADY_OWNED = "core.cosmetics.admin-already-owned";
    public static final String COSMETICS_ADMIN_REVOKED = "core.cosmetics.admin-revoked";
    public static final String COSMETICS_ADMIN_NOT_OWNED = "core.cosmetics.admin-not-owned";
    public static final String COSMETICS_ERROR = "core.cosmetics.error";
    // Phase G2 — Blox purchase path
    public static final String COSMETICS_PRICE_STATUS = "core.cosmetics.price-status";
    public static final String COSMETICS_BOUGHT = "core.cosmetics.bought";
    public static final String COSMETICS_BUY_INSUFFICIENT = "core.cosmetics.buy-insufficient";
    public static final String COSMETICS_NOT_FOR_SALE = "core.cosmetics.not-for-sale";
    public static final String COSMETICS_ALREADY_OWNED = "core.cosmetics.already-owned";

    // --- crates ---
    public static final String CRATES_PLAYERS_ONLY = "core.crates.players-only";
    public static final String CRATES_LIST_HEADER = "core.crates.list-header";
    public static final String CRATES_LIST_ENTRY = "core.crates.list-entry";
    public static final String CRATES_ODDS_HEADER = "core.crates.odds-header";
    public static final String CRATES_ODDS_ENTRY = "core.crates.odds-entry";
    public static final String CRATES_UNKNOWN = "core.crates.unknown";
    public static final String CRATES_NO_KEY = "core.crates.no-key";
    public static final String CRATES_EMPTY_CRATE = "core.crates.empty-crate";
    public static final String CRATES_OPENED = "core.crates.opened";
    public static final String CRATES_HISTORY_HEADER = "core.crates.history-header";
    public static final String CRATES_HISTORY_ENTRY = "core.crates.history-entry";
    public static final String CRATES_HISTORY_EMPTY = "core.crates.history-empty";
    public static final String CRATES_ADMIN_GAVE_KEY = "core.crates.admin-gave-key";
    public static final String CRATES_TARGET_NOT_FOUND = "core.crates.target-not-found";
    public static final String CRATES_BAD_AMOUNT = "core.crates.bad-amount";
    public static final String CRATES_ERROR = "core.crates.error";

    // --- shared command feedback ---
    // Several modules each carried their own copy of these, and the wording had already drifted.
    public static final String COMMON_NO_PERMISSION = "core.common.no-permission";
    public static final String COMMON_NO_PERMISSION_OTHERS = "core.common.no-permission-others";
    public static final String COMMON_PLAYERS_ONLY = "core.common.players-only";
    public static final String COMMON_CONSOLE_NEEDS_PLAYER = "core.common.console-needs-player";
    public static final String COMMON_PLAYER_NOT_ONLINE = "core.common.player-not-online";
    public static final String COMMON_USAGE = "core.common.usage";

    // --- gamemode shortcuts (/gmc /gms /gma /gmsp) ---
    public static final String GAMEMODE_SET_SELF = "core.gamemode.set-self";
    public static final String GAMEMODE_SET_OTHER = "core.gamemode.set-other";

    // --- inspect ---
    public static final String INSPECT_VIEWING = "core.inspect.viewing";

    // --- teleport ---
    public static final String TELEPORT_BAD_COORDINATES = "core.teleport.bad-coordinates";
    public static final String TELEPORT_COORDINATES_OUT_OF_RANGE = "core.teleport.coordinates-out-of-range";
    public static final String TELEPORT_UNKNOWN_WORLD = "core.teleport.unknown-world";
    public static final String TELEPORT_CONFIRM_MASS = "core.teleport.confirm-mass";
    public static final String TELEPORT_BROUGHT = "core.teleport.brought";
    public static final String TELEPORT_FAILED = "core.teleport.failed";
    public static final String TELEPORT_REFUSED = "core.teleport.refused";

    // --- replay playback ---
    public static final String REPLAY_INVALID_ID = "core.replay.invalid-id";
    public static final String REPLAY_NEEDS_PACKETEVENTS = "core.replay.needs-packetevents";
    public static final String REPLAY_NONE_PLAYING = "core.replay.none-playing";
    public static final String REPLAY_NONE_RECORDED = "core.replay.none-recorded";
    public static final String REPLAY_NONE_FOR_SUBJECT = "core.replay.none-for-subject";
    public static final String REPLAY_WORLD_MISSING = "core.replay.world-missing";
    public static final String REPLAY_WORLD_MISSING_CONTINUES = "core.replay.world-missing-continues";
    public static final String REPLAY_STARTED = "core.replay.started";
    public static final String REPLAY_PAUSED = "core.replay.paused";
    public static final String REPLAY_RESUMED = "core.replay.resumed";
    public static final String REPLAY_SPEED_SET = "core.replay.speed-set";
    public static final String REPLAY_SEEKED = "core.replay.seeked";
    public static final String REPLAY_STOPPED = "core.replay.stopped";

    // --- anticheat review ---
    public static final String ANTICHEAT_QUEUE_UNAVAILABLE = "core.anticheat.queue-unavailable";
    public static final String ANTICHEAT_NONE_PENDING = "core.anticheat.none-pending";
    public static final String ANTICHEAT_PENDING_HEADER = "core.anticheat.pending-header";
    public static final String ANTICHEAT_BAD_VERDICT = "core.anticheat.bad-verdict";
    public static final String ANTICHEAT_PENDING_NOT_A_VERDICT = "core.anticheat.pending-not-a-verdict";
    public static final String ANTICHEAT_NOT_PENDING = "core.anticheat.not-pending";
    public static final String ANTICHEAT_BAD_SELECTOR = "core.anticheat.bad-selector";
    public static final String ANTICHEAT_UNKNOWN_PLAYER = "core.anticheat.unknown-player";
    public static final String ANTICHEAT_NO_MATCH = "core.anticheat.no-match";
    public static final String ANTICHEAT_MARKED = "core.anticheat.marked";
    public static final String ANTICHEAT_VERDICT_FAILED = "core.anticheat.verdict-failed";
    public static final String ANTICHEAT_BAD_DURATION = "core.anticheat.bad-duration";
    public static final String ANTICHEAT_NO_FLAGS_IN_WINDOW = "core.anticheat.no-flags-in-window";
    public static final String ANTICHEAT_PRECISION_HEADER = "core.anticheat.precision-header";
    public static final String ANTICHEAT_PRECISION_UNAVAILABLE = "core.anticheat.precision-unavailable";

    // --- drain ---
    public static final String DRAIN_MODULE_DISABLED = "core.drain.module-disabled";
    public static final String DRAIN_NONE_DRAINED = "core.drain.none-drained";
    public static final String DRAIN_SERVER_DRAINING = "core.drain.server-draining";

    // --- onboarding ---
    public static final String ONBOARDING_UNKNOWN_STEP = "core.onboarding.unknown-step";
    public static final String ONBOARDING_COMPLETE = "core.onboarding.complete";
    public static final String ONBOARDING_STEP_COMPLETE = "core.onboarding.step-complete";
    public static final String ONBOARDING_REMAINING = "core.onboarding.remaining";

    // --- play again ---
    public static final String PLAYAGAIN_LEADER_ONLY = "core.playagain.leader-only";
    public static final String PLAYAGAIN_ENABLED = "core.playagain.enabled";
    public static final String PLAYAGAIN_DISABLED = "core.playagain.disabled";

    // --- queue (added alongside the existing queue keys) ---
    public static final String QUEUE_TYPE_UNAVAILABLE = "core.queue.type-unavailable";
    public static final String QUEUE_NO_ACCESS = "core.queue.no-access";
    public static final String QUEUE_ALREADY_PLAYING = "core.queue.already-playing";

    // --- reports ---
    public static final String REPORTS_UNKNOWN_VERDICT = "core.reports.unknown-verdict";

    // --- replay, load failures ---
    public static final String REPLAY_NOT_FOUND = "core.replay.not-found";
    public static final String REPLAY_READ_FAILED = "core.replay.read-failed";
    public static final String REPLAY_CORRUPT = "core.replay.corrupt";
    public static final String REPLAY_EMPTY = "core.replay.empty";

    // --- guard (recording and playback gates) ---
    public static final String GUARD_NO_PERMISSION_RECORD = "core.guard.no-permission-record";
    public static final String GUARD_RECORDER_DISABLED = "core.guard.recorder-disabled";
    public static final String GUARD_PLAYBACK_PLAYERS_ONLY = "core.guard.playback-players-only";
    public static final String GUARD_NO_PERMISSION_WATCH = "core.guard.no-permission-watch";

    // --- suspects ---
    public static final String SUSPECTS_PLAYERS_ONLY = "core.suspects.players-only";

    // --- vitals (/heal, /feed) ---
    public static final String VITALS_HEALED = "core.vitals.healed";
    public static final String VITALS_FED = "core.vitals.fed";
}
