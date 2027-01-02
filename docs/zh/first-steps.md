# 入门

## 前提条件 { #requirements }

- 了解 Java
- 识字

## 第 1 步：创建项目 { #step-1-create-the-project }

创建一个 Java 项目，WereWolfAPI 是唯一的依赖。不需要 Bukkit，也不需要 Spigot。使用 Maven：

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.Ph1Lou.WereWolfAPI</groupId>
    <artifactId>werewolfapi</artifactId>
    <version>master-SNAPSHOT</version>
    <scope>provided</scope>
</dependency>
```

## 第 2 步：编写主类 { #step-2-write-the-main-class }

主类继承 `WereWolfAddon`，并带有 `@ModuleWerewolf` 注解，详见[键](keys.md)页面。不需要 `plugin.yml`。

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {

    @Override
    public void onEnable() {
        GetWereWolfAPI ww = this.getWereWolfAPI();
    }
}
```

!!! info "须知"
    `onEnable` 在服务器启动时、第一局游戏之前调用，`onDisable` 在服务器停止时调用。两者都是可选的。在服务器重启之前，`GetWereWolfAPI` 实例保持不变。

## 第 3 步：安装扩展 { #step-3-install-the-addon }

将 [LG UHC 插件](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/)放入服务器的 `plugins` 文件夹，将扩展的 jar 放入 `plugins/WereWolfPlugin/addons`，然后重启服务器。

!!! info "须知"
    扩展的文件（`getDataFolder()`）位于以其键的开头命名的文件夹中：此处为 `plugins/WereWolfPlugin/addons/mon_addon`。

!!! warning "注意"
    为旧版本制作的、带有 `plugin.yml` 的扩展不再加载，必须重写。扩展不能使用其他扩展的类。

这里有一个[完整的示例扩展](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon)。下一步：[键](keys.md)。
