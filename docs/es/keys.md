# Las claves

El plugin LG UHC usa un sistema de claves para gestionar sus textos y registrar los roles. Todos los textos están reunidos en un archivo JSON.

## Ejemplo

```json
{
  "mon_addon": {
    "nom": "Un nombre único",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "Puedes cambiar de forma."
      }
    }
  }
}
```

## Principio

Una clave es la ruta hacia un valor, con puntos como separadores. En el ejemplo anterior, la clave del valor «Barbapapa» es `mon_addon.roles.barbapapa.display`.

!!! danger "Atención"
    Cada clave debe ser única. Dos addons con claves idénticas entran en conflicto.

!!! danger "Atención"
    Tus claves no deben empezar por `werewolf.`, reservado al plugin.

## Registrar tu addon

El registro se hace con la anotación `@ModuleWerewolf`, encima de la clase principal de tu plugin. `key` es la clave del nombre del addon: aquí se llama, por tanto, «Un nombre único».

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` es el nombre del archivo del idioma predeterminado: aquí `fr_FR.json`, que se coloca en la carpeta `resources` del proyecto. Se usa si tu addon no tiene el idioma del servidor. Puedes ofrecer varios idiomas, con un archivo por idioma.

## Comprobar el registro

Compila el addon y ponlo en el servidor. Debe aparecer en el menú, arriba a la derecha de `/a config`.

Si no es así, mira los registros del servidor: una línea `Addon mon_addon loaded from …` anuncia cada addon cargado.
