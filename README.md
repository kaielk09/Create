# Create Cableways

Addon for Minecraft **1.21.1**, **NeoForge 21.1.266**, **Create 6.0.10-280**, Java 21.

## Concept
Build cableway routes in-world with two endpoint anchors, link them with a connector, and run player-built cabins on two parallel cables. Route target length is up to 900 blocks. Planned Create rotation input (RPM/SU) controls cabin movement, with direction, speed, stop, and emergency-stop controls. Stations, intermediate stops, supports, multiple cabins, and freight are planned.

## Item descriptions
All registered blocks and items receive localized tooltips in English and Polish in this update.

## Current development status
This is still an early scaffold. Tooltips/translations are included; cableway endpoint linking, cable rendering/geometry, cabin transport, station logic, cabin assembly, and Create kinetic integration are **not implemented or verified** yet. Items with those names are visual/concept blocks until mechanics are added.

## Build
Install JDK 21, then run `gradle build`. The resulting mod JAR is placed in `build/libs`.

## Dependencies
- Minecraft 1.21.1
- NeoForge 21.1.266
- Create 6.0.10-280
- Java 21
