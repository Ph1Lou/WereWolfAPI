# Plugin LG UHC API

[![](https://javadoc.jitpack.io/v/Ph1Lou/WereWolfAPI.svg)](https://javadoc.jitpack.io/#Ph1Lou/WereWolfAPI)

[![Crowdin](https://badges.crowdin.net/plugin-werewolf-uhc/localized.svg)](https://crowdin.com/project/plugin-werewolf-uhc)

Une API pour intéragir avec le plugin de LG UHC By Ph1Lou

# Java-Doc

<https://javadoc.jitpack.io/com/github/Ph1Lou/WereWolfAPI/werewolfapi/master-SNAPSHOT/javadoc/>

## Getting Started

Cette API permet d'écrire des addons pour le plugin LG UHC, sans dépendre de Bukkit ni de Spigot. Un addon est un jar à
déposer dans `plugins/WereWolfPlugin/addons`.

### Organisation

- `api` : ce que voient les addons. Aucune dépendance vers un serveur.
- `bukkit` : ce qui la fait marcher sur Spigot. Réservé à WereWolfPlugin.
- `testkit` : tests sur de vrais serveurs.

### Tutoriel

<https://doc-werewolfapi.ph1lou.fr/>

Le texte est dans le dossier `docs/`. Il est publié automatiquement à chaque modification sur `master`. Pour l'essayer chez
soi : `pip install -r requirements-docs.txt`, puis `zensical serve`.

## Authors

* **Ph1Lou* - *Initial work* - [PurpleBooth](https://github.com/Ph1Lou)

## License

This project is licensed under the GNU Affero General Public License v3.0 - see the [LICENSE](LICENSE) file for details



