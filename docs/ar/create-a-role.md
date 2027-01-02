# إنشاء دور

## البنية { #structure }

الدور هو صنف يرث من:

- `RoleWereWolf` لدور مستذئب؛
- `RoleImpl` لدور قروي؛
- `RoleNeutral` لدور محايد.

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF)
public class Barbapapa extends RoleWereWolf {

    public Barbapapa(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(this.game, this)
                .setDescription(this.game.translate("mon_addon.roles.barbapapa.description"))
                .build();
    }

    @Override
    public void recoverPower() {
        // القدرات الممنوحة عند إعلان الأدوار، ما عدا العناصر وتأثيرات الجرعات
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // تأثيرات الجرعات الممنوحة عند إعلان الأدوار
    }
}
```

- تُستدعى `getDescription` عند طلب وصف الدور. ويتولى `DescriptionBuilder` تنسيقه.
- تُستدعى `recoverPower` عند إعلان الأدوار، لكل القدرات ما عدا تأثيرات الجرعات: قلوب إضافية، أو أمر يجب تنفيذه خلال بضع دقائق…
- تُستدعى `recoverPotionEffect` عند إعلان الأدوار، لتأثيرات الجرعات.

!!! danger "تنبيه"
    تعيد `this.getPlayerWW()` اللاعب الذي يملك هذا الدور حتى لو كان غير متصل. تعيد `getOnlinePlayer()` اللاعب المتصل أو `null`: لا تحتفظ به أبدًا في حقل.

!!! info "معلومة مفيدة"
    صنف الدور هو مستمع: يمكنك استقبال الأحداث فيه باستخدام `@GameEventHandler`.

## تسجيل الدور { #registering-the-role }

يكفي التعليق التوضيحي `@Role`: تجد الإضافة صنفك وحدها.

!!! warning "تنبيه"
    يجب أن تكون الأدوار في الحزمة نفسها التي فيها الصنف الرئيسي لإضافتك، أو في إحدى حزمها الفرعية.

يقبل `@Role` أيضًا إعدادات، مثل الأدوار المطلوبة أو غير المتوافقة (`requireRoles`، `incompatibleRoles`)، والهالة الافتراضية (`defaultAura`)، و[المؤقتات](create-a-timer.md) أو [الإعدادات](create-a-configuration.md).

## منح عناصر عند إعلان الأدوار { #giving-items-when-roles-are-announced }

في مجلد `resources` الخاص بإضافتك، أنشئ الملفين `stuffRole.yml` و`stuffMeetUp.yml`. على سبيل المثال:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

يُحمَّل `stuffRole.yml` افتراضيًا، ويُحمَّل `stuffMeetUp.yml` عند الضغط على زر MeetUp في قائمة العتاد.

!!! info "معلومة مفيدة"
    يمكنك توليد هذه الملفات داخل اللعبة: shift مع النقر على دورك، ثم العتاد. احفظ بعد ذلك بقائمة Save. توجد النتيجة في `plugins/WereWolfPlugin/stuffs`.
