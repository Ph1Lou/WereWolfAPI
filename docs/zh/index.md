# WereWolfAPI

用于为 LG UHC 插件添加内容的 API：角色、命令、场景、配置和随机事件。

[![Javadoc](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/)

## 使用 Maven 安装 { #installation-with-maven }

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

!!! warning "注意"
    在 IntelliJ 中，`master-SNAPSHOT` 可能显示为红色，但依赖仍会正常加载。

## 使用 Gradle 安装 { #installation-with-gradle }

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.Ph1Lou:WereWolfAPI:master-SNAPSHOT'
}
```

API 由 LG UHC 插件提供，不应打包进扩展的 jar 中。

## 完整示例 { #complete-example }

示例扩展见 [Example-Addon-For-WerewolfPlugin](https://github.com/Ph1Lou/Example-Addon-For-WerewolfPlugin)。
