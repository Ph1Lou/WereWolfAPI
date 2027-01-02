# Crear un escenario

Un escenario es una clase que extiende `ListenerWerewolf` y lleva la anotación `@Scenario`.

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
        // Se llama solo cuando el escenario está activo
    }
}
```

- `defaultValue`: el escenario está activo por defecto.
- `meetUpValue`: el escenario está activo en la configuración MeetUp.
- `loreKey`: clave de la descripción que se muestra en el menú.
- `incompatibleScenarios`: claves de los escenarios que no pueden estar activos a la vez.

`this.getGame()` da acceso a la partida.
