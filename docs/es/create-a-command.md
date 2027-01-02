# Crear un comando

Un comando es una clase. Hay tres tipos. Como con los roles, la anotación basta para registrarlo.

## Comando de un rol

Para un jugador de la partida que tiene un rol concreto. La clase implementa `ICommandRole` y lleva la anotación `@RoleCommand`.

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

Con `requiredPower = true`, el comando solo es posible si el jugador aún tiene su poder. El rol debe entonces implementar `IPower`.

## Comando de un jugador

Para un comando accesible también fuera de la partida. La clase implementa `ICommand` y lleva la anotación `@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Comando de administración

La clase implementa `ICommand` y lleva la anotación `@AdminCommand`. Los anfitriones tienen acceso por defecto; añade `moderatorAccess = true` para los moderadores.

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

## Dejar que el plugin compruebe los parámetros

Declara los parámetros con `args` e implementa `IParameterizedCommandRole`, o `IParameterizedCommand` para los comandos de jugador y de administración. El plugin comprueba los parámetros, muestra los mensajes de error y te da los valores listos para usar.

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
