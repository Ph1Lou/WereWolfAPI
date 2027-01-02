# Create a command

A command is a class. There are three kinds. As with roles, the annotation is enough to register it.

## Role command

For a player in the game who has a given role. The class implements `ICommandRole` and has the `@RoleCommand` annotation.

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

With `requiredPower = true`, the command can only be used if the player still has their power. The role must then implement `IPower`.

## Player command

For a command that can also be used outside the game. The class implements `ICommand` and has the `@PlayerCommand` annotation.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Admin command

The class implements `ICommand` and has the `@AdminCommand` annotation. Hosts have access to it by default; add `moderatorAccess = true` for moderators.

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

## Letting the plugin check the parameters

Declare the parameters with `args` and implement `IParameterizedCommandRole`, or `IParameterizedCommand` for player and admin commands. The plugin checks the parameters, shows the error messages and gives you values that are ready to use.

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
