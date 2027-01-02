# Primeros pasos

## Requisitos

- Conocer Java
- Saber leer

## Paso 1: crear el proyecto

Crea un proyecto Java con WereWolfAPI como única dependencia. No necesitas ni Bukkit ni Spigot. Con Maven:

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

## Paso 2: escribir la clase principal

Extiende `WereWolfAddon` y lleva la anotación `@ModuleWerewolf`, explicada en la página [Las claves](keys.md). No hay `plugin.yml`.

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

!!! info "Conviene saberlo"
    `onEnable` se llama al arrancar el servidor, antes de la primera partida, y `onDisable` al detenerlo. Las dos son opcionales. La instancia de `GetWereWolfAPI` es la misma hasta que se reinicia el servidor.

## Paso 3: instalar el addon

Pon el [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) en la carpeta `plugins` del servidor y el jar de tu addon en `plugins/WereWolfPlugin/addons`. Después, reinicia el servidor.

!!! info "Conviene saberlo"
    Los archivos de tu addon (`getDataFolder()`) están en una carpeta que lleva el principio de su clave: aquí, `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Atención"
    Un addon hecho para una versión anterior, con un `plugin.yml`, ya no se carga: hay que reescribirlo. Un addon no puede usar las clases de otro addon.

Hay un [addon de ejemplo completo](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon). Lo siguiente: [las claves](keys.md).
