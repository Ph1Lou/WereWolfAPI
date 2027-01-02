# 创建命令

命令是一个类，共有三种。与角色一样，只需注解即可注册。

## 角色命令 { #role-command }

供对局中拥有特定角色的玩家使用。该类实现 `ICommandRole`，并带有 `@RoleCommand` 注解。

```java
@RoleCommand(key = "mon_addon.roles.barbapapa.command",
        roleKeys = "mon_addon.roles.barbapapa.display",
        argNumbers = 1,
        requiredPower = true)
public class CommandBarbapapa implements ICommandRole {

    @Override
    public void execute(WereWolfAPI game, IPlayerWW playerWW, String[] args) {
    }
}
```

设置 `requiredPower = true` 后，只有玩家仍拥有能力时才能使用该命令。此时角色必须实现 `IPower`。

## 玩家命令 { #player-command }

用于对局之外也可使用的命令。该类实现 `ICommand`，并带有 `@PlayerCommand` 注解。

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## 管理命令 { #admin-command }

该类实现 `ICommand`，并带有 `@AdminCommand` 注解。主持人默认可以使用；如需向管理员开放，请添加 `moderatorAccess = true`。

```java
@AdminCommand(key = "mon_addon.commands.admin.pause.command",
        descriptionKey = "mon_addon.commands.admin.pause.description",
        statesGame = {StateGame.START, StateGame.GAME},
        argNumbers = 0)
public class CommandPause implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## 让插件检查参数 { #letting-the-plugin-check-the-parameters }

用 `args` 声明参数并实现 `IParameterizedCommandRole`；玩家命令和管理命令则实现 `IParameterizedCommand`。插件会检查参数、显示错误信息，并提供可直接使用的值。

```java
@RoleCommand(key = "mon_addon.roles.barbapapa.command_cible",
        roleKeys = "mon_addon.roles.barbapapa.display",
        argNumbers = 1,
        args = @Params(players = @PlayerArg(index = 0, states = StatePlayer.ALIVE, excludeSelf = true)))
public class CommandCible implements IParameterizedCommandRole {

    @Override
    public void execute(WereWolfAPI game, IPlayerWW playerWW, CommandContext ctx) {
        IPlayerWW cible = ctx.player(0);
    }
}
```
