package com.infinityium.item;

import com.infinityium.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;

public class InfinityiumArmorItem extends ArmorItem {
    public InfinityiumArmorItem(Type type, Properties properties) {
        super(InfinityiumArmorMaterial.INSTANCE, type, properties);
    }

    public static boolean wearingFullSet(LivingEntity entity) {
        return entity.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.HELMET.get())
                && entity.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.CHESTPLATE.get())
                && entity.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.LEGGINGS.get())
                && entity.getItemBySlot(EquipmentSlot.FEET).is(ModItems.BOOTS.get());
    }
}
