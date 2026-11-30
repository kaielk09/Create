package pl.kamil.createaddon.blockentity;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import pl.kamil.createaddon.cableway.CablewaySpeedController;
import pl.kamil.createaddon.registry.ModBlockEntities;

/**
 * Receives real Create kinetic RPM and converts it into a smoothed cable speed.
 * The route/cabin world integration can consume getCableTravelPerTick().
 */
public final class CablewayDriveBlockEntity extends KineticBlockEntity {
    private static final double BLOCKS_PER_ROTATION = 1.0;
    private static final double MAX_CABLE_SPEED = 2.5;
    private static final double ACCELERATION = 1.5;

    private final CablewaySpeedController cableSpeed =
        new CablewaySpeedController(BLOCKS_PER_ROTATION, MAX_CABLE_SPEED, ACCELERATION);

    public CablewayDriveBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void tick() {
        super.tick();
        if (level == null || level.isClientSide) {
            return;
        }

        // KineticBlockEntity#getSpeed() returns the actual Create shaft RPM,
        // including zero when the network is stopped or overstressed.
        cableSpeed.setInputRpm(getSpeed());
        cableSpeed.tick();
    }

    /** Current cable travel speed in blocks per second. */
    public double getCableSpeed() {
        return cableSpeed.currentSpeed();
    }

    /** Distance to advance a cabin during one 20 TPS server tick. */
    public double getCableTravelPerTick() {
        return cableSpeed.currentSpeed() / 20.0;
    }
}
