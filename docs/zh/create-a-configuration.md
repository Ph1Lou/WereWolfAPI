# 创建配置

配置是主持人可以在菜单中启用或禁用的选项。它的工作方式与[场景](create-a-scenario.md)几乎相同，但其键和值位于 `@ConfigurationBasic` 中。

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

- `timers` 和 `configValues` 添加与配置相关的设置：时长和数字。
- `configurations` 添加子选项，同样使用 `@ConfigurationBasic`。
- `appearInMenu = false` 会在菜单中隐藏该配置。
- `incompatibleConfigs`：不能同时启用的配置的键。

如果配置不响应任何事件，该类可以为空，也无需继承任何类。此时请在需要的地方检查其值：

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
