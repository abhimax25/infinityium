package com.infinityium.event;

import com.infinityium.registry.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class ArmorEvents {
    private static final String FLIGHT_GRANTED = "infinityium_flight_granted";
    private static final java.util.UUID ATTACK_DAMAGE = java.util.UUID.nameUUIDFromBytes("infinityium:set_attack_damage".getBytes(java.nio.charset.StandardCharsets.UTF_8));
    private static final java.util.UUID ATTACK_SPEED = java.util.UUID.nameUUIDFromBytes("infinityium:set_attack_speed".getBytes(java.nio.charset.StandardCharsets.UTF_8));
    private static final java.util.UUID MOVEMENT = java.util.UUID.nameUUIDFromBytes("infinityium:set_movement".getBytes(java.nio.charset.StandardCharsets.UTF_8));

    @SubscribeEvent
    public static void playerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (event.phase != TickEvent.Phase.END || player.level().isClientSide) return;
        for (net.minecraft.world.item.ItemStack stack : player.getInventory().armor) {
            if (stack.is(ModItems.HELMET.get()) || stack.is(ModItems.CHESTPLATE.get()) || stack.is(ModItems.LEGGINGS.get()) || stack.is(ModItems.BOOTS.get())) stack.setDamageValue(0);
        }
        boolean helmet = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(ModItems.HELMET.get());
        boolean chest = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).is(ModItems.CHESTPLATE.get());
        boolean legs = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).is(ModItems.LEGGINGS.get());
        boolean boots = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOOTS.get());
        boolean full = helmet && chest && legs && boots && com.infinityium.config.InfinityiumConfig.FULL_SET_BONUS.get();
        if (helmet) {
            effect(player, MobEffects.NIGHT_VISION, 260, 0);
            effect(player, MobEffects.WATER_BREATHING, 260, 0);
            player.removeEffect(MobEffects.BLINDNESS);
            player.removeEffect(MobEffects.DARKNESS);
        }
        if (chest) {
            effect(player, MobEffects.REGENERATION, 100, 4);
            effect(player, MobEffects.FIRE_RESISTANCE, 260, 0);
            effect(player, MobEffects.DAMAGE_RESISTANCE, 100, 4);
            player.clearFire();
            player.setHealth(Math.min(player.getMaxHealth(), player.getHealth() + 0.1F));
        }
        if (legs) {
            effect(player, MobEffects.DAMAGE_BOOST, 100, 4);
            effect(player, MobEffects.MOVEMENT_SPEED, 100, 2);
            player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
        }
        if (full) {
            effect(player, MobEffects.REGENERATION, 100, 9);
            effect(player, MobEffects.ABSORPTION, 260, 4);
            effect(player, MobEffects.FIRE_RESISTANCE, 260, 0);
            effect(player, MobEffects.WATER_BREATHING, 260, 0);
            effect(player, MobEffects.DAMAGE_RESISTANCE, 100, 4);
            player.clearFire();
            player.removeEffect(MobEffects.WITHER);
            player.removeEffect(MobEffects.POISON);
            player.removeEffect(MobEffects.BLINDNESS);
            player.removeEffect(MobEffects.DARKNESS);
            player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            applyModifier(player, ATTACK_DAMAGE, net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE, 100.0);
            applyModifier(player, ATTACK_SPEED, net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED, 10.0);
        } else {
            removeModifier(player, ATTACK_DAMAGE, net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
            removeModifier(player, ATTACK_SPEED, net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        }
        if (legs || full) applyModifier(player, MOVEMENT, net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                com.infinityium.config.InfinityiumConfig.MOVEMENT_BONUS.get());
        else removeModifier(player, MOVEMENT, net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);

        boolean flight = com.infinityium.config.InfinityiumConfig.FLIGHT_ENABLED.get() && (boots || full);
        CompoundTag data = player.getPersistentData();
        if (flight && !player.isCreative() && !player.isSpectator()) {
            if (!player.getAbilities().mayfly) {
                data.putBoolean(FLIGHT_GRANTED, true);
                player.getAbilities().mayfly = true;
                player.onUpdateAbilities();
            }
        } else if (data.getBoolean(FLIGHT_GRANTED)) {
            if (!player.isCreative() && !player.isSpectator() && player.getAbilities().mayfly) {
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
                player.onUpdateAbilities();
            }
            data.remove(FLIGHT_GRANTED);
        }
    }

    @SubscribeEvent
    public static void reduceDamage(net.minecraftforge.event.entity.living.LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        boolean chest = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).is(ModItems.CHESTPLATE.get());
        if (!chest) return;
        boolean full = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(ModItems.HELMET.get())
                && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).is(ModItems.LEGGINGS.get())
                && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOOTS.get())
                && com.infinityium.config.InfinityiumConfig.FULL_SET_BONUS.get();
        double remainingDamage = full
                ? com.infinityium.config.InfinityiumConfig.FULL_SET_DAMAGE_MULTIPLIER.get()
                : com.infinityium.config.InfinityiumConfig.CHEST_DAMAGE_MULTIPLIER.get();
        event.setAmount((float) (event.getAmount() * remainingDamage));
    }

    @SubscribeEvent
    public static void preventFallDamage(net.minecraftforge.event.entity.living.LivingFallEvent event) {
        if (event.getEntity().getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOOTS.get()))
            event.setDamageMultiplier(0.0F);
    }

    private static void effect(Player player, net.minecraft.world.effect.MobEffect effect, int duration, int amplifier) {
        MobEffectInstance current = player.getEffect(effect);
        if (current == null || current.getDuration() <= 40 || current.getAmplifier() < amplifier)
            player.addEffect(new MobEffectInstance(effect, duration, amplifier, true, false, true));
    }
    private static void applyModifier(Player player, java.util.UUID id,
                                      net.minecraft.world.entity.ai.attributes.Attribute attribute, double amount) {
        var instance = player.getAttribute(attribute);
        if (instance != null && instance.getModifier(id) == null)
            instance.addTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(id, "Infinityium full set", amount,
                    attribute == net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED
                            ? net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_TOTAL
                            : net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADDITION));
    }
    private static void removeModifier(Player player, java.util.UUID id,
                                       net.minecraft.world.entity.ai.attributes.Attribute attribute) {
        var instance = player.getAttribute(attribute);
        if (instance != null) instance.removeModifier(id);
    }
    private ArmorEvents() {}
}
