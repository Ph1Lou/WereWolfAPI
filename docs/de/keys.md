# Die Schlüssel

Das Plugin LG UHC verwaltet seine Texte und registriert die Rollen mit einem System von Schlüsseln. Alle Texte stehen in einer JSON-Datei.

## Beispiel

```json
{
  "mon_addon": {
    "nom": "Ein eindeutiger Name",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "Du kannst deine Gestalt ändern."
      }
    }
  }
}
```

## Prinzip

Ein Schlüssel ist der Pfad zu einem Wert, mit Punkten als Trennzeichen. Im Beispiel oben ist der Schlüssel des Wertes „Barbapapa“ `mon_addon.roles.barbapapa.display`.

!!! danger "Achtung"
    Jeder Schlüssel muss eindeutig sein. Zwei Addons mit gleichen Schlüsseln geraten in Konflikt.

!!! danger "Achtung"
    Deine Schlüssel dürfen nicht mit `werewolf.` beginnen, das ist dem Plugin vorbehalten.

## Dein Addon registrieren

Registriert wird mit der Annotation `@ModuleWerewolf` über der Hauptklasse deines Plugins. `key` ist der Schlüssel für den Namen des Addons: Hier heißt es also „Ein eindeutiger Name“.

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` ist der Name der Standard-Sprachdatei: hier `fr_FR.json`, abzulegen im Ordner `resources` des Projekts. Sie wird verwendet, wenn dein Addon die Sprache des Servers nicht enthält. Du kannst mehrere Sprachen anbieten, mit einer Datei pro Sprache.

## Die Registrierung prüfen

Kompiliere das Addon und lege es auf den Server. Es muss im Menü oben rechts in `/a config` erscheinen.

Wenn nicht, sieh in die Logs des Servers: Eine Zeile `Addon mon_addon loaded from …` meldet jedes geladene Addon.
