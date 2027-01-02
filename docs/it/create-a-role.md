# Creare un ruolo

## Struttura

Un ruolo è una classe che estende:

- `RoleWereWolf` per un ruolo Lupo Mannaro;
- `RoleImpl` per un ruolo Abitante;
- `RoleNeutral` per un ruolo Neutro.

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
        // Poteri ricevuti all'annuncio dei ruoli, esclusi oggetti ed effetti di pozione
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Effetti di pozione ricevuti all'annuncio dei ruoli
    }
}
```

- `getDescription` viene chiamato quando si chiede la descrizione del ruolo. `DescriptionBuilder` la formatta.
- `recoverPower` viene chiamato all'annuncio dei ruoli, per tutti i poteri esclusi gli effetti di pozione: cuori in più, comando da usare entro pochi minuti…
- `recoverPotionEffect` viene chiamato all'annuncio dei ruoli, per gli effetti di pozione.

!!! danger "Attenzione"
    `this.getPlayerWW()` restituisce il giocatore che ha questo ruolo, anche se disconnesso. `getOnlinePlayer()` restituisce il giocatore connesso, o `null`: non conservatelo mai in un campo.

!!! info "Da sapere"
    Una classe di ruolo è un listener: potete ricevervi degli eventi con `@GameEventHandler`.

## Registrare il ruolo

L'annotazione `@Role` basta: il plugin trova la vostra classe da solo.

!!! warning "Attenzione"
    I ruoli devono essere nello stesso package della classe principale del vostro plugin, o in uno dei suoi sottopackage.

`@Role` accetta anche delle impostazioni, come i ruoli richiesti o incompatibili (`requireRoles`, `incompatibleRoles`), l'aura predefinita (`defaultAura`), dei [timer](create-a-timer.md) o delle [configurazioni](create-a-configuration.md).

## Dare oggetti all'annuncio dei ruoli

Nella cartella `resources` del vostro plugin, create i file `stuffRole.yml` e `stuffMeetUp.yml`. Per esempio:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` viene caricato per impostazione predefinita, e `stuffMeetUp.yml` quando si preme il pulsante MeetUp del menu degli stuff.

!!! info "Da sapere"
    Potete generare questi file in gioco: shift-clic sul vostro ruolo, poi stuff. Salvate quindi con il menu Save. Il risultato è in `plugins/WereWolfPlugin/stuffs`.
