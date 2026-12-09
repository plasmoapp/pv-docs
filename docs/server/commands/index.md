# Commands & Permissions

List of all the commands & permissions.

| Command and aliases                    | Description                                                                                                   | Permission                | Default |
| -------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------- | ------- |
| `/vmute <targets> [duration] [reason]` | Mute players on the server                                                                                    | `pv.mute`                 | op      |
| `/vunmute <targets>`                   | Unmute players on the server. Also accepts the UUID of a muted player                                         | `pv.unmute`               | op      |
| `/vmutelist`                           | Show the list of muted players                                                                                | `pv.mutelist`             | op      |
| `/vreload`                             | Reload the plugin                                                                                             | `pv.reload`               | op      |
| `/vrc`                                 | Reconnect the client                                                                                          | `pv.reconnect`            | true    |
| `/vlist`                               | Show the list of players with the mod installed                                                               | `pv.list`                 | true    |
| `none`                                 | Allows player to use the default proximity voice chat                                                         | `pv.activation.proximity` | true    |
| `none`                                 | Allows player to hear from the camera position. With `false` player will hear audio from the player position. | `pv.allow_freecam`        | true    |

`<targets>` accepts player names and target selectors, e.g. `/vmute @a[distance=..10] 5m`.

`/vrc` reconnects the player that runs the command, so `/execute as <player> run vrc` reconnects `<player>`.

Commands can be used in command blocks and datapack functions.

::: tip

You can set `pv.activation.*` to `false` to prevent players from talking completely.

:::
