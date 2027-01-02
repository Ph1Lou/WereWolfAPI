# WereWolfAPI

Un'API per aggiungere contenuti al plugin LG UHC: ruoli, comandi, scenari, configurazioni ed eventi casuali.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## Installazione con Maven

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

!!! warning "Attenzione"
    In IntelliJ, `master-SNAPSHOT` può apparire in rosso. La dipendenza viene caricata comunque.

## Installazione con Gradle

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

L'API è fornita dal plugin LG UHC: non deve essere inclusa nel jar del vostro addon.

## Esempio completo

Un addon di esempio è disponibile su [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
