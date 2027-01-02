# Les clefs

Le plugin LG UHC utilise un système de clefs pour gérer ses textes et enregistrer les rôles. Tous les textes sont
regroupés dans un fichier JSON.

## Exemple

```json
{
  "mon_addon": {
    "nom": "Un nom unique",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "Vous pouvez changer de forme."
      }
    }
  }
}
```

## Principe

Une clef est le chemin vers une valeur, avec des points comme séparateurs. Dans l'exemple ci-dessus, la clef de la valeur
« Barbapapa » est `mon_addon.roles.barbapapa.display`.

!!! danger "Attention"
    Chaque clef doit être unique. Deux addons avec des clefs identiques entrent en conflit.

!!! danger "Attention"
    Vos clefs ne doivent pas commencer par `werewolf.`, réservé au plugin.

## Enregistrer votre addon

L'enregistrement se fait avec l'annotation `@ModuleWerewolf`, au-dessus de la classe principale de votre addon. `key` est
la clef du nom de l'addon : ici, il s'appelle donc « Un nom unique ».

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` est le nom du fichier de langue par défaut : ici `fr_FR.json`, à placer dans le dossier `resources` du
projet. Il est utilisé si la langue du serveur n'existe pas dans votre addon. Vous pouvez fournir plusieurs langues, avec
un fichier par langue.

## Vérifier l'enregistrement

Compilez l'addon et mettez-le sur le serveur. Il doit apparaître dans le menu en haut à droite de `/a config`.

Si ce n'est pas le cas, regardez les logs du serveur : une ligne `Addon mon_addon loaded from …` y annonce chaque addon
chargé.
