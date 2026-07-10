# bloxen-messages

One source of truth for **every** player-facing string across the Bloxen network — the Velocity proxy,
the Paper/Folia backends, and the minigames — without turning text into a network-wide runtime
dependency.

> **This is a shared *library*, not the `BloxenMessage` plugin.**
> `BloxenMessage` (the `/discord`, `/store` plugin) stays as-is — it's for player-invoked info commands.
> `bloxen-messages` is a dependency each plugin compiles against to render its *own* operational text
> (staff chat, punishment notices, command feedback, GUIs, …) from a shared catalog.

## The model

- **Source of truth = a catalog** (`src/main/resources/messages/*.yml`), edited in this one repo.
- **Rendering stays local.** Each plugin calls `MessageService.render(key, placeholders…)` → an Adventure
  `Component` and sends it with its own runtime context (`<server>`, `<reason>`, `<duration>`, …). No
  cross-plugin runtime call, no single point of failure, no proxy↔backend coupling.
- **Platform-agnostic.** It returns `Component`, which every target sends via `audience.sendMessage(…)`.
  Adventure + SnakeYAML are `compileOnly` (both Velocity and Paper already ship them), so this library
  shades nothing.
- **Overridable per server.** An optional on-disk `messages-overrides.yml` shadows individual keys, so an
  operator can tweak copy on one server without a redeploy. Everything else falls through to the canonical
  default.
- **Reload-safe.** A broken override is logged and skipped (defaults survive); an unknown key renders a
  visible `⚠ missing message: <key>` marker instead of throwing.
- **Injection-safe.** `Placeholders.of(...)` inserts untrusted text (player names, chat, reasons) literally
  — a player can't smuggle `<click>`/`<red>` tags into a staff message.

## Catalog format

Nested YAML, addressed by dotted key. Any template may use `<prefix>` for the network branding.

```yaml
core:
  prefix: "<gradient:#5e9bff:#a86bff><bold>Bloxen</bold></gradient> <dark_gray>»</dark_gray> "
  staffchat:
    format: "<dark_aqua><bold>SC</bold></dark_aqua> <gray>[<server>]</gray> <aqua><sender></aqua> <dark_gray>»</dark_gray> <white><message></white>"
  messaging:
    muted: "<prefix><red>You are muted and can't send private messages.</red>"
```

## API

```java
public interface MessageService {
    Component       render(String key, TagResolver... placeholders);
    List<Component> renderList(String key, TagResolver... placeholders); // lore / multi-line
    boolean         has(String key);
    void            reload();
}
```

## Using it from a plugin

### Before (BloxenCore-Velocity, today)

Every string is a field on a per-module Configurate class, concatenated with the prefix ad hoc:

```java
// StaffChatConfig.java
public String format = "<dark_aqua><bold>SC</bold></dark_aqua> ... <white><message></white>";

// StaffChatModule.java
Component line = Text.mm(config.format,
        Text.placeholder("server", server),
        Text.placeholder("sender", sender),
        Text.placeholder("message", msg));

// MessagingModule.java
sender.sendMessage(system(config.muted)); // system() prepends coreConfig.general.prefix
```

### After

The template lives in the shared catalog; the call site pulls it by key:

```java
Component line = messages.render(MessageKeys.STAFFCHAT_FORMAT,
        Placeholders.of("server", server),
        Placeholders.of("sender", sender),
        Placeholders.of("message", msg));

// <prefix> is baked into the muted template, so no manual prepending
sender.sendMessage(messages.render(MessageKeys.MESSAGING_MUTED));
```

### Wiring (Guice, in BloxenCore) — one binding, works the same on Paper

```java
@Provides @Singleton
MessageService messageService(@DataDirectory Path dataDir) {
    MessageCatalog catalog = new MessageCatalog(
            List.of("/messages/core.yml"),                  // canonical defaults, bundled in this library
            dataDir.resolve("messages-overrides.yml"));     // optional local overrides (may not exist)
    return new MiniMessageMessageService(catalog);
}
```

Hook `reload()` to `/bloxen reload` and — if you want live edits network-wide — to a Redis
`messages:reload` push (BloxenCore already has the bus and reload plumbing), so updating the catalog
propagates instantly while nothing hard-depends on a live central service at send time.

## Consuming via JitPack

**Gradle (Velocity / minigames):**
```kotlin
repositories { maven("https://jitpack.io") }
dependencies { implementation("com.github.Bloxen:bloxen-messages:1.0.0") }
// shade it in: the bundled /messages/*.yml resources must be on the plugin's runtime classpath
```

**Maven (Paper backends):**
```xml
<repository><id>jitpack.io</id><url>https://jitpack.io</url></repository>
<dependency>
    <groupId>com.github.Bloxen</groupId>
    <artifactId>bloxen-messages</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Migration path

1. Publish this library (JitPack).
2. Move each module's strings from its `*Config.java` / `*.yml` into `messages/core.yml`, add a
   `MessageKeys` constant, and swap the call site to `messages.render(...)`. Do it module by module — the
   two systems coexist during the migration.
3. Point the backends and minigames at the same catalog as they're touched.

Build & test: `./gradlew build` (Java 21). The unit tests exercise render, the auto-prefix, override
shadowing, injection safety, and missing-key handling.
