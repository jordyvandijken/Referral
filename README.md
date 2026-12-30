# Referral

Spigot plugin for recording player referrals and rewarding referrers and referred players. Supports SQLite (local) and MySQL, optional confirmation, time/playtime/IP limits, milestone rewards, and PlaceholderAPI.

## Development


Requires JDK 17 or newer.

```sh
mvn clean package
```

The shaded plugin jar is written to `target/Referral-2.2.5.jar`.

## Commands

The invited player runs `/ref <player>` to tell the server who invited them. With `usePlayerConfirm: true`, the inviter accepts or rejects the referral using the buttons in chat or the commands below.

| Command | Description | Permission |
| --- | --- | --- |
| `/ref <player>` | Declare `<player>` as your inviter | `Referral.ReferPlayer` |
| `/ref total [player]` | Show your referral total, or an online player's total | `Referral.RefCount` |
| `/ref top` | Show the referral leaderboard | `Referral.RefTop` |
| `/ref accept <player>` | Accept a referral request from `<player>` | `Referral.RefAccept` |
| `/ref reject <player>` | Reject a referral request from `<player>` | `Referral.RefReject` |
| `/ref help` | List available commands | — |
| `/ref reload` | Reload configuration, database connection, and rewards | `Referral.RefReload` |
| `/ref admin reset <player\|*>` | Reset referral data for a player, or everyone with `*` | `Referral.RefAdmin` |
| `/ref admin remove <player\|*>` | Remove a player from the database, or everyone with `*` | `Referral.RefAdmin` |

`Referral.Admin` controls whether `/ref help` shows the admin commands. Grant permission nodes through your permissions plugin.

## Placeholders

| Placeholder | Value |
| --- | --- |
| `%referral_total%` | Number of players referred by the player |
| `%referral_refed%` | `true` or `false`, whether the player has been referred |
| `%referral_referred_by%` | Name of the player's referrer, or `None` |

The referral placeholders work through the plugin's PlaceholderAPI expansion when PlaceholderAPI is enabled, and are also replaced in configured messages without PlaceholderAPI.

## Configuration

`config.yml` contains commented settings for:

- Database: `db: local` (SQLite) or `db: mysql`, plus connection details and `table`.
- Referral behavior: confirmation, referral time limit, minimum playtime, same-IP limits, and mutual referrals.
- Rewards: `playerRefers` and `playerReferd` command lists, and milestone rewards under `rewards`.
- Messages: all player-facing text, including clickable accept/decline labels.
