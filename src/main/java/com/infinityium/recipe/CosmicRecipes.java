package com.infinityium.recipe;

import net.minecraft.resources.ResourceLocation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.infinityium.Infinityium.MOD_ID;

public final class CosmicRecipes {
    private static ResourceLocation id(String value) { return new ResourceLocation(value.contains(":") ? value : MOD_ID + ":" + value); }
    private static CosmicRecipe recipe(String output, Object... pairs) {
        Map<ResourceLocation, Integer> ingredients = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) ingredients.put(id((String) pairs[i]), (Integer) pairs[i + 1]);
        return new CosmicRecipe(output, Map.copyOf(ingredients), id(output));
    }
    public static final List<CosmicRecipe> ALL = List.of(
        recipe("cosmic_keystone", "create:precision_mechanism",4,"create:mechanical_crafter",4,"mekanism:atomic_alloy",2,"mekanism:pellet_polonium",2,"botania:terrasteel_ingot",4,"botania:gaia_ingot",2,"ae2:singularity",1,"ars_nouveau:source_gem",16,"minecraft:echo_shard",8,"minecraft:nether_star",2,"minecraft:dragon_egg",1,"minecraft:end_crystal",8),
        recipe("void_essence", "minecraft:ender_pearl",32,"minecraft:echo_shard",16,"minecraft:obsidian",64,"minecraft:crying_obsidian",32,"minecraft:shulker_shell",16,"minecraft:phantom_membrane",32,"minecraft:wither_rose",16,"minecraft:dragon_breath",16,"minecraft:end_crystal",8,"minecraft:nether_star",2,"ae2:singularity",2,"ars_nouveau:source_gem",32),
        recipe("eternal_alloy", "minecraft:netherite_ingot",16,"minecraft:diamond_block",8,"minecraft:ancient_debris",32,"minecraft:gold_block",16,"minecraft:iron_block",16,"create:precision_mechanism",8,"mekanism:ingot_refined_obsidian",8,"mekanism:atomic_alloy",4,"botania:terrasteel_ingot",8,"minecraft:blaze_rod",32,"minecraft:magma_cream",32,"minecraft:nether_star",2),
        recipe("divine_core", "minecraft:dragon_egg",1,"minecraft:nether_star",4,"minecraft:totem_of_undying",8,"minecraft:enchanted_golden_apple",8,"minecraft:beacon",2,"botania:gaia_ingot",4,"botania:terrasteel_ingot",8,"mekanism:pellet_polonium",4,"ars_nouveau:source_gem",32,"minecraft:end_crystal",16,"minecraft:heart_of_the_sea",4,"minecraft:conduit",2),
        recipe("infinity_shard", "minecraft:dragon_egg",1,"minecraft:nether_star",8,"minecraft:echo_shard",32,"minecraft:amethyst_block",32,"minecraft:diamond_block",16,"minecraft:emerald_block",16,"minecraft:end_crystal",16,"mekanism:pellet_polonium",8,"ae2:singularity",4,"botania:gaia_ingot",4,"ars_nouveau:source_gem",64,"void_essence",4),
        recipe("core_ingot", "minecraft:netherite_ingot",8,"minecraft:diamond_block",4,"minecraft:emerald_block",4,"minecraft:echo_shard",8,"minecraft:amethyst_block",8,"minecraft:ancient_debris",16,"minecraft:end_crystal",4,"minecraft:nether_star",1,"minecraft:dragon_breath",8,"minecraft:heart_of_the_sea",2,"minecraft:enchanted_golden_apple",4,"minecraft:wither_skeleton_skull",8,"minecraft:blaze_rod",16,"minecraft:ender_pearl",32,"minecraft:shulker_shell",16,"cosmic_keystone",1),
        recipe("eternal_ingot", "core_ingot",9,"eternal_alloy",1,"divine_core",1),
        recipe("celestial_ingot", "eternal_ingot",9,"cosmic_keystone",1,"void_essence",1),
        recipe("astral_ingot", "celestial_ingot",9,"divine_core",1,"infinity_shard",1),
        recipe("infinityium_ingot", "astral_ingot",9,"void_essence",4,"eternal_alloy",4,"infinity_shard",1),
        recipe("infinityium_helmet", "infinityium_ingot",5),
        recipe("infinityium_chestplate", "infinityium_ingot",8),
        recipe("infinityium_leggings", "infinityium_ingot",7),
        recipe("infinityium_boots", "infinityium_ingot",4)
    );
    public static CosmicRecipe matching(net.minecraft.world.Container inventory) {
        for (CosmicRecipe recipe : ALL) {
            boolean available = true;
            Map<ResourceLocation, Integer> found = new LinkedHashMap<>();
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                var stack = inventory.getItem(i);
                if (!stack.isEmpty()) found.merge(net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(stack.getItem()), stack.getCount(), Integer::sum);
            }
            for (var entry : recipe.ingredients().entrySet()) {
                String namespace = entry.getKey().getNamespace();
                if (!namespace.equals("minecraft") && !com.infinityium.config.InfinityiumConfig.OPTIONAL_INTEGRATIONS.get()) {
                    available = false;
                    break;
                }
                if (!namespace.equals("minecraft") && !net.minecraftforge.fml.ModList.get().isLoaded(namespace)) {
                    available = false;
                    break;
                }
                var item = net.minecraftforge.registries.ForgeRegistries.ITEMS.getValue(entry.getKey());
                if (item == null || item == net.minecraft.world.item.Items.AIR || found.getOrDefault(entry.getKey(), 0) < entry.getValue()) { available = false; break; }
            }
            if (available) return recipe;
        }
        return null;
    }
    private CosmicRecipes() {}
}
