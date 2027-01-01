# Primeiros passos

## Pré-requisitos

- Conhecer Java
- Conhecer a API do Spigot
- Saber ler

## Etapa 1: criar o plugin

- Crie um plugin Spigot padrão.
- Baixe o [plugin LG UHC](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/), necessário para executar seu addon.

## Etapa 2: declarar a dependência

No `plugin.yml` do seu plugin, adicione estas linhas:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "Bom saber"
    O WereWolfPlugin inicia no `STARTUP`, ou seja, antes da geração do mundo. Por isso, recomenda-se carregar também o addon no `STARTUP`.

!!! info "Bom saber"
    A segunda linha carrega seu addon depois do WereWolfPlugin e impede o carregamento se esse plugin estiver ausente.

## Etapa 3: obter a API

Finalmente chegou a hora de obter o primeiro objeto da API, de preferência no seu `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "Bom saber"
    A instância de `GetWereWolfAPI` é a mesma até o servidor reiniciar.

Pronto, você tem tudo o que precisa para começar a desenvolver seu addon. A seguir: [as chaves](keys.md).
