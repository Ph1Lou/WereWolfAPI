# Erste Schritte

## Voraussetzungen

- Java kennen
- Die Spigot-API kennen
- Lesen können

## Schritt 1: das Plugin erstellen

- Erstelle ein gewöhnliches Spigot-Plugin.
- Lade das [Plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) herunter, das dein Addon zum Starten braucht.

## Schritt 2: die Abhängigkeit angeben

Füge in der `plugin.yml` deines Plugins diese Zeilen hinzu:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "Gut zu wissen"
    WereWolfPlugin startet bei `STARTUP`, also vor der Erzeugung der Welt. Es wird daher empfohlen, auch das eigene Addon bei `STARTUP` zu laden.

!!! info "Gut zu wissen"
    Die zweite Zeile lädt dein Addon nach WereWolfPlugin und verhindert das Laden, wenn dieses Plugin fehlt.

## Schritt 3: die API abrufen

Jetzt ist es endlich so weit, das erste Objekt der API abzurufen, am besten in deinem `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "Gut zu wissen"
    Die Instanz von `GetWereWolfAPI` bleibt bis zum Neustart des Servers dieselbe.

Damit hast du alles, um mit der Entwicklung deines Addons zu beginnen. Weiter geht es mit: [die Schlüssel](keys.md).
