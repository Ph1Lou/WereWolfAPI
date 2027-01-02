# Создать случайное событие

Случайное событие — это класс, который расширяет `ListenerWerewolf` и имеет аннотацию `@RandomEvent`. Ведущий задаёт его вероятность в меню, а плагин в начале игры решает, активно ли оно.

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
        // Вызывается, только если событие выпало
    }
}
```

- `defaultValue` и `meetUpValue`: вероятность в процентах, по умолчанию 1.
- `timers`, `configValues` и `configurations` добавляют настройки, как и для [конфигурации](create-a-configuration.md).
