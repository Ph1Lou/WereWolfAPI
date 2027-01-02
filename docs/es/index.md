# WereWolfAPI

Una API para añadir contenido al plugin LG UHC: roles, comandos, escenarios, configuraciones y eventos aleatorios.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## Instalación con Maven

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

!!! warning "Atención"
    En IntelliJ, `master-SNAPSHOT` puede aparecer en rojo. La dependencia se carga igualmente.

## Instalación con Gradle

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

El plugin LG UHC proporciona la API: no debe incluirse en el jar de tu addon.

## Ejemplo completo

Hay un addon de ejemplo en [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
