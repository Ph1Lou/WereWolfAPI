# الخطوات الأولى

## المتطلبات { #requirements }

- معرفة Java
- معرفة واجهة Spigot البرمجية
- معرفة القراءة

## الخطوة 1: إنشاء الإضافة { #step-1-create-the-plugin }

- أنشئ إضافة Spigot عادية.
- نزّل [إضافة LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/)، فهي ضرورية لتشغيل ملحقك.

## الخطوة 2: التصريح بالاعتمادية { #step-2-declare-the-dependency }

أضف هذه الأسطر في ملف `plugin.yml` الخاص بإضافتك:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "معلومة مفيدة"
    تبدأ WereWolfPlugin عند `STARTUP`، أي قبل توليد العالم. لذلك يُنصح بتحميل ملحقك عند `STARTUP` أيضًا.

!!! info "معلومة مفيدة"
    السطر الثاني يحمّل ملحقك بعد WereWolfPlugin، ويمنع تحميله إذا كانت هذه الإضافة غير موجودة.

## الخطوة 3: الحصول على الواجهة البرمجية { #step-3-get-the-api }

حان الوقت أخيرًا للحصول على أول كائن من الواجهة البرمجية، ويفضل أن يكون ذلك في `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "معلومة مفيدة"
    يبقى كائن `GetWereWolfAPI` نفسه حتى إعادة تشغيل الخادم.

لديك الآن كل ما يلزم لبدء تطوير ملحقك. التالي: [المفاتيح](keys.md).
