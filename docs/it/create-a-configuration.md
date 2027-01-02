# Creare una configurazione

Una configurazione è un'opzione che l'host attiva o meno nel menu. Funziona quasi come uno [scenario](create-a-scenario.md), ma la sua chiave e i suoi valori sono in `@ConfigurationBasic`.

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

- `timers` e `configValues` aggiungono impostazioni legate alla configurazione: durate e numeri.
- `configurations` aggiunge delle sotto-opzioni, anch'esse con `@ConfigurationBasic`.
- `appearInMenu = false` nasconde la configurazione dal menu.
- `incompatibleConfigs`: chiavi delle configurazioni che non possono essere attive insieme.

Se la configurazione non reagisce a nessun evento, la classe può restare vuota e non estendere nulla. Verificate allora il suo valore dove ne avete bisogno:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
