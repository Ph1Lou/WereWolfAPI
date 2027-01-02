# Create a random event

A random event is a class that extends `ListenerWerewolf` and has the `@RandomEvent` annotation. The host sets its probability in the menu, and the plugin decides at the start of the game whether it is active.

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
        // Called only if the event was drawn
    }
}
```

- `defaultValue` and `meetUpValue`: probability as a percentage, 1 by default.
- `timers`, `configValues` and `configurations` add settings, as for a [configuration](create-a-configuration.md).
