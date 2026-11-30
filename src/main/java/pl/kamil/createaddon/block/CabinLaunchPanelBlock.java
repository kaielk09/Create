package pl.kamil.createaddon.block;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.SoundType;
/** Placeholder block for the future cabin storage/start/stop control panel. */
public final class CabinLaunchPanelBlock extends Block {
 public CabinLaunchPanelBlock(){ super(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3.0f,6.0f).sound(SoundType.METAL)); }
}
