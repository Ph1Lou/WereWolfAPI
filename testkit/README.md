# Kit de test

Teste [WereWolfPlugin](https://github.com/Ph1Lou/WereWolfPlugin) et ses addons sur de vrais serveurs Spigot, avec des bots à la place des joueurs.

## Ce qui est vérifié

1. Le serveur démarre et les plugins s'activent.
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
      versions: '["1.8.8", "1.21.4"]'
      addon-jar: target/*.jar
      addon-tests: tests # facultatif, voir ci-dessous
```

La console complète de chaque serveur est jointe à l'exécution.

## Écrire un test de rôle

Les tests sont un petit projet Maven à part, par exemple dans le dossier `tests` de l'addon. Celui de [WereWolfPlugin](https://github.com/Ph1Lou/WereWolfPlugin/blob/master/tests/pom.xml) peut servir de modèle : il faut y ajouter la dépendance vers l'addon si le test utilise ses classes.

```java
public class BarbapapaTest {

    @WereWolfTest(joueurs = 4)
    public void ilGagneSeul(PartieTest partie) {
        partie.composition("mon_addon.roles.barbapapa.display", 1)
                .composition(RoleBase.WEREWOLF, 1)
                .demarrer();

        JoueurTest barbapapa = partie.joueur("mon_addon.roles.barbapapa.display");
        for (JoueurTest joueur : partie.joueurs()) {
            if (!joueur.nom().equals(barbapapa.nom())) {
                partie.tuer(barbapapa, joueur);
            }
        }

        partie.attendreVictoire("mon_addon.roles.barbapapa.display");
    }
}
```

- Les joueurs sans rôle dans la composition sont Simples Villageois.
- Il faut au moins deux camps, sinon la partie est gagnée dès la distribution des rôles.
- Les rôles sont tirés au sort : `partie.joueur(role)` retrouve celui qui l'a.
- `tuer` attend la mort définitive. `frapper` laisse la victime en sursis, le temps d'utiliser un pouvoir de résurrection.
- `joueur.commande(cle, ...)` tape une commande de rôle.
- `partie.ecouter(MonEvent.class)` retient les événements ; à appeler avant l'action qui les déclenche.
- `partie.jour(5)` et `partie.nuit(5)` déclenchent ce jour ou cette nuit sans attendre.
- `partie.evenementAleatoire(cle)` active un événement aléatoire ; `partie.fixerHasard(UnEvent.class, graine)` rend un tirage au sort prévisible.
- `partie.modifier(UnEvent.class, event -> ...)` change ou annule un événement, comme le ferait un rôle.
- L'Honneur de tous les joueurs commence à 0.
- `joueur.attendreEffet(...)`, `attendreMessage(...)` et `attendreVieMax(...)` vérifient ce que vit le joueur ; `attendreDemiVitesse(...)` sert pour le Speed 0.5, qui n'est pas une potion.
- Tout accès direct à l'API passe par `partie.surServeur(() -> ...)`.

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
