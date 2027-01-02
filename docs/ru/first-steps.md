# Первые шаги

## Что понадобится { #requirements }

- Знать Java
- Уметь читать

## Шаг 1: создать проект { #step-1-create-the-project }

Создайте проект Java с единственной зависимостью — WereWolfAPI. Ни Bukkit, ни Spigot не нужны. С Maven:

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

## Шаг 2: написать главный класс { #step-2-write-the-main-class }

Он наследует `WereWolfAddon` и имеет аннотацию `@ModuleWerewolf`, описанную на странице [Ключи](keys.md). Файла `plugin.yml` нет.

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

!!! info "Полезно знать"
    `onEnable` вызывается при запуске сервера, до первой игры, а `onDisable` — при его остановке. Оба метода необязательны. Экземпляр `GetWereWolfAPI` не меняется до перезапуска сервера.

## Шаг 3: установить аддон { #step-3-install-the-addon }

Положите [плагин LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) в папку `plugins` сервера, а jar-файл аддона — в `plugins/WereWolfPlugin/addons`. Затем перезапустите сервер.

!!! info "Полезно знать"
    Файлы аддона (`getDataFolder()`) лежат в папке, названной по началу его ключа: здесь это `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Внимание"
    Аддон для старой версии, с файлом `plugin.yml`, больше не загружается: его нужно переписать. Аддон не может использовать классы другого аддона.

Есть [полный пример аддона](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon). Дальше: [ключи](keys.md).
