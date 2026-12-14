### version scheme
`overhaul.feature.hotfix`
- **overhaul** number is increased when significant parts of code are replaced or introduced
- **feature** number is increased when a new feature is added, and resets after an overhaul
- **hotfix** number is increased when something minor is tweaked or a bug is fixed, and resets after a new feature

this mimics the version scheme used by minecraft between 2011 and 2024 and aims to communicate changes about the mod without making promises regarding compatibility.

### to-do maybe:
- sleet
- hail
- weather transitions
- splash replacement - splatter
- new streaks
- rain refraction when shader pack enabled?

# v4.0.5
- Added minecraft 26.4 support
- updated chinese translations (ty Sasaki-Akari)
- sync registries config option now only shows in fabric versions above 1.20.1
- wind is no longer calculated if its strength is 0
- streaks now use the full particle config except for where they dont (rotation, fade type, spawn location)
- fixed streaks sliding through blocks and creating drips indoors

# v4.0.4
###### Nov 19, 2026
Compatibility update part 2. Improves support for: Sable (create aeronautics), Puddles & Floods, Iris, Rain Shield, Ecliptic Seasons, and potentially others

- updated neoforge support for 1.21.9+
- particles with the block spawn type can now spawn on block faces that are facing a collisionless block if said block is in the blocks list
  - ripples now spawn on the puddles from Puddles & Floods
- rain and heavy rain now fade in and out with the intensity level of their respective weather types
- weather particles now respect rain shield's weather cancellation
- fixed sable sub-levels taking control of weather particle velocity, causing particles to get stuck on sub-levels
- fixed collision animation
  - playing twice as fast due to duplicate method call
  - causing jittering by not interpolating due to old size being updated at the wrong time
- fixed heavy rain sometimes appearing during the transition to or from clear weather due to weird vanilla mechanics
- fixed density dropping drastically during movement due to density movement multiplier only updating in intervals
- fixed 'Don't tint water particles when using shaderpack' compat option not applying to vanilla particles
- fixed long config text inputs becoming cut off when opening the gui due to the max length being set too late
- fixed default rain rendering while disabled in versions below mc21.1 when ecliptic seasons is installed

# v4.0.3
###### Nov 4, 2026

Compatibility update part 1: This version fixes issues affecting Iris, Ad Astra, and the arbitrary number of other mods that worsened texture corruption

- added `/particlerain biometags` command and debug screen entry for biome tags (helpful for custom particle config)
- optimized surface particle spawning (10x less spawn attempts)
  - fixes a race condition where surface particle spawns outcompeted sky particle spawns, resulting in decreased rain density
  - relative density values increased for all surface particles (shrubs, fog, and dust haze) to account for decreased spawn frquency (visual density is unchanged)
- config changes
  - percentage sliders no longer display fractional values as it is no longer required due to the above
  - replaced 'density' and 'max particle amount' performance options with 'particle amount'
  - replaced 'storm particle density' performance option with 'storm particle spawn multiplier'
  - replaced 'render default weather' compatibility option with separate toggles for rain and snow
- reversed wind direction because it going in the opposite direction to the clouds was silly
- fog tint is now brighter when not raining and smoothly changes with the rain level
- fixed transparency issue rendering fog and blended particles in minecraft 1.21.9 and up with iris shader packs due to using the wrong render pipeline
- fixed wind sound and sandstorms appearing on the moon (and all other non overworld biomes)
  - behaviour on forge may differ slightly as it does not have its own overworld tag and minecraft's is used instead
- removed forge tags from fabric and neoforge builds
- fixed corrupt rain and snow sprites from improper memory allocation during texture loading (ty LilleboHaugen)

# v4.0.2
###### Oct 9, 2026
- fixed crash rendering fog/blended particles when improved transparency is enabled in minecraft 26.3
- fixed fog/blended particles flickering when items are picked up in 1.20... again
- fixed heightmap calculation fetching collision from wrong block position
- fixed velocity particles becoming invisible without wind (ty CH4ACKO3)
- fixed hardcoded heightmap level height causing rain under high structures on some servers

# v4.0.1
###### Oct 6, 2026
- Fixed crash on load due to obscure accessor mapping error on pre-26.1 fabric

# v4.0.0
###### Oct 6, 2026

dropping the beta tag since all particles (except streaks) are using the customization system now, which was the original point of this update (and multiver) before i did all that other stuff.

- Added Minecraft 26.3 support


- fixed particle count not decreasing when a particle spawn is canceled by the Particle Group
- fixed blended particles being visible through objects in 26.1
- fixed blended particle corrupt rendering regression from beta 1
- fixed wind applying to particles with a wind strength of zero
- fixed particles not appearing on forge due to missing convention tags
- fixed haze effects breaking when viewed through spyglass or at low FOV (fix does not apply to zoom mods)
- fixed surface effects spawning inside blocks at negative coordinates due to a rounding error
- fixed storm weather particles spawning only when not stormy
- fixed dripstone particles not tinting with water/rain color
- fixed ripple texture resolution options not being visible
- fixed rain appearing in unloaded chunks
- fixed streaks floating over the edges of non-full blocks
- fixed texture related config options reloading resource before the config screen closes
- fixed `always` weather option
- fixed config screen flickering on 26.1+
- fixed particle config attempting to load the empty particle entries
- fixed particle collisions not accounting for velocity
- added random Y spawn offset to particles with surface spawn position
- added fade types to particle config
- added horizontal particle rotation type
- added heavy snow and rain during thunderstorms
- reduced distance fading falloff so particles are more visible at a distance
- tweaked rain and snow texturing
  - was previously split into 4 sprites, now is split into 16
  - particle size reduced to fit the new texel density
- ported mist and ripple effect to configurable horizontal particles
- mist after rain no longer spawns in plains biomes (its too overwhelming i dont like it there)
- tweaked spawn randomness such that particles with similar densities will spawn at the same time, allowing for composite effects (see horizontal & vertical fog)
- replaced dust texture with vanilla generic dust texture
- dust and shrubs can now spawn on coarse dirt
- Wind Improvements (ty: plunderpixels)
  - added WindLink compatibility, weather particles move with its wind when it is installed
  - particles from vanilla or other mods now take wind, with the wind strength options shown for them
  - snow can be drawn with WindLink's snowflake sprites, when its config asks for it
  - WindLink can ask for more snow and rain, and for bigger flakes and drops

overview of changes since v3.3.6:
- multiversion support including support for forge loaders
- customizable weather particles
- built-in config and particle editor
- resource packs can load their own weather effects
- weather ignores barriers and other configurable blocks
- various visual improvements to all effects including wind variance, distance fading, and new rotation styles
- puddles removed and expanded into their own mod

# v4 beta 11
###### Aug 23, 2026
- added mc 26.2 support
- added a null check before accessing config (potentially fixing a loading issue on forge platforms)
- added rolling block particles
- raised config text input limit
- fixed shrubs
- fixed issues specific to mc 26.1 and above:
  - fixed after weather period
  - fixed mist not spawning (added `#minecraft:substrate_overworld` to mist blocks list)
  - fixed blended particle alpha masking
- fixed shrub spawn density not displaying correctly in config gui
- fixed biome border particle culling removing particles between biomes with similar climates 
- tweaked algorithm for the wind pattern
- changed wind to apply cumulatively instead of overwriting particle velocity
- updated Ukrainian and Russian translations (thanks: megatocha)
- updated Korean translation (thanks: good7777865)
- re-enabled dust haze by default because its cool as heck

# v4 beta 10
###### May 8, 2026
- updated Simplified Chinese translation (thanks: Sasaki-Akari)
- added option for weather to ignore specific blocks, passing through them instead of being obstructed (thanks: HigorFr)
  - barriers, fences, and signs are ignored by default
- removed incompatibilty warning for async particles
- improved instructions on placeholder particle texture
- added slight variance to map colored effects to improve effect visibility
- re-added haze, disabled by default, improved dust haze
- fixed non-functional underground spawn position option appearing in the config screen
- fixed sky render distance being used for surface particles
- fixed wrong collision size causing particles to clip through thin surfaces in mc`>1.21.9`
- fixed particles inverting/inflating during collision animation
- fixed incompatibility with some weather changing mods (thanks: HigorFr)
- fixed particles spawning incorrectly on servers with modified heightmaps (thanks: HigorFr)

# v4 beta 9
###### Mar 29, 2026
- fixed unreadable config inputs when CaramelChat is installed
- fixed localization breaking decimal number inputs
- readded tooltip descriptions to config entries
- added display units to config entries

# v4 beta 8
###### Mar 25, 2026
- fixed mod not loading on forge due to incorrect metadata
- fixed heavy dust inflating at biome borders
- fixed fog rendering incorrectly with iris
- fixed random crash probably
- improved water tint when shaders are used (can be disabled in config)
- removed shrubs temporarily
- removed support for minecraft 1.21.4, 1.21.5, 1.21.6

# v4 beta 7
###### Mar 24, 2026
- added mc26.1 support
- marked asyncparticles as explicitly incompatible

# v4 beta 6
###### Mar 7, 2026
- new features
  - Added a new default texture for custom particles
  - Added heavy dust
  - Added bounciness field to particle editor
- squashed bugs
  - Fixed weather appearing inside structures at the weather height limit
  - Fixed resource packs failing to load when a weather texture is shorter than 1:4
  - Fixed config number input fields not accepting negative values
  - Fixed cycling buttons sometimes getting stuck
  - Fixed crash when forge tries to load the mod on a server
- tweaked particle loading and configuration
  - split config into `particles.json` and `config.json`
  - config files are now found at `config/particlerain/`
  - particle loading now uses the resource pack system. resource packs can add new particles or customize existing ones by providing a file at `assets/particlerain/particles.json`
  - particle configs no longer need to contain every value. omitted values will use the default values if no other loaded resource packs specify a value. multiple resource packs can configure the same particle.
- various refactors, including:
  - moved wind calculation to `ParticleRain.getWind(x, y, z)` for easier use by other mods
- removed block sounds (out of scope)
- removed haze effects to create a better default experience for those using shaderpacks or low-end hardware

# v4 beta 5
###### Dec 26, 2025
- Fixed crash using config gui on fabric due to missing accesswidener metadata
- Fixed crash loading on forge due to misconfigured mixinextras dependency

# v4 beta 4
###### Dec 25, 2025
- added 1.21.11 support
- translations:
  - updated simplified chinese translation (ty Sasaki-Akari)
  - added translation keys for enum values
- refactors and code changes:
  - replaced modstitch with split build scripts
  - replaced yacl screens with config screen functionality already present in base game
  - reverted implementation of ParticleGroup/ParticleLimit due to changes in mc 21.9 making it impossible to create multiple groups with the same limit value, leading to confusing config behaviour and potential mod conflicts
- dropped forge support
  - forge is currently crashing in prod on part of the code that hasnt even changed.
  - will bring it back if the issue gets resolved.

# v4 beta 3
###### Oct 21, 2025
- 1.21.9/10 support
- potentially fixed forge load crash?
- fixed shrubs
- fixed wind getting too strong at high altitudes (again)
- tweaked default config values

# v4 beta 2
###### Oct 3, 2025
- fixed crash when loading resource packs with invisible weather textures
- fixed custom tints saving incorrectly and invalidating the config
- fixed resource pack animated splash particles not loading correctly
- fixed ripples not respecting config options
- removed spam log line

# v4 beta 1
###### Sep 30, 2025
- New features:
  - added subtle block hit noises when blocks have rain falling on them
  - added subtle random note sounds to note blocks when rain falls on them
  - re-added streak particles
  - re-added mist particles (formerly ground fog)
- Config:
  - added block spawn types to spawn particles from block faces
  - added surface spawn type
  - added volume sliders for individual weather sounds
  - added dropdowns to list entries
  - disabled some buttons conditionally to make it clearer when values aren't being used
  - re-added ability to manually set spawn height limit instead of only using cloud height
  - re-added missing particle options
- Bugs fixed:
  - fixed particles becoming invisible when resource packs use very translucent textures
  - fixed vanilla water drip/splash particles not using the same tint as rain
  - fixed wind blowing too strongly at high altitudes
  - fixed maximum particle count breaking after closing config screen
  - fixed particles spawning inside of and falling through ceilings made of non-full blocks
  - fixed blended particles (mist) corrupting particle rendering
  - fixed rain sounds appearing above weather height limit
- Mod Compatibility:
  - added workaround for a bug where RNG stops working near valkyrian skies ships with a eureka helm

# v4 alpha 3
###### Jul 24, 2025
This release fixes various issues with alpha 2
- fixed haze/fog effects scaling incorrectly
- fixed config creation not creating new configs when it should
- fixed flickering at the edge of the particle render distance
- fixed culling on forge
- re-added ability to disable fabric registry sync
- re-added particle rotation animation
- tweaked rain collision animation to only scale vertically
- added config button to mod list on neo/forge
- updated russian translation (ty mpustovoi)

# v4 alpha 2
###### Jul 7, 2025
- New command:
  - /particlerain to quickly get to the config screen
- Mod support:
  - support for minecraft 1.20.1, 1.21.1, 1.21.4, 1.21.5, 1.21.6, 1.21.7
  - support for neoforge in addition to fabric
  - support for forge (1.20.1 only)
  - weather effects are less destructively replaced, sort of, allowing for better mod compatibility, in theory, sort of, perhaps.
- Custom particles:
  - customise any particle
  - create new particles
  - whitelist or blacklist biomes and blocks for particle spawning
  - assign a custom tint or use the fog, water, or map color
  - choose which textures are used
  - choose whether the particle is translucent, opaque, or blended
  - choose how the particle rotates
- Effect improvements:
  - fog effect, now called haze, has been made translucent and less dense, and is enabled by default
  - rain is now more realistic, angled relative to your movement, appearing to point towards you when moving at high speeds
  - particles scale down when hitting a block to reduce clipping through surfaces and ceilings
  - particles fade by distance instead of a set animation, looking more consistent when moving around
  - wind now varies by coordinates and shifts over time
- Spawning improvements:
  - particle density scales by speed to be more visually constant while moving quickly
  - particles now only spawn above the player unless moving quickly (eg: falling or flying)
  - cloud height particle spawn limit is fetched automatically
  - splash particles now use the particle render distance

# v4 alpha 1
###### May 14, 2025
- multiloader setup for
  - 1.20.1, 1.21.1, 1.21.4, 1.21.5 fabric & neoforge
  - 1.20.1 forge

# v3.3.6
###### Jul 2, 2025
- minecraft 1.21.6 (ty theendercore)
- update Simplified Chinese translation (ty Sasaki-Akari)

# v3.3.5
###### May 13, 2025
- fix underwater snow
- fix high shrub density
- add polish translation (ty Jaguarundi17)
- disable puddles by default

# v3.3.4
###### Mar 30, 2025
- updated to mc 1.21.5
- improved simplified chinese translations (ty Sasaki-Akari)
- shrub particles now use block texture instead of item texture
- re-added dithered fog for the falling fog effect (at a lower resolution for a slight performance boost)

# v3.3.3
###### Mar 26, 2025
- update simplified chinese (ty Sasaki-Akari)
- add mexican spanish translation (ty TheLegendofSaram)
- fix water rendering with sodium

# v3.3.2
###### Mar 15, 2025
- updated russian translation (ty mpustovoi)
- added missing puddle toggle to the effect toggles config
- fixed particles not appearing with the flashback mod and other cases where particles are cleared
- fixed puddles persisting across worlds

# v3.3.1
###### Mar 15, 2025
- fixed crash on joining world with sodium
- fixed culling issue with subtle effects
- added Seperate render distance for fog particles
- split ground fog spawn height to a minimum and maximum value

# v3.3.0
###### Mar 15, 2025
- added Simplified Chinese translation (ty Sasaki-Akari)
- puddles
- fixed level change not resetting particle count
- fixed shrubs crashing the game when they dont have an item texture, probably
- ground fog is now visible from below

# v3.2.0
###### Feb 19, 2025
- added block tag wiki button to config
- added global weather override option
- fixed floats displaying truncated in config
- updated ru_ru (courtesy of mpustovoi)

# v3.1.0
###### Feb 17, 2025
- Replaced dither fog texture with same texture used for ground fog
- replaced fog render type with one that supports overlapping translucency
- Replaced config. Dust spawn option can now take multiple block tags. requires yet another config library instead of cloth.
- option to disable using heightmap precipitation

# v3.0.8
###### Jan 13, 2025
- Update ru_ru (courtesy of mpustovoi)

# v3.0.7
###### Jan 6, 2025
- Update zh_tw.json courtesy of yichifauzi
- Add more values to debug command
- expand config objs by default to workaround cloth config bug
- Fix streaks not appearing on glass panes

# v3.0.6 (1.20-1.20.1)
###### Jan 2, 2025
- fix dust particles

# v3.0.6 (1.21.2)
###### Dec 24, 2024
- backport provided by Riflusso

# v3.0.6 (1.21.4)
###### Dec 23, 2024
- update to 1.21.4

# v3.0.5
###### Dec 23, 2024
- fix incorrect ripple resolution

# v3.0.5 backport 1.20
###### Dec 23, 2024
- backport v3.0.5 to 1.19.4 / 1.20 / 1.20.1 versions

# v3.0.4
###### Dec 22, 2024
- fix crash with non-latin alphabets

# v3.0.3
###### Dec 22, 2024
- update uk_ua (thanks '9gv')
- fix dust spawn block option not doing anything
- fix ripples being disabled when splashes are disabled
- added ability to disable rain's smoke impact particles on hot blocks
- fix water streaks appearing underwater
- add options to disable specific weather sounds
- fix wind sound not playing in some situations
- prevent particles from spawning above cloud height (& config options)
- add ripple resolution options

# v3.0.2
###### Dec 19, 2024
- Fixed missing textures when using modernfix mod
- Optimised textures
- Changed mod icon

# v3.0.1
###### Dec 18, 2024
- Add missing access widener entry to fabric mod json, fixing crash for some people.

# v3.0.0
###### Dec 18, 2024
- added biome tinting to particles
- added command /particlerain
- added ripple particles
- added streak particles
- added ground fog particles
- added resourcepack support
- added wind strength options
- added size options
- added rain opacity option
- rain is now angled by its velocity
- reduced wind below ground level
- improved splash spawning
- improved fog rendering
- particles fade out when crossing into a biome with a large temperature difference
- dust spawning now uses the sand tag instead of Ids
- dust uses the map color of the block it spawns above
- tumbling shrubs use the texture of the block they spawn above when spawning above a #minecraft:sword_efficient block
- dust spawns on the ground by default, old behaviour can be restored by disabling this in the settings
- fixed particles not spawning when other mods are hogging the particle count
- fixed particles becoming invisible at certain angles
- updated ko_kr (courtesy of good7777865)
- updated ru_ru (courtesy of mpustovoi)
- removed singular particle types

# v2.1.5-backport for MC1.20
###### Sep 25, 2024
- Backport to 1.20 (thanks Kawatt!)
- Better support for modded biomes and seasons
- configurable maximum amount of particles that can be spawned in at once
- Improved fog dithering by scaling fog particles with distance
- options for changing particle size

# v2.1.4
###### Aug 13, 2024
- Korean Translation ko_kr by @good7777865. Thanks!

# v2.1.3
###### Aug 12, 2024
- Ukrainian translation uk_ua by @Tarteroycc. Thanks!

# v2.1.2
###### Jul 10, 2024
- Translations for Traditional Chinese (courtesy of yichifauzi)
- Compatiblity with Serene Seasons
- Config option for whether to spawn shrubs

# v2.1.1
###### Jun 26, 2024
- Fixes Compatibility with ViaFabricPlus
- Fixes a crash upon exiting LAN worlds

# v2.1.0
###### Jun 25, 2024

It is recommended to reset your config via modmenu for this update.
- Updated to Minecraft 1.21.
- Added additional particles with multiple sprites in one texture, allowing for denser effects without as much of a performance drop.
- Added Dead Bush Particle to sandstorms.
- Added experimental fog particle. Off by default.
- Added config option for constant rain.
- Added Russian translations courtesy of mpustovoi.
- Particles now fade in and out.
- Rain now falls at an angle.
- Fixed issue preventing other clients from connecting when hosting a LAN world with the mod.
- Fixed smoke not appearing on hot blocks.

# v2.0.8
###### Oct 26, 2023
- Added compat for Modern Beta's beta desert and most other modded desert biomes (must be warm enough and have an Id containing the word "desert") (theres no generic tag for this like with badlands) (unless I didn't look hard enough)
- Removed rickroll :)

# v2.0.7
###### Jul 8, 2023
- Fixed particles being discolored when spawned with the particle command

# v2.0.6
###### Jun 30, 2023
- fixed transparency issue with complementary reimagined 2.2 readded missing color config options

# v2.0.5
###### Jun 18, 2023
- update to 1.20.1 (also supports 1.19.4) added configurable rotation and spawn velocity to snow particles

# v2.0.4 for mc1.19.4
###### Jun 17, 2023

# v2.0.4 for mc1.19.4
###### Jun 17, 2023
- updated to 1.19.4
- fixed spatial audio by adding new sound effects

# v2.0.2b
###### Jun 16, 2023
- 1.19.3, thanks shockz

# 2.0.1
###### Jun 23, 2022

# v2.0.0
###### Feb 5, 2022

# v1.5.0
###### Sep 10, 2021
- add config options for changing particle colors

# v1.4.1
###### Aug 14, 2021
- Seperated cloth config
- optimized images (thanks RDKRACZ)

# v1.4.0-1.16.5
###### Aug 9, 2021
- fixed dependencies

# v1.4.0-1.17
###### Jul 28, 2021
- fixed rain appearing in the end

# v1.3.1
###### Jun 10, 2021
- Reverted to vanilla rain splashing - restores missing sound effects

# v1.3.0
###### Jun 7, 2021
- Updated to 1.17
- Altered rain splashing. Splashes only appear when a rain drop hits the ground.
- Added config options for density during storms, per particle gravity, per particle visibility, and vanilla weather visibility.

# v1.2.1
###### Apr 8, 2021
- fixed snow appearing where there should be rain
- fixed config crash
- cloth config now needs to be downloaded seperately

# v1.2.0
###### Dec 21, 2020
- added mesa sandstorms
- fixed crash on 1.16.1

# v1.1.1
###### Nov 28, 2020
- Sodium compatibility! (replaced bad code with less-bad code)

# v1.1
###### Nov 27, 2020
- more version compatibility
- rain falls faster

# v1.0-mc1.16.x
###### Nov 23, 2020