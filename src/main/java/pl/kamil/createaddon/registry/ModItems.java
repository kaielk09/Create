package pl.kamil.createaddon.registry;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import pl.kamil.createaddon.CreateAddon;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateAddon.MOD_ID);
    public static final DeferredItem<Item> LINE_CONNECTOR = ITEMS.register("line_connector", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CABLE_SPOOL = ITEMS.register("cable_spool", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CABIN_BUILDER = ITEMS.register("cabin_builder", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> STATION_MARKER = ITEMS.register("station_marker", () -> new Item(new Item.Properties().stacksTo(16)));
    private ModItems() {}
}