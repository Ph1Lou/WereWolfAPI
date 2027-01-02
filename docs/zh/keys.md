# 键

LG UHC 插件使用键系统来管理文本和注册角色。所有文本都集中在一个 JSON 文件中。

## 示例 { #example }

```json
{
  "mon_addon": {
    "nom": "唯一的名称",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "你可以改变形态。"
      }
    }
  }
}
```

## 原理 { #how-it-works }

键是指向某个值的路径，以点作为分隔符。在上面的示例中，值“Barbapapa”的键是 `mon_addon.roles.barbapapa.display`。

!!! danger "注意"
    每个键都必须唯一。两个扩展使用相同的键会产生冲突。

!!! danger "注意"
    你的键不能以 `werewolf.` 开头，该前缀为插件保留。

## 注册扩展 { #registering-your-addon }

使用 `@ModuleWerewolf` 注解进行注册，将其放在插件主类上方。`key` 是扩展名称的键：因此这里的扩展名为“唯一的名称”。

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` 是默认语言文件的名称：这里是 `fr_FR.json`，应放在项目的 `resources` 文件夹中。如果扩展中没有服务器所用的语言，就会使用该文件。你可以提供多种语言，每种语言一个文件。

## 检查注册 { #checking-the-registration }

编译扩展并放到服务器上。它应该出现在 `/a config` 右上角的菜单中。

如果没有出现，请查看服务器日志：每个已加载的扩展都会有一行 `Addon mon_addon loaded from …`。
