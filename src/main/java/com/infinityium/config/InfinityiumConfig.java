package com.infinityium.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class InfinityiumConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec.BooleanValue FULL_SET_BONUS = BUILDER
            .comment("Enable the set bonus while all four Infinityium armor pieces are worn.")
            .define("fullSetBonus", true);
    public static final ForgeConfigSpec.BooleanValue FLIGHT_ENABLED = BUILDER
            .comment("Allow Infinityium boots and the full set to grant survival flight.")
            .define("flightEnabled", true);
    public static final ForgeConfigSpec.BooleanValue OPTIONAL_INTEGRATIONS = BUILDER
            .comment("Enable recipes requiring optional mod items.")
            .define("optionalIntegrations", true);
    public static final ForgeConfigSpec.DoubleValue CHEST_DAMAGE_MULTIPLIER = BUILDER
            .comment("Damage remaining after chestplate protection (0.0 to 1.0).")
            .defineInRange("chestDamageMultiplier", 0.1, 0.0, 1.0);
    public static final ForgeConfigSpec.DoubleValue FULL_SET_DAMAGE_MULTIPLIER = BUILDER
            .comment("Damage remaining while the full set bonus is active (0.0 to 1.0).")
            .defineInRange("fullSetDamageMultiplier", 0.02, 0.0, 1.0);
    public static final ForgeConfigSpec.BooleanValue COSMIC_PARTICLES = BUILDER
            .comment("Enable the cosmetic full-set particle aura.")
            .define("cosmicParticles", true);
    public static final ForgeConfigSpec.DoubleValue MOVEMENT_BONUS = BUILDER
            .comment("Additional movement multiplier from the leggings (0.0 to 4.0).")
            .defineInRange("movementBonus", 0.45, 0.0, 4.0);
    public static final ForgeConfigSpec.IntValue PARTICLE_INTERVAL = BUILDER
            .comment("Ticks between client-side cosmic aura particles.")
            .defineInRange("particleInterval", 8, 1, 200);
    public static final ForgeConfigSpec SPEC = BUILDER.build();
    private InfinityiumConfig() {}
}
