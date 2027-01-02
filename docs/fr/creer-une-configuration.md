# Créer une configuration

Une configuration est une option que l'hôte active ou non dans le menu. Elle fonctionne presque comme un
[scénario](creer-un-scenario.md), mais sa clef et ses valeurs sont dans `@ConfigurationBasic`.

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

- `timers` et `configValues` ajoutent des réglages liés à la configuration : des durées et des nombres.
- `configurations` ajoute des sous-options, elles aussi avec `@ConfigurationBasic`.
- `appearInMenu = false` cache la configuration du menu.
- `incompatibleConfigs` : clefs des configurations qui ne peuvent pas être actives en même temps.

Si la configuration ne réagit à aucun événement, la classe peut rester vide et ne rien étendre. Testez alors sa valeur où
vous en avez besoin :

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
