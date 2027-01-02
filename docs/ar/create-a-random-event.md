# إنشاء حدث عشوائي

الحدث العشوائي هو صنف يرث من `ListenerWerewolf` ويحمل التعليق التوضيحي `@RandomEvent`. يضبط المضيف احتماله في القائمة، وتقرر الإضافة في بداية المباراة إن كان مفعّلًا.

```java
@RandomEvent(key = "mon_addon.random_events.eclipse.nom",
        loreKey = "mon_addon.random_events.eclipse.description",
        defaultValue = 5,
        meetUpValue = 5,
        timers = @Timer(key = "mon_addon.random_events.eclipse.timer", defaultValue = 300, meetUpValue = 180))
public class Eclipse extends ListenerWerewolf {

    public Eclipse(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onDay(DayEvent event) {
        // يُستدعى فقط إذا تم اختيار الحدث بالقرعة
    }
}
```

- `defaultValue` و`meetUpValue`: الاحتمال بالنسبة المئوية، 1 افتراضيًا.
- يضيف `timers` و`configValues` و`configurations` ضبطًا، كما في [الإعداد](create-a-configuration.md).
