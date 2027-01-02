# Ein Szenario erstellen

Ein Szenario ist eine Klasse, die `ListenerWerewolf` erweitert und die Annotation `@Scenario` trägt.

```java
@Scenario(key = "mon_addon.scenarios.mon_super_scenario",
        loreKey = "mon_addon.scenarios.mon_super_scenario_description",
        defaultValue = true,
        meetUpValue = true)
public class MonSuperScenario extends ListenerWerewolf {

    public MonSuperScenario(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onBlockBreak(PlayerBreakBlockEvent event) {
        // Wird nur aufgerufen, wenn das Szenario aktiv ist
    }
}
```

- `defaultValue`: Das Szenario ist standardmäßig aktiv.
- `meetUpValue`: Das Szenario ist in der MeetUp-Konfiguration aktiv.
- `loreKey`: Schlüssel der im Menü angezeigten Beschreibung.
- `incompatibleScenarios`: Schlüssel der Szenarien, die nicht gleichzeitig aktiv sein können.

`this.getGame()` gibt Zugriff auf die Partie.
