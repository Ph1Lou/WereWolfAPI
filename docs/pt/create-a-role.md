# Criar um papel

## Estrutura

Um papel é uma classe que estende:

- `RoleWereWolf` para um papel de Lobisomem;
- `RoleImpl` para um papel de Aldeão;
- `RoleNeutral` para um papel Neutro.

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF)
public class Barbapapa extends RoleWereWolf {

    public Barbapapa(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(this.game, this)
                .setDescription(this.game.translate("mon_addon.roles.barbapapa.description"))
                .build();
    }

    @Override
    public void recoverPower() {
        // Poderes recebidos no anúncio dos papéis, exceto itens e efeitos de poção
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Efeitos de poção recebidos no anúncio dos papéis
    }
}
```

- `getDescription` é chamado quando a descrição do papel é solicitada. `DescriptionBuilder` a formata.
- `recoverPower` é chamado no anúncio dos papéis, para todos os poderes exceto os efeitos de poção: corações extras, comando a ser usado em poucos minutos…
- `recoverPotionEffect` é chamado no anúncio dos papéis, para os efeitos de poção.

!!! danger "Atenção"
    `this.getPlayerWW()` retorna o jogador que tem este papel, mesmo desconectado. `getOnlinePlayer()` retorna o jogador conectado, ou `null`: nunca o guarde em um campo.

!!! info "Bom saber"
    Uma classe de papel é um listener: você pode receber eventos nela com `@GameEventHandler`.

## Registrar o papel

A anotação `@Role` basta: o plugin encontra sua classe sozinho.

!!! warning "Atenção"
    Os papéis devem estar no mesmo pacote da classe principal do seu plugin, ou em um de seus subpacotes.

`@Role` também aceita configurações, como os papéis exigidos ou incompatíveis (`requireRoles`, `incompatibleRoles`), a aura padrão (`defaultAura`), [temporizadores](create-a-timer.md) ou [configurações](create-a-configuration.md).

## Dar itens no anúncio dos papéis

Na pasta `resources` do seu plugin, crie os arquivos `stuffRole.yml` e `stuffMeetUp.yml`. Por exemplo:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` é carregado por padrão, e `stuffMeetUp.yml` quando se clica no botão MeetUp do menu de equipamentos.

!!! info "Bom saber"
    Você pode gerar esses arquivos no jogo: shift-clique no seu papel e depois em equipamento. Em seguida, salve com o menu Save. O resultado fica em `plugins/WereWolfPlugin/stuffs`.
