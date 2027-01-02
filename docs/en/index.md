# WereWolfAPI

An API to add content to the LG UHC plugin: roles, commands, scenarios, configurations and random events.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## Installation with Maven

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

!!! warning "Warning"
    In IntelliJ, `master-SNAPSHOT` may appear in red. The dependency is loaded anyway.

## Installation with Gradle

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

The API is provided by the LG UHC plugin: it must not be included in your addon's jar.

## Complete example

A sample addon is available at [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
