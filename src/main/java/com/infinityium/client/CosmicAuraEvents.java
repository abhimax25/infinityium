package com.infinityium.client;

import com.infinityium.Infinityium;
import com.infinityium.config.InfinityiumConfig;
import com.infinityium.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Infinityium.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class CosmicAuraEvents {
    @SubscribeEvent
    public static void playerTick(TickEvent.PlayerTickEvent event) {
        if (!InfinityiumConfig.COSMIC_PARTICLES.get() || event.phase != TickEvent.Phase.END
                || event.player.tickCount % InfinityiumConfig.PARTICLE_INTERVAL.get() != 0) return;
        var player = event.player;
        boolean any = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(ModItems.HELMET.get())
                || player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).is(ModItems.CHESTPLATE.get())
                || player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).is(ModItems.LEGGINGS.get())
                || player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOOTS.get());
        if (!any) return;
        double x = player.getX() + (player.getRandom().nextDouble() - 0.5) * 0.8;
        double y = player.getY() + player.getRandom().nextDouble() * 1.7;
        double z = player.getZ() + (player.getRandom().nextDouble() - 0.5) * 0.8;
        player.level().addParticle(com.infinityium.registry.ModParticles.COSMIC_SPARK.get(), x, y, z, 0, 0.015, 0);
        boolean full = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(ModItems.HELMET.get())
                && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).is(ModItems.CHESTPLATE.get())
                && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).is(ModItems.LEGGINGS.get())
                && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOOTS.get());
        if (full && player.tickCount % 24 == 0)
            player.level().addParticle(ParticleTypes.WAX_ON, x, y, z, 0.4, 0.25, 0.05);
    }
    private CosmicAuraEvents() {}
}
