# 创建计时器

## 与角色、场景、事件或配置一起使用 { #with-a-role-a-scenario-an-event-or-a-configuration }

计时器可以直接在角色、场景、随机事件或配置的注解中声明：

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

时长以秒为单位。

## 单独使用 { #on-its-own }

计时器也可以有自己的类，该类继承 `ListenerWerewolf` 并带有 `@Timer` 注解：

```java
@Timer(key = "mon_addon.timers.bordure",
        defaultValue = 60 * 60,
        meetUpValue = 30 * 60,
        decrement = true,
        onZero = BorderStartEvent.class)
public class BorderBegin extends ListenerWerewolf {

    public BorderBegin(WereWolfAPI game) {
        super(game);
    }
}
```

`onZero` 是计时器归零时触发的事件。其类必须有一个无参数的构造函数。

!!! warning "注意"
    如果 `decrement` 为 true，计时器会自动递减。使用 `decrementAfterRole` 时，它在公布角色后开始。使用 `decrementAfterTimer` 时，它在你指定键的计时器之后开始。

!!! warning "注意"
    与计时器的键关联的文本必须包含 `&timer&` 才能显示其值。
