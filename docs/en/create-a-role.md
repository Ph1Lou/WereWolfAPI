# Create a role

## Structure

A role is a class that extends:

- `RoleWereWolf` for a Werewolf role;
- `RoleImpl` for a Villager role;
- `RoleNeutral` for a Neutral role.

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
        // Powers received when roles are announced, except items and potion effects
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Potion effects received when roles are announced
    }
}
```

- `getDescription` is called when the role's description is requested. `DescriptionBuilder` formats it.
- `recoverPower` is called when roles are announced, for all powers other than potion effects: extra hearts, a command to use within a few minutes…
- `recoverPotionEffect` is called when roles are announced, for potion effects.

!!! danger "Warning"
    `this.getPlayerWW()` returns the player who has this role, even when offline. `getOnlinePlayer()` returns the connected player, or `null`: never keep it in a field.

!!! info "Good to know"
    A role class is a listener: you can receive events in it with `@GameEventHandler`.

## Registering the role

The `@Role` annotation is enough: the plugin finds your class by itself.

!!! warning "Warning"
    Roles must be in the same package as the main class of your plugin, or in one of its subpackages.

`@Role` also accepts settings, such as required or incompatible roles (`requireRoles`, `incompatibleRoles`), the default aura (`defaultAura`), [timers](create-a-timer.md) or [configurations](create-a-configuration.md).

## Giving items when roles are announced

In your plugin's `resources` folder, create the files `stuffRole.yml` and `stuffMeetUp.yml`. For example:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` is loaded by default, and `stuffMeetUp.yml` when the MeetUp button of the stuff menu is pressed.

!!! info "Good to know"
    You can generate these files in game: shift-click your role, then stuff. Then save with the Save menu. The result is in `plugins/WereWolfPlugin/stuffs`.
