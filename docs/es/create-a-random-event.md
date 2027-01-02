# Crear un evento aleatorio

Un evento aleatorio es una clase que extiende `ListenerWerewolf` y lleva la anotación `@RandomEvent`. El anfitrión ajusta su probabilidad en el menú, y el plugin decide al principio de la partida si está activo.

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
        // Se llama solo si el evento ha salido en el sorteo
    }
}
```

- `defaultValue` y `meetUpValue`: probabilidad en porcentaje, 1 por defecto.
- `timers`, `configValues` y `configurations` añaden ajustes, como en una [configuración](create-a-configuration.md).
