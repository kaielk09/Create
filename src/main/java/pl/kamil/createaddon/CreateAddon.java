package pl.kamil.createaddon;

import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;

/** Addon entry point. Create is a required mod dependency. */
@Mod(CreateAddon.MOD_ID)
public final class CreateAddon {
    public static final String MOD_ID = "createaddon";

    public CreateAddon() {
        if (!ModList.get().isLoaded("create")) {
            throw new IllegalStateException("Create must be installed for Create Addon.");
        }
    }
}
