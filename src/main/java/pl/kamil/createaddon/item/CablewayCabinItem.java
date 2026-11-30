package pl.kamil.createaddon.item;
import net.minecraft.world.item.Item;
/** Portable cabin blueprint item, stack size one. Cabin data component support is pending. */
public final class CablewayCabinItem extends Item {
 public CablewayCabinItem(Properties properties){ super(properties.stacksTo(1)); }
}
