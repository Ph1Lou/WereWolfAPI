# As chaves

O plugin LG UHC usa um sistema de chaves para gerenciar seus textos e registrar os papéis. Todos os textos ficam reunidos em um arquivo JSON.

## Exemplo

```json
{
  "mon_addon": {
    "nom": "Um nome único",
    "roles": {
      "barbapapa": {
        "display": "Barbapapa",
        "description": "Você pode mudar de forma."
      }
    }
  }
}
```

## Princípio

Uma chave é o caminho até um valor, com pontos como separadores. No exemplo acima, a chave do valor “Barbapapa” é `mon_addon.roles.barbapapa.display`.

!!! danger "Atenção"
    Cada chave deve ser única. Dois addons com chaves idênticas entram em conflito.

!!! danger "Atenção"
    Suas chaves não devem começar com `werewolf.`, reservado ao plugin.

## Registrar seu addon

O registro é feito com a anotação `@ModuleWerewolf`, acima da classe principal do seu plugin. `key` é a chave do nome do addon: aqui, portanto, ele se chama “Um nome único”.

```java
@ModuleWerewolf(key = "mon_addon.nom",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr_FR",
        authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
public class MonAddon extends WereWolfAddon {
}
```

`defaultLanguage` é o nome do arquivo do idioma padrão: aqui `fr_FR.json`, a ser colocado na pasta `resources` do projeto. Ele é usado se o idioma do servidor não existir no seu addon. Você pode oferecer vários idiomas, com um arquivo por idioma.

## Verificar o registro

Compile o addon e coloque-o no servidor. Ele deve aparecer no menu, no canto superior direito de `/a config`.

Se não for o caso, veja os logs do servidor: uma linha `Addon mon_addon loaded from …` anuncia cada addon carregado.
