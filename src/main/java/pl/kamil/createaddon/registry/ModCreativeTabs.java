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
        .icon(() -> new ItemStack(ModBlocks.LINE_ANCHOR.get()))
        .displayItems((params, output) -> {
            output.accept(ModBlocks.LINE_ANCHOR.get());
            output.accept(ModBlocks.LINE_TERMINAL.get());
            output.accept(ModItems.LINE_CONNECTOR.get());
            output.accept(ModItems.CABLE_SPOOL.get());
            output.accept(ModBlocks.CABLE.get());
            output.accept(ModBlocks.SUPPORT.get());
            output.accept(ModBlocks.ROLLER.get());
            output.accept(ModBlocks.DRIVE.get());
            output.accept(ModBlocks.STATION_PLATFORM.get());
            output.accept(ModItems.STATION_MARKER.get());
            output.accept(ModBlocks.CONTROL_PANEL.get());
            output.accept(ModBlocks.EMERGENCY_STOP.get());
            output.accept(ModItems.CABIN_BUILDER.get());
            output.accept(ModItems.CABLEWAY_CABIN.get());
            output.accept(ModBlocks.CABIN_LAUNCH_PANEL.get());
            output.accept(ModBlocks.CABIN_MOUNT.get());
            output.accept(ModBlocks.CABIN_FRAME.get());
            output.accept(ModBlocks.CABIN_PANEL.get());
            output.accept(ModBlocks.CABIN_GLASS.get());
            output.accept(ModBlocks.CABIN_LIGHT.get());
            output.accept(ModBlocks.CARGO_MOUNT.get());
            output.accept(ModBlocks.CARGO_CONTAINER.get());
        }).build());
    private ModCreativeTabs() {}
}