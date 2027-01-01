# Create a timer

## With a role, a scenario, an event or a configuration

A timer can be declared directly in the annotation of a role, a scenario, a random event or a configuration:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

Durations are in seconds.

## On its own

A timer can also have its own class, which extends `ListenerWerewolf` and has the `@Timer` annotation:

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

`onZero` is the event fired when the timer reaches zero. Its class must have a constructor without parameters.

!!! warning "Warning"
    A timer counts down by itself if `decrement` is true. With `decrementAfterRole`, it starts after roles are announced. With `decrementAfterTimer`, it starts after the timer whose key you give.

!!! warning "Warning"
    The text linked to the timer's key must contain `&timer&` to show its value.
