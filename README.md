# Create Addon

Java addon for **Minecraft 1.21.1**, **NeoForge 21.1.266**, and **Create 6.0.10**.

## Dependencies
- Java 21
- Minecraft 1.21.1
- NeoForge 21.1.266
- Create 6.0.10 (required)

Create's Maven API dependency, Ponder, Flywheel API/runtime, and Registrate are configured in `build.gradle`.

## Build
With Gradle installed and JDK 21:
```sh
gradle build
```

The jar is produced in `build/libs`.

## Status
Initial API/dependency wiring is in place. Next step is a real custom kinetic block/entity using Create's rotation and stress network.
