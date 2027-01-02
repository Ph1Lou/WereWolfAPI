# WereWolfAPI

واجهة برمجية لإضافة محتوى إلى إضافة LG UHC: أدوار وأوامر وسيناريوهات وإعدادات وأحداث عشوائية.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## التثبيت باستخدام Maven { #installation-with-maven }

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.Ph1Lou</groupId>
        <artifactId>WereWolfAPI</artifactId>
        <version>master-SNAPSHOT</version>
        <scope>provided</scope>
    </dependency>
</dependencies>
```

!!! warning "تنبيه"
    في IntelliJ، قد يظهر `master-SNAPSHOT` باللون الأحمر. يتم تحميل الاعتمادية على أي حال.

## التثبيت باستخدام Gradle { #installation-with-gradle }

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

توفر إضافة LG UHC الواجهة البرمجية: لا يجب تضمينها في ملف jar الخاص بملحقك.

## مثال كامل { #complete-example }

يتوفر ملحق نموذجي على [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
