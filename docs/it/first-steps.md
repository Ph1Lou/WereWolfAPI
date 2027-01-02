# Primi passi

## Prerequisiti

- Conoscere Java
- Saper leggere

## Passo 1: creare il progetto

Create un progetto Java con WereWolfAPI come unica dipendenza. Non servono né Bukkit né Spigot. Con Maven:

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

## Passo 2: scrivere la classe principale

Estende `WereWolfAddon` e porta l'annotazione `@ModuleWerewolf`, spiegata nella pagina [Le chiavi](keys.md). Non c'è nessun `plugin.yml`.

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

!!! info "Da sapere"
    `onEnable` viene chiamato all'avvio del server, prima della prima partita, e `onDisable` al suo arresto. Entrambi sono facoltativi. L'istanza di `GetWereWolfAPI` resta la stessa fino al riavvio del server.

## Passo 3: installare l'addon

Mettete il [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) nella cartella `plugins` del server e il jar del vostro addon in `plugins/WereWolfPlugin/addons`. Poi riavviate il server.

!!! info "Da sapere"
    I file del vostro addon (`getDataFolder()`) sono in una cartella che porta l'inizio della sua chiave: qui `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Attenzione"
    Un addon fatto per una versione precedente, con un `plugin.yml`, non viene più caricato: va riscritto. Un addon non può usare le classi di un altro addon.

È disponibile un [addon di esempio completo](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon). Il seguito: [le chiavi](keys.md).
