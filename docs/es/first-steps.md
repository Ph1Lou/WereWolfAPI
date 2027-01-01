# Primeros pasos

## Requisitos

- Conocer Java
- Conocer la API de Spigot
- Saber leer

## Paso 1: crear el plugin

- Crea un plugin de Spigot estándar.
- Descarga el [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/), necesario para ejecutar tu addon.

## Paso 2: declarar la dependencia

En el `plugin.yml` de tu plugin, añade estas líneas:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "Conviene saberlo"
    WereWolfPlugin arranca en `STARTUP`, es decir, antes de generar el mundo. Por eso se recomienda cargar también el addon en `STARTUP`.

!!! info "Conviene saberlo"
    La segunda línea carga tu addon después de WereWolfPlugin e impide cargarlo si falta ese plugin.

## Paso 3: obtener la API

Por fin ha llegado el momento de obtener el primer objeto de la API, preferiblemente en tu `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "Conviene saberlo"
    La instancia de `GetWereWolfAPI` es la misma hasta que se reinicia el servidor.

Ya tienes todo lo necesario para empezar a desarrollar tu addon. Lo siguiente: [las claves](keys.md).
