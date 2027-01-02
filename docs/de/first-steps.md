# Erste Schritte

## Voraussetzungen

- Java kennen
- Lesen können

## Schritt 1: das Projekt erstellen

Erstelle ein Java-Projekt mit WereWolfAPI als einziger Abhängigkeit. Du brauchst weder Bukkit noch Spigot. Mit Maven:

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

## Schritt 2: die Hauptklasse schreiben

Sie erweitert `WereWolfAddon` und trägt die Annotation `@ModuleWerewolf`, die auf der Seite [Die Schlüssel](keys.md) erklärt wird. Es gibt keine `plugin.yml`.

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

!!! info "Gut zu wissen"
    `onEnable` wird beim Start des Servers vor der ersten Partie aufgerufen, `onDisable` beim Stoppen. Beide sind optional. Die Instanz von `GetWereWolfAPI` bleibt bis zum Neustart des Servers dieselbe.

## Schritt 3: das Addon installieren

Lege das [Plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) in den Ordner `plugins` des Servers und die Jar-Datei deines Addons in `plugins/WereWolfPlugin/addons`. Starte den Server danach neu.

!!! info "Gut zu wissen"
    Die Dateien deines Addons (`getDataFolder()`) liegen in einem Ordner, der wie der Anfang seines Schlüssels heißt: hier `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Achtung"
    Ein Addon für eine ältere Version, mit einer `plugin.yml`, wird nicht mehr geladen: Es muss neu geschrieben werden. Ein Addon kann keine Klassen eines anderen Addons verwenden.

Es gibt ein [vollständiges Beispiel-Addon](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon). Weiter geht es mit: [die Schlüssel](keys.md).
