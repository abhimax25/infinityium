package com.infinityium.block.entity;

import com.infinityium.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.world.item.ItemStack;

public class CosmicForgeBlockEntity extends BlockEntity implements net.minecraft.world.MenuProvider {
    private final ItemStackHandler items = new ItemStackHandler(36) {
        @Override protected void onContentsChanged(int slot) { setChanged(); }
        @Override public boolean isItemValid(int slot, ItemStack stack) { return slot < 36; }
    };
    private LazyOptional<IItemHandler> itemHandler = LazyOptional.of(() -> items);

    public CosmicForgeBlockEntity(BlockPos pos, BlockState state) { super(ModBlockEntities.COSMIC_FORGE.get(), pos, state); }
    public ItemStackHandler items() { return items; }
    @Override protected void saveAdditional(CompoundTag tag) { tag.put("Inventory", items.serializeNBT()); super.saveAdditional(tag); }
    @Override public void load(CompoundTag tag) { super.load(tag); if (tag.contains("Inventory")) items.deserializeNBT(tag.getCompound("Inventory")); }
    @Override public void invalidateCaps() { super.invalidateCaps(); itemHandler.invalidate(); }
    @Override public <T> LazyOptional<T> getCapability(net.minecraftforge.common.capabilities.Capability<T> cap, net.minecraft.core.Direction side) {
        if (cap == net.minecraftforge.common.capabilities.ForgeCapabilities.ITEM_HANDLER) return itemHandler.cast();
        return super.getCapability(cap, side);
    }
    @Override public net.minecraft.network.chat.Component getDisplayName() { return net.minecraft.network.chat.Component.translatable("block.infinityium.cosmic_forge"); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) { return new com.infinityium.menu.CosmicForgeMenu(id, inventory, this); }
    public Container asContainer() {
        return new Container() {
            @Override public int getContainerSize() { return 36; }
            @Override public boolean isEmpty() {
                for (int i = 0; i < getContainerSize(); i++) if (!items.getStackInSlot(i).isEmpty()) return false;
                return true;
            }
            @Override public ItemStack getItem(int slot) { return items.getStackInSlot(slot); }
            @Override public ItemStack removeItem(int slot, int count) { return items.extractItem(slot, count, false); }
            @Override public ItemStack removeItemNoUpdate(int slot) { return items.extractItem(slot, Integer.MAX_VALUE, false); }
            @Override public void setItem(int slot, ItemStack stack) { items.setStackInSlot(slot, stack); }
            @Override public void setChanged() { CosmicForgeBlockEntity.this.setChanged(); }
            @Override public boolean stillValid(Player player) { return CosmicForgeBlockEntity.this.stillValid(player); }
            @Override public void clearContent() {
                for (int i = 0; i < getContainerSize(); i++) items.setStackInSlot(i, ItemStack.EMPTY);
            }
        };
    }
    public boolean stillValid(Player player) { return !isRemoved() && player.distanceToSqr(worldPosition.getX()+0.5, worldPosition.getY()+0.5, worldPosition.getZ()+0.5) <= 64.0; }
}
