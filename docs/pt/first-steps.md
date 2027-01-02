# Primeiros passos

## Pré-requisitos

- Conhecer Java
- Saber ler

## Etapa 1: criar o projeto

Crie um projeto Java com a WereWolfAPI como única dependência. Você não precisa nem do Bukkit nem do Spigot. Com Maven:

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

## Etapa 2: escrever a classe principal

Ela estende `WereWolfAddon` e tem a anotação `@ModuleWerewolf`, explicada na página [As chaves](keys.md). Não há `plugin.yml`.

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

!!! info "Bom saber"
    `onEnable` é chamado quando o servidor inicia, antes da primeira partida, e `onDisable` quando ele para. Os dois são opcionais. A instância de `GetWereWolfAPI` é a mesma até o servidor reiniciar.

## Etapa 3: instalar o addon

Coloque o [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/) na pasta `plugins` do servidor e o jar do seu addon em `plugins/WereWolfPlugin/addons`. Depois, reinicie o servidor.

!!! info "Bom saber"
    Os arquivos do seu addon (`getDataFolder()`) ficam em uma pasta com o início da chave dele: aqui, `plugins/WereWolfPlugin/addons/mon_addon`.

!!! warning "Atenção"
    Um addon feito para uma versão antiga, com um `plugin.yml`, não é mais carregado: é preciso reescrevê-lo. Um addon não pode usar as classes de outro addon.

Há um [addon de exemplo completo](https://github.com/Ph1Lou/WereWolfPlugin/tree/master/tests/addon). A seguir: [as chaves](keys.md).
