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
            output.accept(new ItemStack(ModBlocks.LINE_ANCHOR.get(), 1));
            output.accept(new ItemStack(ModBlocks.LINE_TERMINAL.get(), 1));
            output.accept(new ItemStack(ModItems.LINE_CONNECTOR.get(), 1));
            output.accept(new ItemStack(ModItems.CABLE_SPOOL.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABLE.get(), 1));
            output.accept(new ItemStack(ModBlocks.SUPPORT.get(), 1));
            output.accept(new ItemStack(ModBlocks.ROLLER.get(), 1));
            output.accept(new ItemStack(ModBlocks.DRIVE.get(), 1));
            output.accept(new ItemStack(ModBlocks.STATION_PLATFORM.get(), 1));
            output.accept(new ItemStack(ModItems.STATION_MARKER.get(), 1));
            output.accept(new ItemStack(ModBlocks.CONTROL_PANEL.get(), 1));
            output.accept(new ItemStack(ModBlocks.EMERGENCY_STOP.get(), 1));
            output.accept(new ItemStack(ModItems.CABIN_BUILDER.get(), 1));
            output.accept(new ItemStack(ModItems.CABLEWAY_CABIN.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABIN_LAUNCH_PANEL.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABIN_MOUNT.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABIN_FRAME.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABIN_PANEL.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABIN_GLASS.get(), 1));
            output.accept(new ItemStack(ModBlocks.CABIN_LIGHT.get(), 1));
            output.accept(new ItemStack(ModBlocks.CARGO_MOUNT.get(), 1));
            output.accept(new ItemStack(ModBlocks.CARGO_CONTAINER.get(), 1));
        }).build());
    private ModCreativeTabs() {}
}