package com.infinityium.registry;

import com.infinityium.Infinityium;
import com.infinityium.block.entity.CosmicForgeBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Infinityium.MOD_ID);
    public static final RegistryObject<BlockEntityType<CosmicForgeBlockEntity>> COSMIC_FORGE = BLOCK_ENTITIES.register("cosmic_forge",
            () -> BlockEntityType.Builder.of(CosmicForgeBlockEntity::new, ModBlocks.COSMIC_FORGE.get()).build(null));
    private ModBlockEntities() {}
}
