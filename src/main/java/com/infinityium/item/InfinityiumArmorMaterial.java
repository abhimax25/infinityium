package com.infinityium.item;

import com.infinityium.Infinityium;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public final class InfinityiumArmorMaterial implements ArmorMaterial {
    public static final ArmorMaterial INSTANCE = new InfinityiumArmorMaterial();
    private static final String[] NAMES = {"helmet", "chestplate", "leggings", "boots"};
    private InfinityiumArmorMaterial() {}
    @Override public int getDurabilityForType(net.minecraft.world.item.ArmorItem.Type slot) {
        return switch (slot) {
            case HELMET -> 407;
            case CHESTPLATE -> 592;
            case LEGGINGS -> 555;
            case BOOTS -> 481;
            default -> 0;
        };
    }
    @Override public int getDefenseForType(net.minecraft.world.item.ArmorItem.Type slot) {
        return switch (slot) {
            case HELMET -> 20;
            case CHESTPLATE -> 32;
            case LEGGINGS -> 28;
            case BOOTS -> 20;
            default -> 0;
        };
    }
    @Override public int getEnchantmentValue() { return 50; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    @Override public String getName() { return Infinityium.MOD_ID + ":infinityium"; }
    @Override public float getToughness() { return 16.0F; }
    @Override public float getKnockbackResistance() { return 1.0F; }
}
