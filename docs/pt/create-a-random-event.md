# Criar um evento aleatório

Um evento aleatório é uma classe que estende `ListenerWerewolf` e leva a anotação `@RandomEvent`. O anfitrião ajusta sua probabilidade no menu, e o plugin decide no início da partida se ele está ativo.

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
        // Chamado somente se o evento foi sorteado
    }
}
```

- `defaultValue` e `meetUpValue`: probabilidade em porcentagem, 1 por padrão.
- `timers`, `configValues` e `configurations` adicionam ajustes, como para uma [configuração](create-a-configuration.md).
