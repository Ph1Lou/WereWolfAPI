# Le chiavi

Il plugin LG UHC usa un sistema di chiavi per gestire i suoi testi e registrare i ruoli. Tutti i testi sono raccolti in un file JSON.

## Esempio

```json
{
  "mon_addon": {
    "nom": "Un nome unico",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "Potete cambiare forma."
      }
    }
  }
}
```

## Principio

Una chiave è il percorso verso un valore, con dei punti come separatori. Nell'esempio sopra, la chiave del valore «Barbapapa» è `mon_addon.roles.barbapapa.display`.

!!! danger "Attenzione"
    Ogni chiave deve essere unica. Due addon con chiavi identiche entrano in conflitto.

!!! danger "Attenzione"
    Le vostre chiavi non devono iniziare con `werewolf.`, riservato al plugin.

## Registrare il vostro addon

La registrazione si fa con l'annotazione `@ModuleWerewolf`, sopra la classe principale del vostro plugin. `key` è la chiave del nome dell'addon: qui si chiama quindi «Un nome unico».

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` è il nome del file della lingua predefinita: qui `fr_FR.json`, da mettere nella cartella `resources` del progetto. Viene usato se la lingua del server non esiste nel vostro addon. Potete fornire più lingue, con un file per lingua.

## Verificare la registrazione

Compilate l'addon e mettetelo sul server. Deve apparire nel menu in alto a destra di `/a config`.

Se non è così, guardate i log del server: una riga `Addon mon_addon loaded from …` annuncia ogni addon caricato.
