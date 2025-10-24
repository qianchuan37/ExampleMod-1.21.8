package net.qianchuan.examplemod.menu;

import lombok.Getter;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleMenu extends AbstractContainerMenu {
    private final Container container;
    private final int containerRows;
    
    public ExampleMenu(int containerId, Inventory playerInventory, int rows) {
        super(ModRegistry.EXAMPLE_MENU.get(), containerId);
        this.container = playerInventory;
        this.containerRows = 7;
    }
    
    public ExampleMenu(int containerId, Inventory playerInventory, Container container, int rows) {
        super(ModRegistry.EXAMPLE_MENU.get(), containerId);
        checkContainerSize(container, rows * 9);
        this.container = container;
        this.containerRows = rows;
        container.startOpen(playerInventory.player);
        this.addChestGrid(container);
        int j = 18 + this.containerRows * 18 + 13;
        this.addStandardInventorySlots(playerInventory, 8, j);
    }
    
    private void addChestGrid(Container container) {
        for (int i = 0; i < this.containerRows; ++i) {
            for(int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(container, j + i * 9, 8 + j * 18, 18 + i * 18));
            }
        }
        
    }
    
    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < this.containerRows * 9) {
                if (!this.moveItemStackTo(itemstack1, this.containerRows * 9, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemstack1, 0, this.containerRows * 9, false)) {
                return ItemStack.EMPTY;
            }
            
            if (itemstack1.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return itemstack;
    }
    
    @Override
    public boolean stillValid(@NotNull Player player) {
        return this.container.stillValid(player);
    }
    
    public void removed(@NotNull Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }
}
