# Créer une commande

Une commande est une classe. Il en existe trois sortes. Comme pour les rôles, l'annotation suffit à l'enregistrer.

## Commande d'un rôle

Pour un joueur de la partie qui a un rôle précis. La classe implémente `ICommandRole` et porte l'annotation
`@RoleCommand`.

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

Avec `requiredPower = true`, la commande n'est possible que si le joueur a encore son pouvoir. Le rôle doit alors
implémenter `IPower`.

## Commande d'un joueur

Pour une commande accessible aussi en dehors de la partie. La classe implémente `ICommand` et porte l'annotation
`@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Commande d'administration

La classe implémente `ICommand` et porte l'annotation `@AdminCommand`. Les hôtes y ont accès par défaut ; ajoutez
`moderatorAccess = true` pour les modérateurs.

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

## Laisser le plugin vérifier les paramètres

Déclarez les paramètres avec `args` et implémentez `IParameterizedCommandRole`, ou `IParameterizedCommand` pour les
commandes de joueur et d'administration. Le plugin vérifie les paramètres, affiche les messages d'erreur et vous donne les
valeurs prêtes à l'emploi.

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
