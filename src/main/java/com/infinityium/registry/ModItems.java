package com.infinityium.registry;

import com.infinityium.Infinityium;
import com.infinityium.item.InfinityiumArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Infinityium.MOD_ID);
    private static RegistryObject<Item> material(String name) { return ITEMS.register(name, () -> new Item(new Item.Properties())); }
    public static final RegistryObject<Item> CORE_INGOT = material("core_ingot");
    public static final RegistryObject<Item> ETERNAL_INGOT = material("eternal_ingot");
    public static final RegistryObject<Item> CELESTIAL_INGOT = material("celestial_ingot");
    public static final RegistryObject<Item> ASTRAL_INGOT = material("astral_ingot");
    public static final RegistryObject<Item> INFINITYIUM_INGOT = material("infinityium_ingot");
    public static final RegistryObject<Item> COSMIC_KEYSTONE = material("cosmic_keystone");
    public static final RegistryObject<Item> VOID_ESSENCE = material("void_essence");
    public static final RegistryObject<Item> ETERNAL_ALLOY = material("eternal_alloy");
    public static final RegistryObject<Item> DIVINE_CORE = material("divine_core");
    public static final RegistryObject<Item> INFINITY_SHARD = material("infinity_shard");
    public static final RegistryObject<Item> HELMET = ITEMS.register("infinityium_helmet", () -> new InfinityiumArmorItem(net.minecraft.world.item.ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryObject<Item> CHESTPLATE = ITEMS.register("infinityium_chestplate", () -> new InfinityiumArmorItem(net.minecraft.world.item.ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryObject<Item> LEGGINGS = ITEMS.register("infinityium_leggings", () -> new InfinityiumArmorItem(net.minecraft.world.item.ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryObject<Item> BOOTS = ITEMS.register("infinityium_boots", () -> new InfinityiumArmorItem(net.minecraft.world.item.ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryObject<Item> COSMIC_FORGE_ITEM = ITEMS.register("cosmic_forge", () -> new net.minecraft.world.item.BlockItem(ModBlocks.COSMIC_FORGE.get(), new Item.Properties()));

    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, Infinityium.MOD_ID);
    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("infinityium", () -> CreativeModeTab.builder()
            .title(net.minecraft.network.chat.Component.translatable("itemGroup.infinityium"))
            .icon(() -> new ItemStack(INFINITYIUM_INGOT.get()))
            .displayItems((parameters, output) -> ITEMS.getEntries().forEach(entry -> output.accept(entry.get())))
            .build());
    private ModItems() {}
}
