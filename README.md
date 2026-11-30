# Create Cableways

Addon for Minecraft **1.21.1**, **NeoForge 21.1.266**, **Create 6.0.10-280**, Java 21.

## Visual update
This update adds original 16x16 pixel textures for steel, brushed copper, cable strands, high-visibility warning yellow, station materials, blue cabin panels/windows, bronze rollers, cargo-red panels, and light-panel trim. Block models are changed from full-cube placeholders to several custom shapes (anchor, tower/support, cable, drive, operator panel, emergency button, cabin frame, cargo mount, platform). Block item models now point to their corresponding block models; hand-held tools have separate generated icons using the new texture set.

## Current functionality status (honest)
**Implemented in this update:** custom texture PNGs, model geometry, matching block/item model links, Polish/English names and descriptions, existing cabin light emissive setting (block emits light), and creative tab registration.

**Not implemented yet:** route-anchor linking with connector, actual cable generation and two parallel lines, cabin physics/movement, Create rotation/RPM/SU integration, functional operator controls and emergency stop, station stops, cabin spacing, cargo transport, and cabin auto-assembly. These blocks are build/decorative pieces only until those mechanics are implemented. Avoid treating the control panel or connector as working features yet.

## Build
Install JDK 21 and run `gradle build`. The mod JAR is in `build/libs`.

## Versions
- Minecraft 1.21.1
- NeoForge 21.1.266
- Create 6.0.10-280
- Java 21


## Cabin Builder redesign
The cabin workflow is being redesigned around a virtual inventory-based blueprint editor and a dedicated Cabin Launch Panel. Requirements and implementation stages are documented in `CABIN_BUILDER_SPEC.md`; these mechanics are not yet implemented/tested.
