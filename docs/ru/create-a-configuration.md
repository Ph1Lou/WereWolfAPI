# Создать конфигурацию

Конфигурация — это опция, которую ведущий включает или не включает в меню. Она работает почти как [сценарий](create-a-scenario.md), но её ключ и значения находятся в `@ConfigurationBasic`.

```java
@Configuration(config = @ConfigurationBasic(key = "mon_addon.configurations.brouillard.nom",
        loreKey = "mon_addon.configurations.brouillard.description",
        defaultValue = true,
        meetUpValue = false),
        timers = @Timer(key = "mon_addon.configurations.brouillard.timer", defaultValue = 300, meetUpValue = 120),
        configValues = @IntValue(key = "mon_addon.configurations.brouillard.distance",
                defaultValue = 50, meetUpValue = 30, step = 5, item = UniversalMaterial.ARROW))
public class Brouillard extends ListenerWerewolf {

    public Brouillard(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onNight(NightEvent event) {
        int distance = this.getGame().getConfig().getValue("mon_addon.configurations.brouillard.distance");
    }
}
```

- `timers` и `configValues` добавляют связанные с конфигурацией настройки: длительности и числа.
- `configurations` добавляет подопции, тоже с `@ConfigurationBasic`.
- `appearInMenu = false` скрывает конфигурацию из меню.
- `incompatibleConfigs`: ключи конфигураций, которые нельзя включить одновременно.

Если конфигурация не реагирует ни на одно событие, класс может быть пустым и ничего не расширять. Тогда проверяйте её значение там, где оно нужно:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
