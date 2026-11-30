package pl.kamil.createaddon.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import pl.kamil.createaddon.CreateAddon;
import pl.kamil.createaddon.blockentity.CablewayDriveBlockEntity;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CreateAddon.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CablewayDriveBlockEntity>> CABLEWAY_DRIVE =
        BLOCK_ENTITIES.register("cableway_drive", () ->
            BlockEntityType.Builder.of(CablewayDriveBlockEntity::new, ModBlocks.DRIVE.get()).build(null));

    private ModBlockEntities() {}
}
