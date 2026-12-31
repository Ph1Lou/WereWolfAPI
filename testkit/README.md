# Kit de test

Teste [WereWolfPlugin](https://github.com/Ph1Lou/WereWolfPlugin) et ses addons sur de vrais serveurs Spigot, avec des bots à la place des joueurs.

> **Étape 1 : test de démarrage.** Écrire un test pour un rôle précis n'est pas encore possible.

## Ce qui est vérifié

1. Le serveur démarre et les plugins s'activent.
2. Des joueurs rejoignent la partie et restent connectés.
3. Le plugin répond à `/ww`.
4. Aucune erreur venant de WereWolfPlugin ou de l'addon n'apparaît dans les logs, arrêt du serveur compris.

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
```

La console complète de chaque serveur est jointe à l'exécution.

## Sur son ordinateur

Il faut Node 22, Git et la version de Java du serveur : 8 jusqu'à la 1.16, 17 jusqu'à la 1.20.4, 21 ensuite, 25 à partir de la 26.1. Sous Windows, lancer ces commandes dans Git Bash. Elles se lancent depuis le dossier `testkit`.

```bash
npm ci
scripts/construire-spigot.sh 1.8.8 serveurs/spigot-1.8.8.jar
EULA=true node bin/tester.js --version 1.8.8 --serveur serveurs/spigot-1.8.8.jar \
  --plugin werewolfplugin.jar --addon mon-addon.jar
```

`EULA=true` signifie que vous acceptez l'[EULA de Minecraft](https://aka.ms/MinecraftEULA).

## Tester le kit

`npm test` utilise un faux serveur (`outils/faux-serveur.mjs`) : ni Java ni Spigot ne sont nécessaires.
