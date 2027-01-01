# Primi passi

## Prerequisiti

- Conoscere Java
- Conoscere l'API Spigot
- Saper leggere

## Passo 1: creare il plugin

- Create un plugin Spigot standard.
- Scaricate il [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/), necessario per avviare il vostro addon.

## Passo 2: dichiarare la dipendenza

Nel `plugin.yml` del vostro plugin, aggiungete queste righe:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "Da sapere"
    WereWolfPlugin si avvia allo `STARTUP`, cioè prima della generazione del mondo. Si consiglia quindi di caricare anche il proprio addon allo `STARTUP`.

!!! info "Da sapere"
    La seconda riga carica il vostro addon dopo WereWolfPlugin e impedisce di caricarlo se questo plugin è assente.

## Passo 3: recuperare l'API

È finalmente arrivato il momento di recuperare il primo oggetto dell'API, preferibilmente nel vostro `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "Da sapere"
    L'istanza di `GetWereWolfAPI` resta la stessa fino al riavvio del server.

Ecco tutto ciò che serve per iniziare a sviluppare il vostro addon. Il seguito: [le chiavi](keys.md).
