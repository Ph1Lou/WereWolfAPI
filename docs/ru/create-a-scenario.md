# Создать сценарий

Сценарий — это класс, который расширяет `ListenerWerewolf` и имеет аннотацию `@Scenario`.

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
        // Вызывается, только когда сценарий включён
    }
}
```

- `defaultValue`: сценарий включён по умолчанию.
- `meetUpValue`: сценарий включён в конфигурации MeetUp.
- `loreKey`: ключ описания, которое показано в меню.
- `incompatibleScenarios`: ключи сценариев, которые нельзя включить одновременно.

`this.getGame()` даёт доступ к игре.
