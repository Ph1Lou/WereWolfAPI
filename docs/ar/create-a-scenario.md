# إنشاء سيناريو

السيناريو هو صنف يرث من `ListenerWerewolf` ويحمل التعليق التوضيحي `@Scenario`.

```java
@Scenario(key = "mon_addon.scenarios.mon_super_scenario",
        loreKey = "mon_addon.scenarios.mon_super_scenario_description",
        defaultValue = true,
        meetUpValue = true)
public class MonSuperScenario extends ListenerWerewolf {

    public MonSuperScenario(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onBlockBreak(PlayerBreakBlockEvent event) {
        // يُستدعى فقط عندما يكون السيناريو مفعّلًا
    }
}
```

- `defaultValue`: السيناريو مفعّل افتراضيًا.
- `meetUpValue`: السيناريو مفعّل في إعداد MeetUp.
- `loreKey`: مفتاح الوصف المعروض في القائمة.
- `incompatibleScenarios`: مفاتيح السيناريوهات التي لا يمكن تفعيلها في الوقت نفسه.

تتيح `this.getGame()` الوصول إلى المباراة.
