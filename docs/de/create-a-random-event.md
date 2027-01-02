# Ein Zufallsereignis erstellen

Ein Zufallsereignis ist eine Klasse, die `ListenerWerewolf` erweitert und die Annotation `@RandomEvent` trägt. Der Host stellt die Wahrscheinlichkeit im Menü ein, und das Plugin entscheidet zu Beginn der Partie, ob es aktiv ist.

```java
@RandomEvent(key = "mon_addon.random_events.eclipse.nom",
        loreKey = "mon_addon.random_events.eclipse.description",
        defaultValue = 5,
        meetUpValue = 5,
        timers = @Timer(key = "mon_addon.random_events.eclipse.timer", defaultValue = 300, meetUpValue = 180))
public class Eclipse extends ListenerWerewolf {

    public Eclipse(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onDay(DayEvent event) {
        // Wird nur aufgerufen, wenn das Ereignis gezogen wurde
    }
}
```

- `defaultValue` und `meetUpValue`: Wahrscheinlichkeit in Prozent, standardmäßig 1.
- `timers`, `configValues` und `configurations` fügen Einstellungen hinzu, wie bei einer [Konfiguration](create-a-configuration.md).
