package com.infinityium.registry;

import com.infinityium.Infinityium;
import com.infinityium.menu.CosmicForgeMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, Infinityium.MOD_ID);
    public static final RegistryObject<MenuType<CosmicForgeMenu>> COSMIC_FORGE = MENUS.register("cosmic_forge", () -> IForgeMenuType.create(CosmicForgeMenu::new));
    private ModMenus() {}
}
