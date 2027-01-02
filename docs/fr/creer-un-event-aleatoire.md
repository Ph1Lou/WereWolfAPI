# Créer un événement aléatoire

Un événement aléatoire est une classe qui étend `ListenerWerewolf` et porte l'annotation `@RandomEvent`. L'hôte règle sa
probabilité dans le menu, et le plugin décide au début de la partie s'il est actif.

```java
@RandomEvent(key = "mon_addon.random_events.eclipse.nom",
        loreKey = "mon_addon.random_events.eclipse.description",
        defaultValue = 5,
        meetUpValue = 5,
        timers = @Timer(key = "mon_addon.random_events.eclipse.timer", defaultValue = 300, meetUpValue = 180))
public class Eclipse extends ListenerWerewolf {

    public Eclipse(WereWolfAPI game) {
        super(game);
    }

    @GameEventHandler
    public void onDay(DayEvent event) {
        // Appelé seulement si l'événement a été tiré
    }
}
```

- `defaultValue` et `meetUpValue` : probabilité en pourcentage, 1 par défaut.
- `timers`, `configValues` et `configurations` ajoutent des réglages, comme pour une
  [configuration](creer-une-configuration.md).
