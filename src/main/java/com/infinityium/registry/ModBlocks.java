package com.infinityium.registry;

import com.infinityium.Infinityium;
import com.infinityium.block.CosmicForgeBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Infinityium.MOD_ID);
    public static final RegistryObject<Block> COSMIC_FORGE = BLOCKS.register("cosmic_forge",
            () -> new CosmicForgeBlock(BlockBehaviour.Properties.of().strength(50.0F, 1200.0F).sound(SoundType.NETHERITE_BLOCK).lightLevel(state -> 9)));
    private ModBlocks() {}
}
