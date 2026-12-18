package com.infinityium.event;

import com.infinityium.Infinityium;
import com.infinityium.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Infinityium.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class TooltipEvents {
    @SubscribeEvent
    public static void tooltip(ItemTooltipEvent event) {
        var item = event.getItemStack().getItem();
        if (item == ModItems.CORE_INGOT.get()) line(event, "tooltip.infinityium.core_ingot");
        else if (item == ModItems.ETERNAL_INGOT.get()) line(event, "tooltip.infinityium.eternal_ingot");
        else if (item == ModItems.CELESTIAL_INGOT.get()) line(event, "tooltip.infinityium.celestial_ingot");
        else if (item == ModItems.ASTRAL_INGOT.get()) line(event, "tooltip.infinityium.astral_ingot");
        else if (item == ModItems.INFINITYIUM_INGOT.get()) line(event, "tooltip.infinityium.infinityium_ingot");
        else if (item == ModItems.COSMIC_KEYSTONE.get()) line(event, "tooltip.infinityium.cosmic_keystone");
        else if (item == ModItems.VOID_ESSENCE.get()) line(event, "tooltip.infinityium.void_essence");
        else if (item == ModItems.ETERNAL_ALLOY.get()) line(event, "tooltip.infinityium.eternal_alloy");
        else if (item == ModItems.DIVINE_CORE.get()) line(event, "tooltip.infinityium.divine_core");
        else if (item == ModItems.INFINITY_SHARD.get()) line(event, "tooltip.infinityium.infinity_shard");
        else if (item == ModItems.HELMET.get()) line(event, "tooltip.infinityium.helmet");
        else if (item == ModItems.CHESTPLATE.get()) line(event, "tooltip.infinityium.chestplate");
        else if (item == ModItems.LEGGINGS.get()) line(event, "tooltip.infinityium.leggings");
        else if (item == ModItems.BOOTS.get()) line(event, "tooltip.infinityium.boots");
    }
    private static void line(ItemTooltipEvent event, String key) {
        event.getToolTip().add(Component.translatable(key));
    }
    private TooltipEvents() {}
}
