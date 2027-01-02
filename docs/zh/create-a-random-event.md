# 创建随机事件

随机事件是一个继承 `ListenerWerewolf` 并带有 `@RandomEvent` 注解的类。主持人在菜单中设置其概率，插件在对局开始时决定是否启用它。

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
        // 仅在抽中该事件时调用
    }
}
```

- `defaultValue` 和 `meetUpValue`：以百分比表示的概率，默认为 1。
- `timers`、`configValues` 和 `configurations` 添加设置，与[配置](create-a-configuration.md)相同。
