# Erreurs et performances

Une erreur dans votre addon ne doit pas gâcher la partie des joueurs. WereWolfPlugin contient donc les erreurs des addons
et vous aide à les trouver dans la console du serveur.

## Au démarrage : les déclarations

Une classe qui ne peut pas fonctionner est ignorée, avec une ligne d'erreur qui explique pourquoi :

- la clef est déjà prise par une autre classe du même type ;
- la classe est abstraite, ou n'est pas `public` ;
- le constructeur attendu manque.

| Classe                                                                           | Constructeur public attendu |
|----------------------------------------------------------------------------------|-----------------------------|
| `@Role`                                                                          | `(WereWolfAPI, IPlayerWW)`  |
| `@Scenario`, `@RandomEvent`                                                      | `(WereWolfAPI)`             |
| `@Timer`, `@Configuration`, seulement si la classe étend `ListenerWerewolf`      | `(WereWolfAPI)`             |
| `@PlayerCommand`, `@RoleCommand`, `@AdminCommand`                                | `()`                        |

D'autres fautes ne donnent qu'un avertissement, et la classe est gardée :

- une clef avec des majuscules, sans votre préfixe, ou déclarée plusieurs fois ;
- un rôle requis, un rôle incompatible ou un timer cité qui n'existe pas ;
- un `step` nul ou négatif, un timer négatif, une probabilité hors de 0 à 100 ;
- un événement `onZero` sans constructeur vide.

!!! info "À savoir"
    Une clef qui vise un addon absent du serveur est acceptée dans `incompatibleRoles`, mais pas dans `requireRoles`.

## Pendant la partie : les erreurs

Sont protégés : les constructeurs, `getDescription`, `recoverPower` et `recoverPotionEffects` à l'annonce des rôles,
`second`, les commandes, les fichiers de langue, et tout ce que vous enregistrez avec `BukkitUtils.registerListener`,
`BukkitUtils.scheduleSyncDelayedTask` et `BukkitUtils.scheduleSyncRepeatingTask`.

- La première erreur est écrite avec le nom de l'addon, la méthode et la pile d'appels. Les suivantes, si elles sont du
  même type, sont seulement comptées : 10, 100, 1000…
- Si le constructeur d'un rôle échoue, le joueur devient Simple Villageois.
- Une méthode qui échoue 50 fois d'affilée est suspendue 60 secondes, puis réessayée. Les hôtes et les modérateurs sont
  prévenus. Le reste de l'addon continue. Un seul appel réussi remet le compte à zéro.

Tout repart de zéro à la partie suivante.

!!! danger "Attention"
    Une erreur arrête votre méthode au milieu : ce qu'elle avait déjà changé n'est pas annulé.

## Les lenteurs

Le serveur a 50 ms pour faire un tick. La console avertit quand une méthode dépasse plusieurs fois 50 ms, ou quand
l'addon occupe plus de 250 ms par seconde. Le temps compté comprend les événements que votre méthode lance.

Gardez `second`, `PlayerMoveEvent` et les événements de dégâts très légers, et ne lisez jamais un fichier ou un site web
sur le fil principal.

## Régler les seuils

Dans le `config.yml` de WereWolfPlugin :

```yaml
addons:
  errors_before_suspension: 50 # 0 : ne jamais suspendre
  suspension_seconds: 60
  slow_call_ms: 50 # 0 : ne pas avertir
  slow_second_ms: 250 # 0 : ne pas avertir
```

## Fin de partie

Les tâches lancées avec `BukkitUtils` sont annulées. Les écouteurs liés à la partie sont retirés, même si vous les avez
enregistrés vous-même : les rôles, les couples et les classes qui étendent `ListenerWerewolf`.

Un `Listener` ordinaire n'est jamais retiré, car il peut servir à tout votre addon. S'il ne concerne qu'une partie,
étendez `ListenerWerewolf` ou retirez-le vous-même quand `StopEvent` arrive.

!!! warning "Attention"
    Ne gardez jamais une partie, un joueur ou un rôle dans un champ `static` : toute l'ancienne partie resterait en
    mémoire.

## Ce que le plugin ne peut pas empêcher

Votre addon tourne dans le même programme que le serveur, avec les mêmes droits. Le plugin ne peut pas :

- interrompre une boucle infinie ou un appel bloquant, qui figent le serveur ;
- limiter la mémoire d'un addon ;
- interdire l'accès à Bukkit, aux fichiers ou à la réflexion ;
- protéger les écouteurs et les tâches que vous enregistrez directement auprès de Bukkit, sans `BukkitUtils`.

Testez votre addon avec le [kit de test](https://github.com/Ph1Lou/WereWolfAPI/tree/master/testkit) avant de le publier.
