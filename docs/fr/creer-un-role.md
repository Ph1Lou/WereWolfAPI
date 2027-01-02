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
    `this.getPlayerWW()` donne le joueur qui a ce rôle, même déconnecté. `getOnlinePlayer()` donne le joueur connecté, ou `null` :
    ne le gardez jamais dans un champ.

!!! info "À savoir"
    Une classe de rôle est un écouteur : vous pouvez y recevoir des événements avec `@GameEventHandler`.

## Enregistrer le rôle

L'annotation `@Role` suffit : le plugin trouve votre classe tout seul.

!!! warning "Attention"
    Les rôles doivent être dans le même package que la classe principale de votre addon, ou dans un de ses sous-packages.

`@Role` accepte aussi des réglages, comme les rôles requis ou incompatibles (`requireRoles`, `incompatibleRoles`), l'aura
par défaut (`defaultAura`), des [timers](creer-un-timer.md) ou des [configurations](creer-une-configuration.md).

## Réagir aux événements du joueur

Un événement est envoyé à **tous** les rôles de la partie. Pour ne réagir qu'à ceux qui concernent le joueur du rôle,
ajoutez `@RequireOwner` :

```java
@GameEventHandler
@RequireOwner
public void onDeath(FinalDeathEvent event) {
    // Appelée seulement si event.getPlayerWW() est le joueur du rôle
}

@GameEventHandler
@RequireAbility
@RequireAlive
@RequireOwner("getTargetWW")
public void onHowling(WereWolfHowlingEvent event) {
    // Appelée seulement si event.getTargetWW() est le joueur du rôle
}
```

| Annotation                     | La méthode est appelée si…                                                 |
|--------------------------------|----------------------------------------------------------------------------|
| `@RequireOwner("getXxx")`      | `event.getXxx()` est le joueur du rôle (par défaut, `event.getPlayerWW()`) |
| `@RequireAbility`              | les pouvoirs du rôle ne sont pas désactivés                                |
| `@RequireAlive`                | le joueur du rôle est en vie                                               |
| `@RequirePower`                | le rôle (qui implémente `IPower`) a encore son pouvoir                     |

La méthode donnée à `@RequireOwner` renvoie un `IPlayerWW`, une `UUID` ou un `OnlinePlayer`, comme `getPlayer` pour les
événements du serveur.

Ceux-ci sont dans le package `fr.ph1lou.werewolfapi.platform.events` : `PlayerHitEvent`, `PlayerConsumeEvent`,
`PlayerBreakBlockEvent`…

!!! warning "Attention"
    Si l'événement n'a pas cette méthode, ou si la classe n'est pas un rôle, une erreur s'affiche dans la console au moment
    de l'enregistrement et la méthode n'est jamais appelée.

## Retenir les joueurs ciblés

Implémentez `IAffectedPlayersList` et donnez votre liste : l'ajout, le retrait et la remise à zéro sont déjà écrits.

```java
public class Barbapapa extends RoleWereWolf implements IAffectedPlayersList {

    private final List<IPlayerWW> affectedPlayers = new ArrayList<>();

    @Override
    public List<IPlayerWW> getAffectedPlayers() {
        return this.affectedPlayers; // la liste elle-même, pas une copie
    }
}
```

Pour retenir les cibles autrement (une seule cible, une `Map`…), implémentez `IAffectedPlayers` et ses quatre méthodes.

## Lancer un événement annulable

Un pouvoir lance un événement, que d'autres rôles ou addons peuvent annuler. `EventUtils.callCancellable` le lance et
renvoie `false` s'il a été annulé. Avec un joueur en second paramètre, ce joueur reçoit alors le message d'annulation.

```java
if (!EventUtils.callCancellable(new BarbapapaEvent(getPlayerWW(), cible), getPlayerWW())) return;
```

L'événement doit étendre `GameEvent` et implémenter `CancellableEvent`. `SelectionEvent` fait déjà les deux :

```java
public class BarbapapaEvent extends SelectionEvent {

    public BarbapapaEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }
}
```

Le pouvoir n'est pas consommé : appelez `setPower(false)` avant pour qu'il soit perdu même en cas d'annulation, ou après
pour qu'il soit conservé.

## Donner des items à l'annonce des rôles

Dans le dossier `resources` de votre addon, créez les fichiers `stuffRole.yml` et `stuffMeetUp.yml`. Par exemple :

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
