# Создать таймер

## В составе роли, сценария, события или конфигурации { #with-a-role-a-scenario-an-event-or-a-configuration }

Таймер можно объявить прямо в аннотации роли, сценария, случайного события или конфигурации:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

Длительность указывается в секундах.

## Отдельно { #on-its-own }

У таймера может быть и собственный класс, который расширяет `ListenerWerewolf` и имеет аннотацию `@Timer`:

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

`onZero` — событие, которое запускается, когда таймер доходит до нуля. У его класса должен быть конструктор без параметров.

!!! warning "Внимание"
    Таймер уменьшается сам, если `decrement` равно true. С `decrementAfterRole` он начинается после объявления ролей. С `decrementAfterTimer` он начинается после таймера, ключ которого вы укажете.

!!! warning "Внимание"
    Текст, связанный с ключом таймера, должен содержать `&timer&`, чтобы показывать его значение.
