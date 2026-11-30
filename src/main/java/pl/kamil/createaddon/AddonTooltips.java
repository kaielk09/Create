package pl.kamil.createaddon;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

/** Adds localized descriptions to Cableways items and block items. */
public final class AddonTooltips {
    private AddonTooltips() {}
    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty()) return;
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!"createaddon".equals(id.getNamespace())) return;
        event.getToolTip().add(Component.translatable("tooltip.createaddon." + id.getPath()));
    }
}
