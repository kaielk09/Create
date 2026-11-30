package pl.kamil.createaddon.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import pl.kamil.createaddon.CreateAddon;
import pl.kamil.createaddon.item.CablewayCabinItem;
import pl.kamil.createaddon.item.CablewayBuilderItem;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateAddon.MOD_ID);

    // Every registered block receives a proper BlockItem, so it can be obtained and placed.
    public static final DeferredItem<BlockItem> LINE_ANCHOR_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.LINE_ANCHOR);
    public static final DeferredItem<BlockItem> LINE_TERMINAL_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.LINE_TERMINAL);
    public static final DeferredItem<BlockItem> CABLE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABLE);
    public static final DeferredItem<BlockItem> SUPPORT_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.SUPPORT);
    public static final DeferredItem<BlockItem> ROLLER_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.ROLLER);
    public static final DeferredItem<BlockItem> DRIVE_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.DRIVE);
    public static final DeferredItem<BlockItem> CONTROL_PANEL_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CONTROL_PANEL);
    public static final DeferredItem<BlockItem> EMERGENCY_STOP_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.EMERGENCY_STOP);
    public static final DeferredItem<BlockItem> STATION_PLATFORM_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.STATION_PLATFORM);
    public static final DeferredItem<BlockItem> CABIN_LAUNCH_PANEL_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABIN_LAUNCH_PANEL);
    public static final DeferredItem<BlockItem> CABIN_MOUNT_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABIN_MOUNT);
    public static final DeferredItem<BlockItem> CABIN_FRAME_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABIN_FRAME);
    public static final DeferredItem<BlockItem> CABIN_PANEL_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABIN_PANEL);
    public static final DeferredItem<BlockItem> CABIN_GLASS_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABIN_GLASS);
    public static final DeferredItem<BlockItem> CABIN_LIGHT_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CABIN_LIGHT);
    public static final DeferredItem<BlockItem> CARGO_MOUNT_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CARGO_MOUNT);
    public static final DeferredItem<BlockItem> CARGO_CONTAINER_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CARGO_CONTAINER);

    public static final DeferredItem<Item> LINE_CONNECTOR = ITEMS.register("line_connector", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CABLE_SPOOL = ITEMS.register("cable_spool", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CABIN_BUILDER = ITEMS.register("cabin_builder", () -> new CablewayBuilderItem(new Item.Properties()));
    public static final DeferredItem<Item> CABLEWAY_CABIN = ITEMS.register("cableway_cabin", () -> new CablewayCabinItem(new Item.Properties()));
    public static final DeferredItem<Item> STATION_MARKER = ITEMS.register("station_marker", () -> new Item(new Item.Properties().stacksTo(16)));

    private ModItems() {}
}