# Créer un rôle

## Structure

Un rôle est une classe, qui étend :

- `RoleWereWolf` pour un rôle Loup-Garou ;
- `RoleImpl` pour un rôle Villageois ;
- `RoleNeutral` pour un rôle Neutre.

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
        // Pouvoirs reçus à l'annonce des rôles, hors items et effets de potion
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Effets de potion reçus à l'annonce des rôles
    }
}
```

- `getDescription` est appelée quand la description du rôle est demandée. `DescriptionBuilder` la met en forme.
- `recoverPower` est appelée à l'annonce des rôles, pour tous les pouvoirs hors effets de potion : cœurs en plus, commande
  à effectuer avant quelques minutes…
- `recoverPotionEffect` est appelée à l'annonce des rôles, pour les effets de potion.

!!! danger "Attention"
    N'utilisez jamais le `Player` de Bukkit dans votre classe de rôle. `this.getPlayerWW()` donne le joueur qui a ce rôle.

!!! info "À savoir"
    Une classe de rôle est un `Listener` Spigot : vous pouvez y écouter des événements avec `@EventHandler`.

## Enregistrer le rôle

L'annotation `@Role` suffit : le plugin trouve votre classe tout seul.

!!! warning "Attention"
    Les rôles doivent être dans le même package que la classe principale de votre plugin, ou dans un de ses sous-packages.

`@Role` accepte aussi des réglages, comme les rôles requis ou incompatibles (`requireRoles`, `incompatibleRoles`), l'aura
par défaut (`defaultAura`), des [timers](creer-un-timer.md) ou des [configurations](creer-une-configuration.md).

## Donner des items à l'annonce des rôles

Dans le dossier `resources` de votre plugin, créez les fichiers `stuffRole.yml` et `stuffMeetUp.yml`. Par exemple :

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` est chargé par défaut, et `stuffMeetUp.yml` quand on appuie sur le bouton MeetUp du menu des stuffs.

!!! info "À savoir"
    Vous pouvez générer ces fichiers en jeu : shift-clic sur votre rôle, puis stuff. Enregistrez ensuite avec le menu
    Save. Le résultat est dans `plugins/WereWolfPlugin/stuffs`.
