# Kit de test

Teste [WereWolfPlugin](https://github.com/Ph1Lou/WereWolfPlugin) et ses addons sur de vrais serveurs Spigot, avec des bots à la place des joueurs.

## Ce qui est vérifié

1. Le serveur démarre, les plugins s'activent et les addons se chargent.
2. Des joueurs rejoignent la partie et restent connectés.
3. Le plugin répond à `/ww`.
4. Les tests de rôles passent, dans de vraies parties.
5. Aucune erreur venant de WereWolfPlugin ou de l'addon n'apparaît dans les logs, arrêt du serveur compris.

La publication des parties est désactivée pendant les tests.

## Sur GitHub

```yaml
jobs:
  test:
    uses: Ph1Lou/WereWolfAPI/.github/workflows/tester-addon.yml@master
    with:
      accepter-eula: true # https://aka.ms/MinecraftEULA
      versions: '["1.8.8", "26.1.2"]'
      addon-jar: target/*.jar
      addon-tests: tests # facultatif, voir ci-dessous
```

La console complète de chaque serveur est jointe à l'exécution.

## Écrire un test de rôle

Un addon n'a pas besoin de Spigot, mais ses tests oui : ils font agir de vrais joueurs. Les tests sont un petit projet Maven à part, par exemple dans le dossier `tests` de l'addon. Celui de [WereWolfPlugin](https://github.com/Ph1Lou/WereWolfPlugin/blob/master/tests/pom.xml) peut servir de modèle : il faut y ajouter la dépendance vers l'addon si le test utilise ses classes.

```java
public class BarbapapaTest {

    private static final String BARBAPAPA = "mon_addon.roles.barbapapa.display";

    @WereWolfTest
    @Reglage(cle = TimerBase.DAY_DURATION, valeur = 60)
    public void ilTransformeUnVillageois(PartieTest partie, @Joue(BARBAPAPA) JoueurTest barbapapa,
                                         @Joue(WEREWOLF) JoueurTest loup, @Joue(VILLAGER) JoueurTest cible) {
        partie.jour(3);
        barbapapa.commande("command", cible);
        cible.recoit(SPEED);
        loup.tue(barbapapa);
        cible.perd(SPEED);
    }
}
```

Quand le test commence, la partie est lancée et chaque paramètre est le joueur qui a reçu le rôle.

- `@Joue(ROLE)` met le rôle dans la partie. `@Joue(value = ROLE, nombre = 3) List<JoueurTest>` en met trois.
- Il y a 5 joueurs, ou `@WereWolfTest(joueurs = 8)`. Ceux qui n'ont pas de rôle sont Simples Villageois. Un Loup-Garou est ajouté si le Village est seul, sinon il gagnerait tout de suite.
- `@Reglage` change un minuteur, une valeur ou une option (1 ou 0).
- `@WereWolfTest(evenement = CLE)` active un événement aléatoire.
- `"command"` est la fin de la clé, ici `mon_addon.roles.barbapapa.command`. Une clé entière marche aussi, et pareil pour `attendreMessage`.
- `tue` attend la mort définitive. `frappe` laisse la victime en sursis, le temps d'utiliser un pouvoir de résurrection.
- `partie.jour(5)` et `partie.nuit(5)` déclenchent ce jour ou cette nuit sans attendre.
- `partie.attendre(UnEvent.class)` et `partie.recus(UnEvent.class)` donnent les événements du plugin et des addons depuis le début du test.
- `verifier(condition, "message")` fait échouer le test avec ce message.
- `partie.fixerHasard(UnEvent.class, graine)` rend un tirage au sort prévisible et `partie.modifier(UnEvent.class, event -> ...)` change un événement. `partie.modifierServeur` fait de même pour un événement de Bukkit.
- L'Honneur de tous les joueurs commence à 0.
- Tout accès direct à l'API passe par `partie.faire(() -> ...)`, ou `partie.surServeur(() -> ...)` pour rendre une valeur.

Les tests des rôles officiels sont dans le dossier [`tests`](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests) de WereWolfPlugin. Ils sont aussi lancés sur les PR de WereWolfAPI.

## Sur son ordinateur

Il faut Node 22, Git et la version de Java du serveur : 8 jusqu'à la 1.16, 17 jusqu'à la 1.20.4, 21 ensuite, 25 à partir de la 26.1. Sous Windows, lancer ces commandes dans Git Bash. Elles se lancent depuis le dossier `testkit`.

```bash
npm ci
scripts/construire-spigot.sh 1.8.8 serveurs/spigot-1.8.8.jar
EULA=true node bin/tester.js --version 1.8.8 --serveur serveurs/spigot-1.8.8.jar \
  --plugin werewolfplugin.jar --addon mon-addon.jar
```

Pour lancer aussi des tests de rôles, construire WereWolfAPI (`mvn install`), puis `java` (`mvn install`) et le projet de tests (`mvn package`), et ajouter `--kit java/target/werewolftestkit.jar --tests tests/target/mes-tests.jar`.

`EULA=true` signifie que vous acceptez l'[EULA de Minecraft](https://aka.ms/MinecraftEULA).

## Tester le kit

`npm test` utilise un faux serveur (`outils/faux-serveur.mjs`) : ni Java ni Spigot ne sont nécessaires.
