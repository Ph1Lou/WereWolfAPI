# First steps

## Requirements

- Knowing Java
- Being able to read

## Step 1: create the project

Create a Java project with WereWolfAPI as its only dependency. You need neither Bukkit nor Spigot. With Maven:

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.Ph1Lou.WereWolfAPI</groupId>
    <artifactId>werewolfapi</artifactId>
    <version>master-SNAPSHOT</version>
    <scope>provided</scope>
</dependency>
```

## Step 2: write the main class

It extends `WereWolfAddon` and has the `@ModuleWerewolf` annotation, explained on the [Keys](keys.md) page. There is no `plugin.yml`.

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {

    @Override
    public void onEnable() {
        GetWereWolfAPI ww = this.getWereWolfAPI();
    }
}
```

!!! info "Good to know"
    `onEnable` is called when the server starts, before the first game, and `onDisable` when it stops. Both are optional. The `GetWereWolfAPI` instance stays the same until the server restarts.

## Step 3: install the addon

Put the [LG UHC plugin](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) in the server's `plugins` folder, and your addon's jar in `plugins/WereWolfPlugin/addons`. Then restart the server.

!!! info "Good to know"
    Your addon's files (`getDataFolder()`) are in a folder named after the beginning of its key: here `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Warning"
    An addon made for an older version, with a `plugin.yml`, is no longer loaded: it has to be rewritten. An addon cannot use the classes of another addon.

A [complete sample addon](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon) is available. Next: [keys](keys.md).
