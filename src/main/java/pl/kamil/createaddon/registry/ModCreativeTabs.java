package pl.kamil.createaddon.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import pl.kamil.createaddon.CreateAddon;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CreateAddon.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CABLEWAY_TAB = TABS.register("cableways", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.createaddon.cableways"))
        .icon(() -> new ItemStack(ModItems.LINE_ANCHOR_ITEM.get()))
        .displayItems((params, output) -> {
            // Use registered BlockItems, never raw Blocks. A block without a
            // registered BlockItem resolves to Items.AIR and creates an empty stack.
            output.accept(new ItemStack(ModItems.LINE_ANCHOR_ITEM.get()));
            output.accept(new ItemStack(ModItems.LINE_TERMINAL_ITEM.get()));
            output.accept(new ItemStack(ModItems.LINE_CONNECTOR.get()));
            output.accept(new ItemStack(ModItems.CABLE_SPOOL.get()));
            output.accept(new ItemStack(ModItems.CABLE_ITEM.get()));
            output.accept(new ItemStack(ModItems.SUPPORT_ITEM.get()));
            output.accept(new ItemStack(ModItems.ROLLER_ITEM.get()));
            output.accept(new ItemStack(ModItems.DRIVE_ITEM.get()));
            output.accept(new ItemStack(ModItems.STATION_PLATFORM_ITEM.get()));
            output.accept(new ItemStack(ModItems.STATION_MARKER.get()));
            output.accept(new ItemStack(ModItems.CONTROL_PANEL_ITEM.get()));
            output.accept(new ItemStack(ModItems.EMERGENCY_STOP_ITEM.get()));
            output.accept(new ItemStack(ModItems.CABIN_BUILDER.get()));
            output.accept(new ItemStack(ModItems.CABLEWAY_CABIN.get()));
            output.accept(new ItemStack(ModItems.CABIN_LAUNCH_PANEL_ITEM.get()));
            output.accept(new ItemStack(ModItems.CABIN_MOUNT_ITEM.get()));
            output.accept(new ItemStack(ModItems.CABIN_FRAME_ITEM.get()));
            output.accept(new ItemStack(ModItems.CABIN_PANEL_ITEM.get()));
            output.accept(new ItemStack(ModItems.CABIN_GLASS_ITEM.get()));
            output.accept(new ItemStack(ModItems.CABIN_LIGHT_ITEM.get()));
            output.accept(new ItemStack(ModItems.CARGO_MOUNT_ITEM.get()));
            output.accept(new ItemStack(ModItems.CARGO_CONTAINER_ITEM.get()));
        }).build());

    private ModCreativeTabs() {}
}
