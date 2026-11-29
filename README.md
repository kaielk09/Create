# Create Addon — Cableways

Addon for Minecraft **1.21.1**, **NeoForge 21.1.266**, **Create 6.0.10-280**, Java 21.

## Concept
Build cableway routes in the world: place two endpoint anchors, use a connector tool to select both, and connect them with two main cables. A route is intended to support up to 900 blocks. Players construct their own cabins and attach them to a cableway carriage system.

Planned systems include Create rotation-powered drive (RPM affects speed), direction and stop controls, emergency stop, stations, support structures, cabin attachment, optional multi-cabin routing and cargo transport.

## Build
Install JDK 21 and Gradle, then run:
```sh
gradle build
```
The resulting mod JAR is placed in `build/libs`.

## Development status
This repository currently contains a basic NeoForge mod scaffold, registry entries and initial block/item assets. The route-linking tool, cable rendering/geometry, moving cabin transport, station logic, and real Create kinetic integration are **not implemented or verified yet**. Items/blocks with those names are scaffolding until functionality is added.

## Dependency versions
- Minecraft 1.21.1
- NeoForge 21.1.266
- Create 6.0.10-280
- Java 21
