# Criar um cenário

Um cenário é uma classe que estende `ListenerWerewolf` e leva a anotação `@Scenario`.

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
        // Chamado somente quando o cenário está ativo
    }
}
```

- `defaultValue`: o cenário fica ativo por padrão.
- `meetUpValue`: o cenário fica ativo na configuração MeetUp.
- `loreKey`: chave da descrição mostrada no menu.
- `incompatibleScenarios`: chaves dos cenários que não podem ficar ativos ao mesmo tempo.

`this.getGame()` dá acesso à partida.
