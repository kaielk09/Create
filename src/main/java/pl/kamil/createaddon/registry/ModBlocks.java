package pl.kamil.createaddon.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import pl.kamil.createaddon.CreateAddon;
import pl.kamil.createaddon.block.CabinLaunchPanelBlock;
import pl.kamil.createaddon.block.CablewayDriveBlock;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CreateAddon.MOD_ID);

    private static BlockBehaviour.Properties metal() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0f, 6.0f).sound(SoundType.METAL);
    }
    private static BlockBehaviour.Properties sturdy() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.5f, 5.0f).sound(SoundType.STONE);
    }

    public static final DeferredBlock<Block> LINE_ANCHOR = BLOCKS.register("line_anchor", () -> new Block(metal()));
    public static final DeferredBlock<Block> LINE_TERMINAL = BLOCKS.register("line_terminal", () -> new Block(metal()));
    public static final DeferredBlock<Block> CABLE = BLOCKS.register("cable", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(0.5f).sound(SoundType.METAL).noOcclusion()));
    public static final DeferredBlock<Block> SUPPORT = BLOCKS.register("support", () -> new Block(metal()));
    public static final DeferredBlock<Block> ROLLER = BLOCKS.register("roller", () -> new Block(metal()));
    public static final DeferredBlock<CablewayDriveBlock> DRIVE = BLOCKS.register("drive", CablewayDriveBlock::new);
    public static final DeferredBlock<Block> CONTROL_PANEL = BLOCKS.register("control_panel", () -> new Block(metal()));
    public static final DeferredBlock<Block> EMERGENCY_STOP = BLOCKS.register("emergency_stop", () -> new Block(metal()));
    public static final DeferredBlock<Block> STATION_PLATFORM = BLOCKS.register("station_platform", () -> new Block(sturdy()));
    public static final DeferredBlock<Block> CABIN_MOUNT = BLOCKS.register("cabin_mount", () -> new Block(metal()));
    public static final DeferredBlock<Block> CABIN_FRAME = BLOCKS.register("cabin_frame", () -> new Block(sturdy()));
    public static final DeferredBlock<Block> CABIN_PANEL = BLOCKS.register("cabin_panel", () -> new Block(sturdy()));
    public static final DeferredBlock<Block> CABIN_GLASS = BLOCKS.register("cabin_glass", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final DeferredBlock<Block> CABIN_LIGHT = BLOCKS.register("cabin_light", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.3f).sound(SoundType.GLASS).lightLevel(state -> 15)));
    public static final DeferredBlock<Block> CARGO_MOUNT = BLOCKS.register("cargo_mount", () -> new Block(metal()));
    public static final DeferredBlock<Block> CARGO_CONTAINER = BLOCKS.register("cargo_container", () -> new Block(sturdy()));
    public static final DeferredBlock<Block> CABIN_LAUNCH_PANEL = BLOCKS.register("cabin_launch_panel", CabinLaunchPanelBlock::new);

    private ModBlocks() {}
}