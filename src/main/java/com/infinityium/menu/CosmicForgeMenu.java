package com.infinityium.menu;

import com.infinityium.block.entity.CosmicForgeBlockEntity;
import com.infinityium.recipe.CosmicRecipe;
import com.infinityium.recipe.CosmicRecipes;
import com.infinityium.registry.ModMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;

public class CosmicForgeMenu extends AbstractContainerMenu {
    private final CosmicForgeBlockEntity forge;
    private final Container input;
    private final Container output = new SimpleContainer(1);

    public CosmicForgeMenu(int id, Inventory inventory, FriendlyByteBuf data) {
        this(id, inventory, (CosmicForgeBlockEntity) inventory.player.level().getBlockEntity(data.readBlockPos()));
    }
    public CosmicForgeMenu(int id, Inventory inventory, CosmicForgeBlockEntity forge) {
        super(ModMenus.COSMIC_FORGE.get(), id);
        this.forge = forge;
        this.input = forge.asContainer();
        for (int row = 0; row < 4; row++) for (int col = 0; col < 9; col++)
            addSlot(new Slot(input, row * 9 + col, 8 + col * 18, 18 + row * 18) {
                @Override public void setChanged() { super.setChanged(); persistInput(); updateResult(); }
            });
        addSlot(new Slot(output, 0, 176, 54) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
            @Override public boolean mayPickup(Player player) {
                CosmicRecipe current = CosmicRecipes.matching(input);
                return current != null && !output.getItem(0).isEmpty()
                        && current.result().getItem() == output.getItem(0).getItem();
            }
            @Override public void onTake(Player player, ItemStack stack) { consumeRecipe(); super.onTake(player, stack); }
        });
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 112 + row * 18));
        for (int col = 0; col < 9; col++) addSlot(new Slot(inventory, col, 8 + col * 18, 170));
        syncFromBlockEntity();
        updateResult();
    }
    private void syncFromBlockEntity() { for (int i = 0; i < 36; i++) input.setItem(i, forge.items().getStackInSlot(i).copy()); }
    private void persistInput() { for (int i = 0; i < 36; i++) forge.items().setStackInSlot(i, input.getItem(i).copy()); }
    private void updateResult() {
        CosmicRecipe recipe = CosmicRecipes.matching(input);
        output.setItem(0, recipe == null ? ItemStack.EMPTY : recipe.result());
    }
    private void consumeRecipe() {
        CosmicRecipe recipe = CosmicRecipes.matching(input);
        if (recipe == null) return;
        for (var requirement : recipe.ingredients().entrySet()) {
            int remaining = requirement.getValue();
            for (int i = 0; i < 36 && remaining > 0; i++) {
                ItemStack stack = input.getItem(i);
                if (!stack.isEmpty() && requirement.getKey().equals(net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(stack.getItem()))) {
                    int amount = Math.min(remaining, stack.getCount());
                    stack.shrink(amount);
                    remaining -= amount;
                }
            }
        }
        persistInput();
        updateResult();
    }
    @Override public boolean stillValid(Player player) { return forge.stillValid(player); }
    @Override public ItemStack quickMoveStack(Player player, int index) {
        ItemStack original = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot == null || !slot.hasItem()) return original;
        if (index == 36 && !slot.mayPickup(player)) return original;
        ItemStack moving = slot.getItem();
        original = moving.copy();
        if (index == 36) {
            ItemStack result = moving.copy();
            if (!moveItemStackTo(result, 37, 73, true)) return ItemStack.EMPTY;
            slot.onTake(player, moving);
            return original;
        }
        if (index < 36) {
            if (!moveItemStackTo(moving, 37, 73, false)) return ItemStack.EMPTY;
        } else if (!moveItemStackTo(moving, 0, 36, false)) return ItemStack.EMPTY;
        if (moving.isEmpty()) slot.set(ItemStack.EMPTY); else slot.setChanged();
        slot.onTake(player, moving);
        persistInput();
        updateResult();
        return original;
    }
    @Override public void removed(Player player) { persistInput(); super.removed(player); }
}
