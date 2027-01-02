# الخطوات الأولى

## المتطلبات { #requirements }

- معرفة Java
- معرفة القراءة

## الخطوة 1: إنشاء المشروع { #step-1-create-the-project }

أنشئ مشروع Java تكون WereWolfAPI اعتماديته الوحيدة. لا تحتاج إلى Bukkit ولا إلى Spigot. باستخدام Maven:

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.Ph1Lou.WereWolfAPI</groupId>
    <artifactId>werewolfapi</artifactId>
    <version>master-SNAPSHOT</version>
    <scope>provided</scope>
</dependency>
```

## الخطوة 2: كتابة الصنف الرئيسي { #step-2-write-the-main-class }

يرث هذا الصنف من `WereWolfAddon` ويحمل التعليق التوضيحي `@ModuleWerewolf` المشروح في صفحة [المفاتيح](keys.md). لا يوجد ملف `plugin.yml`.

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {

    @Override
    public void onEnable() {
        GetWereWolfAPI ww = this.getWereWolfAPI();
    }
}
```

!!! info "معلومة مفيدة"
    تُستدعى `onEnable` عند تشغيل الخادم قبل اللعبة الأولى، وتُستدعى `onDisable` عند إيقافه. كلتاهما اختيارية. يبقى كائن `GetWereWolfAPI` نفسه حتى إعادة تشغيل الخادم.

## الخطوة 3: تثبيت الملحق { #step-3-install-the-addon }

ضع [إضافة LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) في مجلد `plugins` الخاص بالخادم، وضع ملف jar الخاص بملحقك في `plugins/WereWolfPlugin/addons`. ثم أعد تشغيل الخادم.

!!! info "معلومة مفيدة"
    توجد ملفات ملحقك (`getDataFolder()`) في مجلد يحمل بداية مفتاحه، وهو هنا `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "تحذير"
    لم يعد يُحمَّل أي ملحق صُنع لإصدار قديم ويحتوي على `plugin.yml`: يجب إعادة كتابته. لا يمكن لملحق أن يستخدم أصناف ملحق آخر.

يتوفر [ملحق نموذجي كامل](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon). التالي: [المفاتيح](keys.md).
