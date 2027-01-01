# Créer un timer

## Avec un rôle, un scénario, un événement ou une configuration

Un timer peut être déclaré directement dans l'annotation d'un rôle, d'un scénario, d'un événement aléatoire ou d'une
configuration :

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

Les durées sont en secondes.

## À part

Un timer peut aussi avoir sa propre classe, qui étend `ListenerWerewolf` et porte l'annotation `@Timer` :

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

`onZero` est l'événement lancé quand le timer arrive à zéro. Sa classe doit avoir un constructeur sans paramètre.

!!! warning "Attention"
    Un timer diminue tout seul si `decrement` est vrai. Avec `decrementAfterRole`, il commence après l'annonce des rôles.
    Avec `decrementAfterTimer`, il commence après le timer dont vous donnez la clef.

!!! warning "Attention"
    Le texte associé à la clef du timer doit contenir `&timer&` pour afficher sa valeur.
