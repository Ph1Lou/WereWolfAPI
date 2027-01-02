# Einen Befehl erstellen

Ein Befehl ist eine Klasse. Es gibt drei Arten. Wie bei den Rollen genügt die Annotation zum Registrieren.

## Befehl einer Rolle

Für einen Spieler der Partie, der eine bestimmte Rolle hat. Die Klasse implementiert `ICommandRole` und trägt die Annotation `@RoleCommand`.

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

Mit `requiredPower = true` ist der Befehl nur möglich, wenn der Spieler seine Kraft noch hat. Die Rolle muss dann `IPower` implementieren.

## Befehl eines Spielers

Für einen Befehl, der auch außerhalb der Partie verfügbar ist. Die Klasse implementiert `ICommand` und trägt die Annotation `@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Administrationsbefehl

Die Klasse implementiert `ICommand` und trägt die Annotation `@AdminCommand`. Hosts haben standardmäßig Zugriff; füge für Moderatoren `moderatorAccess = true` hinzu.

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

## Das Plugin die Parameter prüfen lassen

Gib die Parameter mit `args` an und implementiere `IParameterizedCommandRole`, oder `IParameterizedCommand` für Spieler- und Administrationsbefehle. Das Plugin prüft die Parameter, zeigt die Fehlermeldungen an und liefert dir gebrauchsfertige Werte.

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
