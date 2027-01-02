# إنشاء أمر

الأمر هو صنف، وله ثلاثة أنواع. وكما في الأدوار، يكفي التعليق التوضيحي لتسجيله.

## أمر خاص بدور { #role-command }

للاعب في المباراة يملك دورًا محددًا. ينفذ الصنف `ICommandRole` ويحمل التعليق التوضيحي `@RoleCommand`.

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

مع `requiredPower = true`، لا يمكن استخدام الأمر إلا إذا كان اللاعب لا يزال يملك قدرته. ويجب عندئذ أن ينفذ الدور `IPower`.

## أمر خاص بلاعب { #player-command }

لأمر متاح أيضًا خارج المباراة. ينفذ الصنف `ICommand` ويحمل التعليق التوضيحي `@PlayerCommand`.

```java
@PlayerCommand(key = "mon_addon.commands.player.bonjour.command",
        descriptionKey = "mon_addon.commands.player.bonjour.description")
public class CommandBonjour implements ICommand {

    @Override
    public void execute(WereWolfAPI game, OnlinePlayer player, String[] args) {
    }
}
```

## أمر إداري { #admin-command }

ينفذ الصنف `ICommand` ويحمل التعليق التوضيحي `@AdminCommand`. يمكن للمضيفين استخدامه افتراضيًا؛ أضف `moderatorAccess = true` للمشرفين.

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

## ترك الإضافة تتحقق من المعاملات { #letting-the-plugin-check-the-parameters }

صرّح بالمعاملات باستخدام `args` ونفّذ `IParameterizedCommandRole`، أو `IParameterizedCommand` لأوامر اللاعبين والإدارة. تتحقق الإضافة من المعاملات، وتعرض رسائل الخطأ، وتعطيك القيم جاهزة للاستخدام.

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
