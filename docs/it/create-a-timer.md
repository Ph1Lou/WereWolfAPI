# Creare un timer

## Con un ruolo, uno scenario, un evento o una configurazione

Un timer può essere dichiarato direttamente nell'annotazione di un ruolo, di uno scenario, di un evento casuale o di una configurazione:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

Le durate sono in secondi.

## A parte

Un timer può anche avere una propria classe, che estende `ListenerWerewolf` e porta l'annotazione `@Timer`:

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

`onZero` è l'evento lanciato quando il timer arriva a zero. La sua classe deve avere un costruttore senza parametri.

!!! warning "Attenzione"
    Un timer diminuisce da solo se `decrement` è vero. Con `decrementAfterRole`, inizia dopo l'annuncio dei ruoli. Con `decrementAfterTimer`, inizia dopo il timer di cui date la chiave.

!!! warning "Attenzione"
    Il testo associato alla chiave del timer deve contenere `&timer&` per mostrarne il valore.
