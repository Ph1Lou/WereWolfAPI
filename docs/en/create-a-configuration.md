# Create a configuration

A configuration is an option that the host enables or not in the menu. It works almost like a [scenario](create-a-scenario.md), but its key and values are in `@ConfigurationBasic`.

```java
@Configuration(config = @ConfigurationBasic(key = "mon_addon.configurations.brouillard.nom",
        loreKey = "mon_addon.configurations.brouillard.description",
        defaultValue = true,
        meetUpValue = false),
        timers = @Timer(key = "mon_addon.configurations.brouillard.timer", defaultValue = 300, meetUpValue = 120),
        configValues = @IntValue(key = "mon_addon.configurations.brouillard.distance",
                defaultValue = 50, meetUpValue = 30, step = 5, item = UniversalMaterial.ARROW))
public class Brouillard extends ListenerWerewolf {

    public Brouillard(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onNight(NightEvent event) {
        int distance = this.getGame().getConfig().getValue("mon_addon.configurations.brouillard.distance");
    }
}
```

- `timers` and `configValues` add settings linked to the configuration: durations and numbers.
- `configurations` adds sub-options, also with `@ConfigurationBasic`.
- `appearInMenu = false` hides the configuration from the menu.
- `incompatibleConfigs`: keys of the configurations that cannot be enabled at the same time.

If the configuration does not react to any event, the class can stay empty and extend nothing. Then test its value where you need it:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
