# WereWolfAPI

API для добавления содержимого в плагин LG UHC: ролей, команд, сценариев, конфигураций и случайных событий.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## Установка с Maven { #installation-with-maven }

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

!!! warning "Внимание"
    В IntelliJ `master-SNAPSHOT` может подсвечиваться красным. Зависимость всё равно загружается.

## Установка с Gradle { #installation-with-gradle }

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

API предоставляет плагин LG UHC: её не нужно включать в jar вашего аддона.

## Полный пример { #complete-example }

Пример аддона доступен здесь: [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
