# Crear una configuración

Una configuración es una opción que el anfitrión activa o no en el menú. Funciona casi como un [escenario](create-a-scenario.md), pero su clave y sus valores están en `@ConfigurationBasic`.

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

- `timers` y `configValues` añaden ajustes ligados a la configuración: duraciones y números.
- `configurations` añade subopciones, también con `@ConfigurationBasic`.
- `appearInMenu = false` oculta la configuración del menú.
- `incompatibleConfigs`: claves de las configuraciones que no pueden estar activas a la vez.

Si la configuración no reacciona a ningún evento, la clase puede quedar vacía y no extender nada. Comprueba entonces su valor donde lo necesites:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
