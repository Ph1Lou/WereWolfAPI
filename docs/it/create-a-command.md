# Creare un comando

Un comando è una classe. Ne esistono tre tipi. Come per i ruoli, l'annotazione basta a registrarlo.

## Comando di un ruolo

Per un giocatore della partita che ha un ruolo preciso. La classe implementa `ICommandRole` e porta l'annotazione `@RoleCommand`.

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

Con `requiredPower = true`, il comando è possibile solo se il giocatore ha ancora il suo potere. Il ruolo deve allora implementare `IPower`.

## Comando di un giocatore

Per un comando accessibile anche fuori dalla partita. La classe implementa `ICommand` e porta l'annotazione `@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Comando di amministrazione

La classe implementa `ICommand` e porta l'annotazione `@AdminCommand`. Gli host vi hanno accesso per impostazione predefinita; aggiungete `moderatorAccess = true` per i moderatori.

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

## Lasciare che il plugin verifichi i parametri

Dichiarate i parametri con `args` e implementate `IParameterizedCommandRole`, oppure `IParameterizedCommand` per i comandi dei giocatori e di amministrazione. Il plugin verifica i parametri, mostra i messaggi di errore e vi dà i valori pronti all'uso.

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
