# Crear un temporizador

## Con un rol, un escenario, un evento o una configuración

Un temporizador puede declararse directamente en la anotación de un rol, un escenario, un evento aleatorio o una configuración:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

Las duraciones están en segundos.

## Por separado

Un temporizador también puede tener su propia clase, que extiende `ListenerWerewolf` y lleva la anotación `@Timer`:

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

`onZero` es el evento que se lanza cuando el temporizador llega a cero. Su clase debe tener un constructor sin parámetros.

!!! warning "Atención"
    Un temporizador disminuye solo si `decrement` es verdadero. Con `decrementAfterRole`, empieza tras el anuncio de los roles. Con `decrementAfterTimer`, empieza después del temporizador cuya clave indiques.

!!! warning "Atención"
    El texto asociado a la clave del temporizador debe contener `&timer&` para mostrar su valor.
