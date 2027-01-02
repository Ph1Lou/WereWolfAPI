# 创建场景

场景是一个继承 `ListenerWerewolf` 并带有 `@Scenario` 注解的类。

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
        // 仅在场景启用时调用
    }
}
```

- `defaultValue`：场景默认启用。
- `meetUpValue`：场景在 MeetUp 配置中启用。
- `loreKey`：菜单中所显示描述的键。
- `incompatibleScenarios`：不能同时启用的场景的键。

`this.getGame()` 用于访问对局。
