# Create a scenario

A scenario is a class that extends `ListenerWerewolf` and has the `@Scenario` annotation.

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
        // Called only when the scenario is enabled
    }
}
```

- `defaultValue`: the scenario is enabled by default.
- `meetUpValue`: the scenario is enabled in the MeetUp configuration.
- `loreKey`: key of the description shown in the menu.
- `incompatibleScenarios`: keys of the scenarios that cannot be enabled at the same time.

`this.getGame()` gives access to the game.
