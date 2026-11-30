# Create Cableways — Expanded feature design

Target: Minecraft 1.21.1 · NeoForge 21.1.266 · Create 6.0.10-280 · Java 21

This document tracks the intended full feature set. Items listed as planned are not implemented until a build and in-game test confirms them.

## Core transport mechanics
1. Route anchors with two-point linking and route data.
2. Cable visualization with sag/straight modes and adjustable span.
3. Cabin attachment trolley with smooth travel along a route.
4. Powered drive with Create rotational input and RPM-to-speed scaling.
5. Direction selector and reversing.
6. Start/stop station controls.
7. Emergency stop that halts a route and its vehicles.
8. Speed presets and configurable maximum speed.
9. Intermediate stations / waypoint stops.
10. Multiple cabins with configurable spacing.
11. Boarding and unloading zones.
12. Cargo-only carrier mode.
13. Passenger cabin builder using frame, panels, glass and lights.
14. Cabin door / boarding gate states.
15. Station call button and queue indicator.
16. Route status indicator (idle, running, stopped, fault).
17. Overload/overspeed safeguards.
18. Maintenance mode and wear indicator (optional, configurable).
19. Route naming and station labels.
20. Route selection panel for multi-line stations.
21. Redstone control inputs/outputs.
22. Wireless station signal concept (configurable range; optional).
23. Support tower presets and height adjustment.
24. Cable tensioner and tension status.
25. Weather-themed cosmetic options (snow, mountain, city, forest).
26. Cabin color/trim variants.
27. Freight containers and cargo hooks.
28. Ticket/check-in decoration and station signage.
29. Route statistics (distance, speed, cabins, state).
30. Create-compatible recipes, progression, and Ponder tutorials.

## Planned block additions (20+)
- Route junction
- Mid-line station
- Boarding gate
- Cabin door
- Cabin seat
- Cabin floor
- Cabin roof
- Cabin corner trim
- Cabin window frame
- Cabin color panel
- Cabin interior lamp
- Route display board
- Station call button
- Route selector
- Speed selector
- Direction selector
- Status indicator
- Cable tensioner
- Tower head
- Tower ladder
- Freight hook
- Freight platform
- Freight crate
- Maintenance hatch
- Weather shield
- Ticket booth
- Station sign
- Platform edge
- Queue barrier
- Service platform
- Inspection tool

## Implementation order
- Phase 1: registry, localization, block/item assets, creative tab, recipes and build validation.
- Phase 2: route-link tool and persistent route data.
- Phase 3: cable renderer and route geometry.
- Phase 4: drive integration, cabin movement, stations and stops.
- Phase 5: passenger/cargo systems, controls, redstone, GUI and safeguards.
- Phase 6: polish, textures, models, Ponder and multiplayer testing.

## Quality gates
- Do not mark a feature complete until it compiles and has an in-game test.
- Never ship a feature with missing textures or model JSON.
- Preserve registry IDs already used by existing worlds.
- Keep configurable options and document known limitations.


## Cabin construction redesign (new requirement)
Cabins are to be created only through the virtual **Cableway Builder** blueprint GUI, not by manually placing cabin blocks. The editor uses inventory materials, a grid blueprint, a right-side inventory palette, and a **CREATE CABIN** action that consumes the exact materials and produces one **Cableway Cabin** item (stack size 1). That cabin is inserted into a new **Cabin Launch Panel** block. Its GUI has a cabin slot, **START**, **STOP**, and **REMOVE CABIN**; START requires a valid cable route, launches the cabin onto it, and it loops along the route. STOP halts safely; REMOVE returns the cabin item when stopped. Persistent data and server-side validation are mandatory. Details: see `CABIN_BUILDER_SPEC.md`. This is a design requirement, not yet implemented or tested.
