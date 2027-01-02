# Criar uma configuração

Uma configuração é uma opção que o anfitrião ativa ou não no menu. Ela funciona quase como um [cenário](create-a-scenario.md), mas sua chave e seus valores ficam em `@ConfigurationBasic`.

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

- `timers` e `configValues` adicionam ajustes ligados à configuração: durações e números.
- `configurations` adiciona subopções, também com `@ConfigurationBasic`.
- `appearInMenu = false` esconde a configuração do menu.
- `incompatibleConfigs`: chaves das configurações que não podem ficar ativas ao mesmo tempo.

Se a configuração não reage a nenhum evento, a classe pode ficar vazia e não estender nada. Teste então seu valor onde precisar:

```java
if (game.getConfig().isConfigActive("mon_addon.configurations.brouillard.nom")) {
    // ...
}
```
