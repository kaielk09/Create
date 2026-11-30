# Cabin Builder — virtual cabin construction redesign

Target: Minecraft 1.21.1 · NeoForge 21.1.266 · Create 6.0.10-280 · Java 21

## Core change
Cabins are no longer built by placing cabin blocks directly in the world. Players build a cabin in a full-screen virtual editor, using only blocks/items that are currently in their inventory. The editor creates a cabin item; that item is then inserted into a dedicated cableway control/launch panel and launched onto a cable route.

## Item names and IDs
- Builder tool: **Cableway Builder** (registry ID: `cableway_builder`; replace the old Cabin Builder concept).
- Created result: **Cableway Cabin** (one cabin per successful build; stack size 1).
- Launch/control block: **Cabin Launch Panel** (new dedicated block).

## Builder GUI
- Opens with right-click of Cableway Builder.
- Nearly full-screen interface, styled like a Minecraft map/engineering blueprint: charcoal/slate panel, restrained copper/brass details, high-contrast buttons, clear grid and readable labels.
- Center/left: cabin blueprint voxel grid and preview; click a cell to place the selected inventory block, click an occupied cell to remove/replace it. Rotation/view controls should be provided where feasible.
- Right: inventory palette containing only blocks/items the player currently has available. Selecting a palette entry makes it the active material for placing cells. No creative/free materials.
- Left edge: **CREATE CABIN** button and clear/cancel controls. Display an honest materials summary and any missing/invalid build conditions.
- Require at least one valid cabin cell. Validate material counts before crafting. On success, consume exactly the used item counts and grant one `cableway_cabin` item; never consume items on failure. If the inventory is full, safely drop the result at the player's location rather than deleting it.
- Cabin data must be saved inside the result item's data/components, including the placed block palette and cell positions, so it remains portable and can be placed into a launch panel.

## Cabin Launch Panel
- New block: **Cabin Launch Panel**. Right-click opens the same blueprint-style large GUI, but with a cabin slot, status/route information, and controls: **START**, **STOP**, **REMOVE CABIN**.
- The panel accepts exactly one `Cableway Cabin` item. When inserted, remove the cabin from the player's inventory and place its item/data in the panel's persistent single slot. The player can retrieve it while it is not running.
- START requires a cabin loaded and a valid connected cableway route. On success, spawn/assemble the saved cabin representation on that route and begin route movement. STOP pauses/stops it safely. REMOVE CABIN is available only when stopped and returns the original cabin item/data to the player.
- Keep the panel's inventory, state, and cabin data persistent through save/reload; synchronize GUI state with server-authoritative validation. Prevent duplication through atomic inventory transfers and server-only state changes.

## Route behavior
- A launched cabin must be attached to a valid cable route, travel along the connected route, and loop/return according to route configuration. Route movement must be server-authoritative and synchronized to clients.
- If route linking, cable geometry, or movement systems are not yet implemented, the GUI may show disabled controls and a clear reason. Do not fake a working start or claim this is complete.

## Implementation stages
1. Rename/replace builder item registration and localization while keeping migration/compatibility decisions documented.
2. Implement cabin blueprint data model, inventory/material validation, and result item serialization.
3. Build the client GUI (full-screen grid, inventory palette, preview, create button).
4. Register the Cabin Launch Panel block and persistent one-item cabin slot.
5. Implement START/STOP/REMOVE controls and route validation.
6. Connect the cabin assembly and saved blueprint to route movement; test in single-player and multiplayer.
7. Polish GUI textures/icons, sound cues, tooltips, and Ponder tutorial.

## Status
This is the agreed mechanic/design specification. It is not marked implemented until code is written, the mod compiles, and it has been tested in-game.


## Implementation update (prototype)
- Added `CabinBlueprintScreen`: fullscreen grid and clickable material palette prototype. It currently uses a sample palette and client-only grid; CREATE CABIN deliberately reports that crafting is not server-connected, so it does not mint or consume items.
- Added `CablewayBuilderItem` and `CablewayCabinItem` classes and registered Cableway Cabin as a stack-size-one item.
- Added and registered `CabinLaunchPanelBlock` as a basic block, plus its blockstate/model and dedicated PNG textures.
- Added dedicated item texture for Cableway Cabin.
- Not implemented yet: opening the screen from right-click (client event wiring), true inventory palette, saved blueprint data, server-side material consumption, block-entity slot/UI for the panel, START/STOP behavior, route graph and movement/looping.
- This is partial code work and not yet compile/game-tested. The editor class is not yet hooked to the builder item.
