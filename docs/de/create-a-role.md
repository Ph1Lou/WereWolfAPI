# Eine Rolle erstellen

## Aufbau

Eine Rolle ist eine Klasse, die Folgendes erweitert:

- `RoleWereWolf` für eine Werwolf-Rolle;
- `RoleImpl` für eine Dorfbewohner-Rolle;
- `RoleNeutral` für eine neutrale Rolle.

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
        // Kräfte bei der Bekanntgabe der Rollen, ohne Gegenstände und Trankeffekte
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Trankeffekte bei der Bekanntgabe der Rollen
    }
}
```

- `getDescription` wird aufgerufen, wenn die Beschreibung der Rolle angefragt wird. `DescriptionBuilder` formatiert sie.
- `recoverPower` wird bei der Bekanntgabe der Rollen aufgerufen, für alle Kräfte außer Trankeffekten: zusätzliche Herzen, ein Befehl, der binnen weniger Minuten zu verwenden ist…
- `recoverPotionEffect` wird bei der Bekanntgabe der Rollen aufgerufen, für die Trankeffekte.

!!! danger "Achtung"
    `this.getPlayerWW()` liefert den Spieler mit dieser Rolle, auch wenn er offline ist. `getOnlinePlayer()` liefert den verbundenen Spieler oder `null`: Speichere ihn niemals in einem Feld.

!!! info "Gut zu wissen"
    Eine Rollenklasse ist ein Listener: Du kannst darin mit `@GameEventHandler` Ereignisse empfangen.

## Die Rolle registrieren

Die Annotation `@Role` genügt: Das Plugin findet deine Klasse von selbst.

!!! warning "Achtung"
    Die Rollen müssen im selben Package wie die Hauptklasse deines Plugins liegen oder in einem ihrer Unterpackages.

`@Role` nimmt auch Einstellungen an, etwa erforderliche oder unvereinbare Rollen (`requireRoles`, `incompatibleRoles`), die Standard-Aura (`defaultAura`), [Timer](create-a-timer.md) oder [Konfigurationen](create-a-configuration.md).

## Bei der Bekanntgabe der Rollen Gegenstände geben

Erstelle im Ordner `resources` deines Plugins die Dateien `stuffRole.yml` und `stuffMeetUp.yml`. Zum Beispiel:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` wird standardmäßig geladen, `stuffMeetUp.yml` beim Klick auf den Knopf MeetUp im Ausrüstungsmenü.

!!! info "Gut zu wissen"
    Du kannst diese Dateien im Spiel erzeugen: Shift-Klick auf deine Rolle, dann Ausrüstung. Speichere anschließend mit dem Menü Save. Das Ergebnis liegt in `plugins/WereWolfPlugin/stuffs`.
