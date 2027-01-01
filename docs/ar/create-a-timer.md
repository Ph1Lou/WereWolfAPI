# إنشاء مؤقت

## مع دور أو سيناريو أو حدث أو إعداد { #with-a-role-a-scenario-an-event-or-a-configuration }

يمكن التصريح بمؤقت مباشرة في التعليق التوضيحي لدور أو سيناريو أو حدث عشوائي أو إعداد:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

المدد بالثواني.

## بشكل مستقل { #on-its-own }

يمكن أن يكون للمؤقت صنف خاص به، يرث من `ListenerWerewolf` ويحمل التعليق التوضيحي `@Timer`:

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

`onZero` هو الحدث الذي يُطلق عندما يصل المؤقت إلى الصفر. يجب أن يكون لصنفه منشئ بلا معاملات.

!!! warning "تنبيه"
    يتناقص المؤقت وحده إذا كانت قيمة `decrement` صحيحة. مع `decrementAfterRole` يبدأ بعد إعلان الأدوار. ومع `decrementAfterTimer` يبدأ بعد المؤقت الذي تعطي مفتاحه.

!!! warning "تنبيه"
    يجب أن يحتوي النص المرتبط بمفتاح المؤقت على `&timer&` لعرض قيمته.
