package pl.kamil.createaddon;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import pl.kamil.createaddon.registry.ModBlocks;
import pl.kamil.createaddon.registry.ModBlockEntities;
import pl.kamil.createaddon.registry.ModCreativeTabs;
import pl.kamil.createaddon.registry.ModItems;

@Mod(CreateAddon.MOD_ID)
public final class CreateAddon {
    public static final String MOD_ID = "createaddon";

    public CreateAddon(IEventBus modEventBus) {
        if (!ModList.get().isLoaded("create")) {
            throw new IllegalStateException("Create must be installed for Create Addon.");
        }
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        NeoForge.EVENT_BUS.register(AddonTooltips.class);
    }
}
