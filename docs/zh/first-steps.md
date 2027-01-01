# 入门

## 前提条件 { #requirements }

- 了解 Java
- 了解 Spigot API
- 识字

## 第 1 步：创建插件 { #step-1-create-the-plugin }

- 创建一个标准的 Spigot 插件。
- 下载 [LG UHC 插件](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/)，运行你的扩展需要它。

## 第 2 步：声明依赖 { #step-2-declare-the-dependency }

在插件的 `plugin.yml` 中添加以下几行：

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "须知"
    WereWolfPlugin 在 `STARTUP` 阶段启动，即在世界生成之前。因此建议扩展也在 `STARTUP` 阶段加载。

!!! info "须知"
    第二行让你的扩展在 WereWolfPlugin 之后加载；如果缺少该插件，则不会加载扩展。

## 第 3 步：获取 API { #step-3-get-the-api }

终于可以获取 API 的第一个对象了，最好在 `onEnable` 中进行：

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "须知"
    在服务器重启之前，`GetWereWolfAPI` 实例保持不变。

至此，你已具备开始开发扩展所需的一切。下一步：[键](keys.md)。
