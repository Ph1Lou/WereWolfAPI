# Crear un rol

## Estructura

Un rol es una clase que extiende:

- `RoleWereWolf` para un rol de Hombre Lobo;
- `RoleImpl` para un rol de Aldeano;
- `RoleNeutral` para un rol Neutral.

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
        // Poderes recibidos al anunciar los roles, salvo objetos y efectos de poción
    }

    @Override
    public void recoverPotionEffect() {
        super.recoverPotionEffect();
        // Efectos de poción recibidos al anunciar los roles
    }
}
```

- `getDescription` se llama cuando se pide la descripción del rol. `DescriptionBuilder` le da formato.
- `recoverPower` se llama al anunciar los roles, para todos los poderes salvo los efectos de poción: corazones adicionales, un comando que usar en pocos minutos…
- `recoverPotionEffect` se llama al anunciar los roles, para los efectos de poción.

!!! danger "Atención"
    `this.getPlayerWW()` devuelve el jugador que tiene este rol, aunque esté desconectado. `getOnlinePlayer()` devuelve el jugador conectado, o `null`: nunca lo guardes en un campo.

!!! info "Conviene saberlo"
    Una clase de rol es un listener: puedes recibir eventos en ella con `@GameEventHandler`.

## Registrar el rol

La anotación `@Role` basta: el plugin encuentra tu clase por sí solo.

!!! warning "Atención"
    Los roles deben estar en el mismo paquete que la clase principal de tu plugin, o en uno de sus subpaquetes.

`@Role` también acepta ajustes, como los roles requeridos o incompatibles (`requireRoles`, `incompatibleRoles`), el aura predeterminada (`defaultAura`), [temporizadores](create-a-timer.md) o [configuraciones](create-a-configuration.md).

## Dar objetos al anunciar los roles

En la carpeta `resources` de tu plugin, crea los archivos `stuffRole.yml` y `stuffMeetUp.yml`. Por ejemplo:

```yaml
"mon_addon.roles.barbapapa.display":
  '0':
    ==: org.bukkit.inventory.ItemStack
    type: GOLDEN_APPLE
    amount: 3
```

`stuffRole.yml` se carga por defecto, y `stuffMeetUp.yml` cuando se pulsa el botón MeetUp del menú de equipamiento.

!!! info "Conviene saberlo"
    Puedes generar estos archivos en el juego: shift-clic en tu rol y luego en el equipamiento. Después guarda con el menú Save. El resultado está en `plugins/WereWolfPlugin/stuffs`.
