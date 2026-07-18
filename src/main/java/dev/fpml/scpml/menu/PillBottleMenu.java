package dev.fpml.scpml.menu;

import dev.fpml.scpml.registry.ModItems;
import dev.fpml.scpml.registry.ModMenus;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ComponentItemHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.minecraft.world.inventory.ContainerLevelAccess;
import dev.fpml.scpml.registry.ModBlocks;

public class PillBottleMenu extends AbstractContainerMenu {
    public static final int SLOT_COUNT = 15;
    private final ContainerLevelAccess access;

    public PillBottleMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, new ItemStackHandler(SLOT_COUNT), ContainerLevelAccess.NULL);
    }

    public PillBottleMenu(int containerId, Inventory playerInventory, ItemStack bottleStack) {
        this(containerId, playerInventory,
            new ComponentItemHandler(bottleStack, DataComponents.CONTAINER, SLOT_COUNT),
            ContainerLevelAccess.NULL);
    }

    public PillBottleMenu(int containerId, Inventory playerInventory, IItemHandler pillInventory, ContainerLevelAccess access) {
        super(ModMenus.PILL_BOTTLE_MENU.get(), containerId);
        this.access = access;

        int startX = 61;
        int startY = 22;

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 3; col++) {
                this.addSlot(new SlotItemHandler(
                    pillInventory,
                    row * 3 + col,
                    startX + col * 19,
                    startY + row * 19
                ) {
                    @Override
                    public boolean mayPlace(ItemStack stack) {
                        return stack.is(ModItems.SCP_500.get());
                    }
                });
            }
        }

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(
                    playerInventory,
                    col + row * 9 + 9,
                    8 + col * 18,
                    133 + row * 18
                ));
            }
        }

        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(
                playerInventory,
                col,
                8 + col * 18,
                191
            ));
        }
    }

    @Override
        public boolean stillValid(Player player) {
            if (this.access == ContainerLevelAccess.NULL) {
                return true;
            }
            return AbstractContainerMenu.stillValid(this.access, player, ModBlocks.PILL_BOTTLE_BLOCK.get());
        }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            result = stackInSlot.copy();
            if (index < SLOT_COUNT) {
                if (!this.moveItemStackTo(stackInSlot, SLOT_COUNT, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!stackInSlot.is(ModItems.SCP_500.get())
                    || !this.moveItemStackTo(stackInSlot, 0, SLOT_COUNT, false)) {
                    return ItemStack.EMPTY;
                }
            }
            if (stackInSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return result;
    }
}
