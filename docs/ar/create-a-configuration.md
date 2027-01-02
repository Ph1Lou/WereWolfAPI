# إنشاء إعداد

الإعداد هو خيار يفعّله المضيف أو لا يفعّله في القائمة. يعمل تقريبًا مثل [السيناريو](create-a-scenario.md)، لكن مفتاحه وقيمه في `@ConfigurationBasic`.

```java
@Configuration(config = @ConfigurationBasic(key = "mon_addon.configurations.brouillard.nom",
        loreKey = "mon_addon.configurations.brouillard.description",
        defaultValue = true,
        meetUpValue = false),
        timers = @Timer(key = "mon_addon.configurations.brouillard.timer", defaultValue = 300, meetUpValue = 120),
        configValues = @IntValue(key = "mon_addon.configurations.brouillard.distance",
                defaultValue = 50, meetUpValue = 30, step = 5, item = UniversalMaterial.ARROW))
public class Brouillard extends ListenerWerewolf {

    public Brouillard(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onNight(NightEvent event) {
        int distance = this.getGame().getConfig().getValue("mon_addon.configurations.brouillard.distance");
    }
}
```

- يضيف `timers` و`configValues` ضبطًا مرتبطًا بالإعداد: مددًا وأرقامًا.
- يضيف `configurations` خيارات فرعية، باستخدام `@ConfigurationBasic` أيضًا.
- يخفي `appearInMenu = false` الإعداد من القائمة.
- `incompatibleConfigs`: مفاتيح الإعدادات التي لا يمكن تفعيلها في الوقت نفسه.

إذا كان الإعداد لا يتفاعل مع أي حدث، فيمكن أن يبقى الصنف فارغًا وألا يرث من شيء. اختبر عندئذ قيمته حيث تحتاج إليها:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
