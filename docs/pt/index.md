# WereWolfAPI

Uma API para adicionar conteúdo ao plugin LG UHC: papéis, comandos, cenários, configurações e eventos aleatórios.

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## Instalação com Maven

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

!!! warning "Atenção"
    No IntelliJ, `master-SNAPSHOT` pode aparecer em vermelho. A dependência é carregada mesmo assim.

## Instalação com Gradle

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

A API é fornecida pelo plugin LG UHC: ela não deve ser incluída no jar do seu addon.

## Exemplo completo

Há um addon de exemplo em [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin).
