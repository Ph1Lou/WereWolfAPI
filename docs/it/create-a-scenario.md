# Creare uno scenario

Uno scenario è una classe che estende `ListenerWerewolf` e porta l'annotazione `@Scenario`.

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
        // Chiamato solo quando lo scenario è attivo
    }
}
```

- `defaultValue`: lo scenario è attivo per impostazione predefinita.
- `meetUpValue`: lo scenario è attivo nella configurazione MeetUp.
- `loreKey`: chiave della descrizione mostrata nel menu.
- `incompatibleScenarios`: chiavi degli scenari che non possono essere attivi insieme.

`this.getGame()` dà accesso alla partita.
