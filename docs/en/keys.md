# Keys

The LG UHC plugin uses a system of keys to manage its texts and register roles. All texts are gathered in a JSON file.

## Example

```json
{
  "mon_addon": {
    "nom": "A unique name",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "You can change shape."
      }
    }
  }
}
```

## How it works

A key is the path to a value, with dots as separators. In the example above, the key of the value "Barbapapa" is `mon_addon.roles.barbapapa.display`.

!!! danger "Warning"
    Each key must be unique. Two addons with identical keys conflict.

!!! danger "Warning"
    Your keys must not start with `werewolf.`, which is reserved for the plugin.

## Registering your addon

An addon is registered with the `@ModuleWerewolf` annotation, above the main class of your plugin. `key` is the key of the addon's name: here, it is therefore called "A unique name".

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` is the name of the default language file: here `fr_FR.json`, to be placed in the project's `resources` folder. It is used if your addon does not have the server's language. You can provide several languages, with one file per language.

## Checking the registration

Build the addon and put it on the server. It should appear in the menu at the top right of `/a config`.

If it does not, look at the server logs: a line `Addon mon_addon loaded from …` announces each loaded addon.
