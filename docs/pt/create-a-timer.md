# Criar um temporizador

## Com um papel, um cenário, um evento ou uma configuração

Um temporizador pode ser declarado diretamente na anotação de um papel, de um cenário, de um evento aleatório ou de uma configuração:

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF,
        timers = {
                @Timer(key = "mon_addon.timers.transformation", defaultValue = 45, meetUpValue = 45),
                @Timer(key = "mon_addon.timers.repos", defaultValue = 10 * 60, meetUpValue = 5 * 60)
        })
```

As durações são em segundos.

## À parte

Um temporizador também pode ter sua própria classe, que estende `ListenerWerewolf` e leva a anotação `@Timer`:

```java
@Timer(key = "mon_addon.timers.bordure",
        defaultValue = 60 * 60,
        meetUpValue = 30 * 60,
        decrement = true,
        onZero = BorderStartEvent.class)
public class BorderBegin extends ListenerWerewolf {

    public BorderBegin(WereWolfAPI game) {
        super(game);
    }
}
```

`onZero` é o evento disparado quando o temporizador chega a zero. Sua classe deve ter um construtor sem parâmetros.

!!! warning "Atenção"
    Um temporizador diminui sozinho se `decrement` for verdadeiro. Com `decrementAfterRole`, ele começa após o anúncio dos papéis. Com `decrementAfterTimer`, ele começa após o temporizador cuja chave você informar.

!!! warning "Atenção"
    O texto associado à chave do temporizador deve conter `&timer&` para mostrar seu valor.
