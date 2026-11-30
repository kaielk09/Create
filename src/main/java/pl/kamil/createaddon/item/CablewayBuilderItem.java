package pl.kamil.createaddon.item;

import net.minecraft.world.item.Item;

/** Cableway Builder item; GUI launch hook will be wired after client event setup. */
public final class CablewayBuilderItem extends Item {
    public CablewayBuilderItem(Properties properties) { super(properties.stacksTo(1)); }
}
