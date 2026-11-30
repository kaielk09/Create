# Create Cableways

Addon for Minecraft **1.21.1**, **NeoForge 21.1.266**, **Create 6.0.10-280**, Java 21.

## Visual update
This update adds original 32x32 pixel textures for steel, brushed copper, cable strands, high-visibility warning yellow, station materials, blue cabin panels/windows, bronze rollers, cargo-red panels, and light-panel trim. Block models are changed from full-cube placeholders to several custom shapes (anchor, tower/support, cable, drive, operator panel, emergency button, cabin frame, cargo mount, platform). Block item models now point to their corresponding block models; hand-held tools have separate generated icons using the new texture set.

## Current functionality status (honest)
**Implemented in code:** custom generated block/item textures, model geometry, block/item model links, Polish/English names and descriptions, cabin light emission, creative tab registration, the Cableway Builder preview screen, a Create `KineticBlock` drive that reads real shaft RPM, and a server-tick simulation core for route geometry, cable sag, speed conversion, acceleration/braking, cabin progress, direction, and emergency-stop state. JUnit tests cover the pure simulation core.

**Still not connected to the transport gameplay:** the drive block now connects to vertical Create shafts and converts actual RPM into a smoothed cable speed, but that speed is not yet fed into a saved route or cabin entities. Route-anchor linking, world cable rendering, spawned/rideable cabin entities, inventory-backed cabin crafting, launch-panel storage/GUI, working operator controls, station boarding, cargo inventories, and persistent route saving are not implemented. The GUI is a client-side blueprint preview only. Treat the connector, control panel, emergency stop, and launch panel as decorative/prototype components until their world interactions are wired and tested in-game.

## Build
Install JDK 21 and run `gradle build`. The mod JAR is in `build/libs`.

## Versions
- Minecraft 1.21.1
- NeoForge 21.1.266
- Create 6.0.10-280
- Java 21


## Cabin Builder redesign
The cabin workflow is being redesigned around a virtual inventory-based blueprint editor and a dedicated Cabin Launch Panel. Requirements and implementation stages are documented in `CABIN_BUILDER_SPEC.md`; these mechanics are not yet implemented/tested.


## Simulation core and automated checks

The pure Java simulation package lives in `pl.kamil.createaddon.cableway`:
- `CablewayRouteGeometry`: validated multi-point paths, arc-length sampling, tangents, and configurable sag.
- `CablewaySpeedController`: RPM conversion, speed limits, acceleration, braking, and emergency-stop state.
- `CablewayLineController`: server-tick cabin progress, direction, terminal stops, and immutable snapshots.\n- `CablewayDriveBlockEntity`: reads the actual RPM from a Create kinetic network and exposes smoothed blocks-per-second / per-tick travel values.

Run the resource generator and audit before building:

```bash
python tools/generate_textures.py
python tools/check_assets.py
gradle test
gradle build
```

The automated tests validate the simulation classes. They do not replace a NeoForge client/server test in Minecraft.
