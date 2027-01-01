# Первые шаги

## Что понадобится { #requirements }

- Знать Java
- Знать Spigot API
- Уметь читать

## Шаг 1: создать плагин { #step-1-create-the-plugin }

- Создайте обычный плагин Spigot.
- Скачайте [плагин LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/): он нужен для запуска вашего аддона.

## Шаг 2: объявить зависимость { #step-2-declare-the-dependency }

Добавьте эти строки в `plugin.yml` вашего плагина:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "Полезно знать"
    WereWolfPlugin запускается на этапе `STARTUP`, то есть до генерации мира. Поэтому рекомендуется загружать аддон тоже на этапе `STARTUP`.

!!! info "Полезно знать"
    Вторая строка загружает ваш аддон после WereWolfPlugin и не даёт загрузить его, если этого плагина нет.

## Шаг 3: получить API { #step-3-get-the-api }

Наконец пора получить первый объект API, лучше всего в вашем `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "Полезно знать"
    Экземпляр `GetWereWolfAPI` не меняется до перезапуска сервера.

Теперь у вас есть всё, чтобы начать разработку аддона. Дальше: [ключи](keys.md).
