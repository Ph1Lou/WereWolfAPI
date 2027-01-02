# Créer un scénario

Un scénario est une classe qui étend `ListenerWerewolf` et porte l'annotation `@Scenario`.

```java
@Scenario(key = "mon_addon.scenarios.mon_super_scenario",
        loreKey = "mon_addon.scenarios.mon_super_scenario_description",
        defaultValue = true,
        meetUpValue = true)
public class MonSuperScenario extends ListenerWerewolf {

    public MonSuperScenario(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onBlockBreak(PlayerBreakBlockEvent event) {
        // Appelé seulement quand le scénario est actif
    }
}
```

- `defaultValue` : le scénario est actif par défaut.
- `meetUpValue` : le scénario est actif dans la configuration MeetUp.
- `loreKey` : clef de la description affichée dans le menu.
- `incompatibleScenarios` : clefs des scénarios qui ne peuvent pas être actifs en même temps.

`this.getGame()` donne accès à la partie.
