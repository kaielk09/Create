package pl.kamil.createaddon.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.Minecraft;
import pl.kamil.createaddon.client.CabinBlueprintScreen;

/** Right-click opens the cabin blueprint editor on the client. */
public final class CablewayBuilderItem extends Item {
    public CablewayBuilderItem(Properties properties) { super(properties.stacksTo(1)); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            Minecraft.getInstance().setScreen(new CabinBlueprintScreen());
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
