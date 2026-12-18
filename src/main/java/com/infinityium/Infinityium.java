package com.infinityium;

import com.infinityium.registry.ModBlocks;
import com.infinityium.registry.ModItems;
import com.infinityium.registry.ModMenus;
import com.infinityium.registry.ModParticles;
import com.infinityium.registry.ModBlockEntities;
import com.infinityium.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Infinityium.MOD_ID)
public class Infinityium {
    public static final String MOD_ID = "infinityium";

    public Infinityium() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModItems.TABS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        ModBlockEntities.BLOCK_ENTITIES.register(bus);
        ModMenus.MENUS.register(bus);
        ModParticles.PARTICLES.register(bus);
        net.minecraftforge.fml.ModLoadingContext.get().registerConfig(net.minecraftforge.fml.config.ModConfig.Type.COMMON,
                com.infinityium.config.InfinityiumConfig.SPEC);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(com.infinityium.event.ArmorEvents.class);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(com.infinityium.command.InfinityiumCommands.class);
    }
}
