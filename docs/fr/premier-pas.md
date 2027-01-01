# Premiers pas

## Prérequis

- Connaître le Java
- Connaître l'API Spigot
- Savoir lire

## Étape 1 : créer le plugin

- Initialisez un plugin Spigot standard.
- Récupérez le [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/), nécessaire pour
  lancer votre addon.

## Étape 2 : déclarer la dépendance

Dans le `plugin.yml` de votre plugin, ajoutez ces lignes :

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "À savoir"
    WereWolfPlugin démarre au `STARTUP`, c'est-à-dire avant la génération du monde. Il est donc recommandé de charger son
    addon au `STARTUP` également.

!!! info "À savoir"
    La deuxième ligne charge votre addon après WereWolfPlugin, et empêche de le charger si ce plugin est absent.

## Étape 3 : récupérer l'API

Le moment est enfin arrivé de récupérer le premier objet de l'API, de préférence dans votre `onEnable` :

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "À savoir"
    L'instance de `GetWereWolfAPI` reste la même jusqu'au redémarrage du serveur.

Voilà, vous avez tout ce qu'il faut pour débuter le développement de votre addon. La suite : [les clefs](les-clefs.md).
