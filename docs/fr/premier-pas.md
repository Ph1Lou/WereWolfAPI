# Premiers pas

## Prérequis

- Connaître le Java
- Savoir lire

## Étape 1 : créer le projet

Créez un projet Java, avec WereWolfAPI comme seule dépendance. Vous n'avez besoin ni de Bukkit, ni de Spigot. Avec Maven :

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.Ph1Lou.WereWolfAPI</groupId>
    <artifactId>werewolfapi</artifactId>
    <version>master-SNAPSHOT</version>
    <scope>provided</scope>
</dependency>
```

## Étape 2 : écrire la classe principale

Elle étend `WereWolfAddon` et porte l'annotation `@ModuleWerewolf`, expliquée à la page [Les clefs](les-clefs.md). Il n'y a pas de `plugin.yml`.

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {

    @Override
    public void onEnable() {
        GetWereWolfAPI ww = this.getWereWolfAPI();
    }
}
```

!!! info "À savoir"
    `onEnable` est appelée au démarrage du serveur, avant la première partie, et `onDisable` à son arrêt. Les deux sont facultatives. L'instance de `GetWereWolfAPI` reste la même jusqu'au redémarrage du serveur.

## Étape 3 : installer l'addon

Mettez le [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) dans le dossier `plugins` du serveur, et le jar de votre addon dans `plugins/WereWolfPlugin/addons`. Redémarrez ensuite le serveur.

!!! info "À savoir"
    Les fichiers de votre addon (`getDataFolder()`) sont dans un dossier qui porte le début de sa clef : ici `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Attention"
    Un addon fait pour une ancienne version, avec un `plugin.yml`, n'est plus chargé : il faut le réécrire. Un addon ne peut pas utiliser les classes d'un autre addon.

Un [addon d'exemple complet](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon) est disponible. La suite : [les clefs](les-clefs.md).
