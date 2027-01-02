# Создать роль

## Структура { #structure }

Роль — это класс, который расширяет:

- `RoleWereWolf` для роли Оборотня;
- `RoleImpl` для роли Жителя;
- `RoleNeutral` для нейтральной роли.

```java
@Role(key = "mon_addon.roles.barbapapa.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF)
public class Barbapapa extends RoleWereWolf {

    public Barbapapa(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(this.game, this)
                .setDescription(this.game.translate("mon_addon.roles.barbapapa.description"))
                .build();
    }

    @Override
    public void recoverPower() {
        // Силы, получаемые при объявлении ролей, кроме предметов и эффектов зелий
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Эффекты зелий, получаемые при объявлении ролей
    }
}
```

- `getDescription` вызывается, когда запрашивают описание роли. `DescriptionBuilder` его оформляет.
- `recoverPower` вызывается при объявлении ролей, для всех сил, кроме эффектов зелий: дополнительные сердца, команда, которую нужно выполнить за несколько минут…
- `recoverPotionEffect` вызывается при объявлении ролей, для эффектов зелий.

!!! danger "Внимание"
    `this.getPlayerWW()` возвращает игрока с этой ролью, даже если он не в сети. `getOnlinePlayer()` возвращает подключённого игрока или `null`: никогда не храните его в поле.

!!! info "Полезно знать"
    Класс роли — это слушатель: в нём можно получать события с помощью `@GameEventHandler`.

## Регистрация роли { #registering-the-role }

Достаточно аннотации `@Role`: плагин сам найдёт ваш класс.

!!! warning "Внимание"
    Роли должны находиться в том же пакете, что и главный класс вашего плагина, или в одном из его подпакетов.

`@Role` принимает и настройки: обязательные или несовместимые роли (`requireRoles`, `incompatibleRoles`), ауру по умолчанию (`defaultAura`), [таймеры](create-a-timer.md) или [конфигурации](create-a-configuration.md).

## Выдача предметов при объявлении ролей { #giving-items-when-roles-are-announced }

В папке `resources` вашего плагина создайте файлы `stuffRole.yml` и `stuffMeetUp.yml`. Например:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` загружается по умолчанию, а `stuffMeetUp.yml` — при нажатии кнопки MeetUp в меню снаряжения.

!!! info "Полезно знать"
    Эти файлы можно создать в игре: shift-клик по вашей роли, затем снаряжение. После этого сохраните через меню Save. Результат находится в `plugins/WereWolfPlugin/stuffs`.
