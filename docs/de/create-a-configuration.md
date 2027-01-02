# Eine Konfiguration erstellen

Eine Konfiguration ist eine Option, die der Host im Menü aktiviert oder nicht. Sie funktioniert fast wie ein [Szenario](create-a-scenario.md), aber ihr Schlüssel und ihre Werte stehen in `@ConfigurationBasic`.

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

- `timers` und `configValues` fügen Einstellungen zur Konfiguration hinzu: Dauern und Zahlen.
- `configurations` fügt Unteroptionen hinzu, ebenfalls mit `@ConfigurationBasic`.
- `appearInMenu = false` blendet die Konfiguration im Menü aus.
- `incompatibleConfigs`: Schlüssel der Konfigurationen, die nicht gleichzeitig aktiv sein können.

Wenn die Konfiguration auf kein Ereignis reagiert, kann die Klasse leer bleiben und nichts erweitern. Prüfe ihren Wert dann dort, wo du ihn brauchst:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
