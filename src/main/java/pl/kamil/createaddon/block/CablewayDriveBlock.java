package pl.kamil.createaddon.block;

import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.SoundType;
import pl.kamil.createaddon.blockentity.CablewayDriveBlockEntity;
import pl.kamil.createaddon.registry.ModBlockEntities;

/** Create kinetic input block. A vertical shaft drives the cableway controller. */
public final class CablewayDriveBlock extends KineticBlock implements IBE<CablewayDriveBlockEntity> {
    public CablewayDriveBlock() {
        super(Properties.of().mapColor(MapColor.METAL).strength(3.0f, 6.0f).sound(SoundType.METAL));
    }

    @Override
    public Class<CablewayDriveBlockEntity> getBlockEntityClass() {
        return CablewayDriveBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends CablewayDriveBlockEntity> getBlockEntityType() {
        return ModBlockEntities.CABLEWAY_DRIVE.get();
    }

    @Override
    public Axis getRotationAxis(BlockState state) {
        return Axis.Y;
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == Axis.Y;
    }
}
