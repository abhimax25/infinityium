package com.infinityium.registry;

import com.infinityium.Infinityium;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Infinityium.MOD_ID);
    public static final RegistryObject<SimpleParticleType> COSMIC_SPARK = PARTICLES.register("cosmic_spark", () -> new SimpleParticleType(false));
    private ModParticles() {}
}
