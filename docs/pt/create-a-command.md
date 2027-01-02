# Criar um comando

Um comando é uma classe. Existem três tipos. Como para os papéis, a anotação basta para registrá-lo.

## Comando de um papel

Para um jogador da partida que tem um papel específico. A classe implementa `ICommandRole` e leva a anotação `@RoleCommand`.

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

Com `requiredPower = true`, o comando só é possível se o jogador ainda tiver seu poder. O papel deve então implementar `IPower`.

## Comando de um jogador

Para um comando acessível também fora da partida. A classe implementa `ICommand` e leva a anotação `@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Comando de administração

A classe implementa `ICommand` e leva a anotação `@AdminCommand`. Os anfitriões têm acesso por padrão; adicione `moderatorAccess = true` para os moderadores.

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

## Deixar o plugin verificar os parâmetros

Declare os parâmetros com `args` e implemente `IParameterizedCommandRole`, ou `IParameterizedCommand` para os comandos de jogador e de administração. O plugin verifica os parâmetros, mostra as mensagens de erro e fornece os valores prontos para uso.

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
