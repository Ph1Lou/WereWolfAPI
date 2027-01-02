# Creare un evento casuale

Un evento casuale è una classe che estende `ListenerWerewolf` e porta l'annotazione `@RandomEvent`. L'host ne regola la probabilità nel menu, e il plugin decide all'inizio della partita se è attivo.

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
        // Chiamato solo se l'evento è stato estratto
    }
}
```

- `defaultValue` e `meetUpValue`: probabilità in percentuale, 1 per impostazione predefinita.
- `timers`, `configValues` e `configurations` aggiungono impostazioni, come per una [configurazione](create-a-configuration.md).
