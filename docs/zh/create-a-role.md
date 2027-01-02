# 创建角色

## 结构 { #structure }

角色是一个类，它继承：

- `RoleWereWolf`，用于狼人角色；
- `RoleImpl`，用于村民角色；
- `RoleNeutral`，用于中立角色。

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF)
public class Barbapapa extends RoleWereWolf {

    public Barbapapa(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(this.game, this)
                .setDescription(this.game.translate("mon_addon.roles.barbapapa.description"))
                .build();
    }

    @Override
    public void recoverPower() {
        // 公布角色时获得的能力，不包括物品和药水效果
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // 公布角色时获得的药水效果
    }
}
```

- 请求角色描述时会调用 `getDescription`。`DescriptionBuilder` 负责排版。
- 公布角色时会调用 `recoverPower`，用于药水效果以外的所有能力：额外的心、需要在几分钟内执行的命令等。
- 公布角色时会调用 `recoverPotionEffect`，用于药水效果。

!!! danger "注意"
    `this.getPlayerWW()` 返回拥有该角色的玩家，即使其已离线。`getOnlinePlayer()` 返回在线玩家或 `null`：切勿将其保存在字段中。

!!! info "须知"
    角色类是监听器：你可以在其中用 `@GameEventHandler` 接收事件。

## 注册角色 { #registering-the-role }

只需 `@Role` 注解：插件会自动找到你的类。

!!! warning "注意"
    角色必须与插件主类位于同一个包中，或位于其子包中。

`@Role` 还接受一些设置，例如必需或不兼容的角色（`requireRoles`、`incompatibleRoles`）、默认光环（`defaultAura`）、[计时器](create-a-timer.md)或[配置](create-a-configuration.md)。

## 公布角色时给予物品 { #giving-items-when-roles-are-announced }

在插件的 `resources` 文件夹中创建 `stuffRole.yml` 和 `stuffMeetUp.yml` 文件。例如：

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

默认加载 `stuffRole.yml`；点击装备菜单中的 MeetUp 按钮时加载 `stuffMeetUp.yml`。

!!! info "须知"
    你可以在游戏中生成这些文件：按住 shift 点击你的角色，然后点击装备。再通过 Save 菜单保存。结果位于 `plugins/WereWolfPlugin/stuffs`。
