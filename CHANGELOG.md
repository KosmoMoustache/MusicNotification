# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

### Fixed

### Deprecated

### Removed

### Changed

### Fixed

### Security

## [3.5.0] - 17/12/2026

- Adds support for Minecraft 26.4

## [3.5.0-pre] - 09/12/2026

- Adds support for Minecraft 26.4

## [3.4.0] - 03/10/2026

- (Jukebox) Keybind is now unassigned by default
- (Jukebox) Added a button to open the Jukebox from the Pause Menu
- (Jukebox) Stop Sound button now redirects to Music & Sound volume options when the volume is off
- (Toast) Fixed blank toast info in 1.21.1 (#152)
- (Toast) Fixed missing pixels
- Fix track Thirteen cover art

### 26.2 & 26.3
- (Jukebox) new ui

## [3.3.2] - 19/09/2026

- Fix crash when notification style is set to Compact with Fabric

## [3.3.1] - 12/08/2026

- Fix support for the Vanilla Backport mod

## [3.3.0] - 08/08/2026

- Backport Vanilla's Music Frequency feature to Minecraft 1.21.1 and 1.21.4.
- Add proper support for the Vanilla Backport mod by ItsBlackgear through a built-in resource pack.
- Fix the Mute Self option
- Restore the Mute All option, which was removed several versions ago
- Fix Boss track author typo 

## [3.2.1] - 21/07/2026

- Fix crash on NeoForge 1.21.1

## [3.2.0] - 15/07/2026

- Fix 26.2 new sounds not playable in Jukebox menu
- Added a new filter section in the jukebox menu to filter songs namespace, very work-in-progess, toggleable in config
- Fix crash when trying to get item texture in title menu
- Fix dark_mode pack mcmeta version

## [3.1.0] - 17/06/2026

- Adds support for Minecraft 26.2
- Removed unavailable tracks from Jukebox menu

## [3.0.1] - 05/05/2025

- Ported to 1.21.4
- Fix built-in resource pack incompatibility

## [3.0.0] - 21/12/2025

- Added Support for 1.21.7 to 1.21.11 for Fabric and NeoForge
- Added new notification styles, action bar, compact
- Added new client only command `/jukeboxsong` for getting info on registered Jukebox songs
- JSON schema of musics.json has been modified, see the documentation for more details. There should be no breaking
  change with the
  previous versions.
- Change to the mod architecture, using Stonecutter preprocessor for multi-version support

### Known Issues

- Translation for Italian, Chinese and Chinese (Taiwan) are incomplete

## [2.3.2] - 2025-03-30

### Added

- Support for 1.21.5
- Italian translation

## [2.3.1] - 2024-12-16

### Fixed

- Fix incompatibility issue with Remove Reloading Screens by initializing the mod sooner (#66)

## [2.3.0] - 2024-12-15

- Key 'soundtrack' in musics.json is no longer supported

### Fixed

- Long title, author and album name where cut in the toast
- Wrong version pack format

## [2.2.2] - 2024-12-01

- Support for 1.21.4

## [2.2.1] - 2024-10-23

- Support for 1.21.3 (compatible with 1.21.2)

## [2.2.0] - 2024-10-23

- Support for 1.21.2

## [2.1.0] - 2024-07-30

### Added

- Support for NeoForge

## [2.0.3] - 2024-07-05

### Added

- Add a new config option, "List of sounds events ignored", sound in this list will not display notification when
  played. (default to "minecraft:block.note_block.*", ignore every sound event for note blocks)

## [2.0.2] - 2024-06-13

### Added

- Back button in Jukebox Menu
- Dark Mode built-in resource pack thanks to [Knewest](https://github.com/Knewest)

## [2.0.1] - 2024-05-09

### Added

- New toast icon thanks to @carotteatomique #33

## [2.0.0] - 2024-05-06

### Added

- Simplified Chinese translation thanks to [Chiloven945](https://github.com/Chiloven945)
- New mod logo thanks to [akairoo](https://dribbble.com/akairoo)
- GUI to play musics on demands

### Changed

- Changed key 'soundtrack' to 'album' in musics.json (soundtrack key is still supported for compatibility)

## [1.6.1] - 2024-01-29

### Fixed

- Typo in path to Trails and tales album cover

## [1.6.0] - 2024-01-27

### Added

- Allow mods/resource pack to provide their own musics.json #21
- Album Cover are now retrieve from musics.json

### Changed

- Use the new sprite system
- Renamed settings MUTE_MOD to MUTE_SELF

## [1.5.2] - 2024-01-10

### Fixed

- Tracks "Comforting Memories", "Floating Dream", and "An Ordinary Day" were credited to Lena Raine instead of Kumi
  Tanioka (thanks @BeeTeeKay64)

## [1.5.1] - 2023-12-14

### Fixed

- Compatibility with mod that change toast sound (Better Recipe Book), if a similar mod is installed, you will not be
  able to configure the mute setting

## [1.5.0] - 2023-11-18

### Added

- Support to 1.20.2

### Changed

- DISABLE_TOAST_SOUND dropdown config options from `VANILLA, DISABLE_THIS, DISABLE_ALL` to `VANILLA, MUTE_MOD, MUTE_ALL`

### Fixed

- Update translations

## [1.4.0] - 2023-06-18

### Added

- Support to 1.20.1

## [1.3.0] - 2023-05-09

### Added

- Added new texture for the music discs (tanks to @YaCCBoy)
- Added support for option 'Notification Time'

### Removed

- Removed unused code

### Update

- Translation update

## [1.2.0] - 2023-05-08

- Change to how musics.json is loaded. Resource pack can now replace the default musics.json
- Bumped Cloth config and Mod Menu version

## [1.1.0] - 2023-01-23

### Added

- Support to 1.19.4
- Removed LibGui dependency and gui code