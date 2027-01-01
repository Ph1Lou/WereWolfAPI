# Einen Timer erstellen

## Mit einer Rolle, einem Szenario, einem Ereignis oder einer Konfiguration

Ein Timer kann direkt in der Annotation einer Rolle, eines Szenarios, eines Zufallsereignisses oder einer Konfiguration angegeben werden:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

Die Dauern sind in Sekunden.

## Eigenständig

Ein Timer kann auch eine eigene Klasse haben, die `ListenerWerewolf` erweitert und die Annotation `@Timer` trägt:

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

`onZero` ist das Ereignis, das ausgelöst wird, wenn der Timer null erreicht. Seine Klasse muss einen Konstruktor ohne Parameter haben.

!!! warning "Achtung"
    Ein Timer läuft von selbst ab, wenn `decrement` wahr ist. Mit `decrementAfterRole` beginnt er nach der Bekanntgabe der Rollen. Mit `decrementAfterTimer` beginnt er nach dem Timer, dessen Schlüssel du angibst.

!!! warning "Achtung"
    Der Text zum Schlüssel des Timers muss `&timer&` enthalten, um dessen Wert anzuzeigen.
