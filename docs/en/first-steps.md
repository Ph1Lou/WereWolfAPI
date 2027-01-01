# First steps

## Requirements

- Knowing Java
- Knowing the Spigot API
- Being able to read

## Step 1: create the plugin

- Set up a standard Spigot plugin.
- Get the [LG UHC plugin](https://www.spigotmc.org/resources/loup-garou-uhc-werewolf-uhc.73113/), which your addon needs to run.

## Step 2: declare the dependency

In your plugin's `plugin.yml`, add these lines:

```yaml
load: STARTUP
depend: [WereWolfPlugin]
```

!!! info "Good to know"
    WereWolfPlugin starts at `STARTUP`, that is, before the world is generated. Loading your addon at `STARTUP` too is therefore recommended.

!!! info "Good to know"
    The second line loads your addon after WereWolfPlugin, and prevents it from loading if that plugin is missing.

## Step 3: get the API

It is finally time to get the first object of the API, preferably in your `onEnable`:

```java
GetWereWolfAPI ww = getServer().getServicesManager().load(GetWereWolfAPI.class);
```

!!! info "Good to know"
    The `GetWereWolfAPI` instance stays the same until the server restarts.

That is all you need to start developing your addon. Next: [keys](keys.md).
