# المفاتيح

تستخدم إضافة LG UHC نظام مفاتيح لإدارة نصوصها وتسجيل الأدوار. كل النصوص مجمعة في ملف JSON واحد.

## مثال { #example }

```json
{
  "mon_addon": {
    "nom": "اسم فريد",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "يمكنك تغيير شكلك."
      }
    }
  }
}
```

## المبدأ { #how-it-works }

المفتاح هو المسار إلى قيمة، وتفصل النقاط بين أجزائه. في المثال أعلاه، مفتاح القيمة «Barbapapa» هو `mon_addon.roles.barbapapa.display`.

!!! danger "تنبيه"
    يجب أن يكون كل مفتاح فريدًا. يتعارض ملحقان لهما مفاتيح متطابقة.

!!! danger "تنبيه"
    يجب ألا تبدأ مفاتيحك بـ `werewolf.` لأنه محجوز للإضافة.

## تسجيل ملحقك { #registering-your-addon }

يتم التسجيل بواسطة التعليق التوضيحي `@ModuleWerewolf` فوق الصنف الرئيسي لإضافتك. `key` هو مفتاح اسم الملحق: اسمه هنا إذن «اسم فريد».

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` هو اسم ملف اللغة الافتراضية: هنا `fr_FR.json`، ويوضع في مجلد `resources` في المشروع. يُستخدم إذا لم تكن لغة الخادم موجودة في ملحقك. يمكنك توفير عدة لغات، بملف لكل لغة.

## التحقق من التسجيل { #checking-the-registration }

ابنِ الملحق وضعه على الخادم. يجب أن يظهر في القائمة أعلى يمين `/a config`.

إذا لم يظهر، فراجع سجلات الخادم: يعلن السطر `Addon mon_addon loaded from …` عن كل ملحق تم تحميله.
