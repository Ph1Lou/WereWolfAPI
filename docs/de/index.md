# WereWolfAPI

Eine API, um dem Plugin LG UHC Inhalte hinzuzufügen: Rollen, Befehle, Szenarien, Konfigurationen und Zufallsereignisse.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## Installation mit Maven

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

!!! warning "Achtung"
    In IntelliJ kann `master-SNAPSHOT` rot erscheinen. Die Abhängigkeit wird trotzdem geladen.

## Installation mit Gradle

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

Die API wird vom Plugin LG UHC bereitgestellt: Sie darf nicht im Jar deines Addons enthalten sein.

## Vollständiges Beispiel

Ein Beispiel-Addon gibt es unter [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
