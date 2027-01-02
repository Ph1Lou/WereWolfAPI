# Создать команду

Команда — это класс. Есть три вида команд. Как и для ролей, для регистрации достаточно аннотации.

## Команда роли { #role-command }

Для участника игры с определённой ролью. Класс реализует `ICommandRole` и имеет аннотацию `@RoleCommand`.

```java
@RoleCommand(key = "mon_addon.roles.barbapapa.command",
        roleKeys = "mon_addon.roles.barbapapa.display",
        argNumbers = 1,
        requiredPower = true)
public class CommandBarbapapa implements ICommandRole {

    @Override
    public void execute(WereWolfAPI game, IPlayerWW playerWW, String[] args) {
    }
}
```

С `requiredPower = true` команда доступна, только если у игрока ещё есть его сила. В этом случае роль должна реализовать `IPower`.

## Команда игрока { #player-command }

Для команды, доступной и вне игры. Класс реализует `ICommand` и имеет аннотацию `@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Команда администратора { #admin-command }

Класс реализует `ICommand` и имеет аннотацию `@AdminCommand`. Ведущие имеют к ней доступ по умолчанию; добавьте `moderatorAccess = true` для модераторов.

```java
@AdminCommand(key = "mon_addon.commands.admin.pause.command",
        descriptionKey = "mon_addon.commands.admin.pause.description",
        statesGame = {StateGame.START, StateGame.GAME},
        argNumbers = 0)
public class CommandPause implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## Проверка параметров плагином { #letting-the-plugin-check-the-parameters }

Объявите параметры через `args` и реализуйте `IParameterizedCommandRole`, либо `IParameterizedCommand` для команд игрока и администратора. Плагин проверяет параметры, показывает сообщения об ошибках и передаёт вам готовые значения.

```java
@RoleCommand(key = "mon_addon.roles.barbapapa.command_cible",
        roleKeys = "mon_addon.roles.barbapapa.display",
        argNumbers = 1,
        args = @Params(players = @PlayerArg(index = 0, states = StatePlayer.ALIVE, excludeSelf = true)))
public class CommandCible implements IParameterizedCommandRole {

    @Override
    public void execute(WereWolfAPI game, IPlayerWW playerWW, CommandContext ctx) {
        IPlayerWW cible = ctx.player(0);
    }
}
```
