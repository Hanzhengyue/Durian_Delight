package com.bruce.durian.menu;

import com.bruce.durian.block.entity.custom.OvenBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class OvenMenu extends AbstractContainerMenu {

    private final OvenBlockEntity oven;
    private final Level level;
    private final ContainerData data;

    public OvenMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, getBlockEntity(inv, extraData));
    }

    public OvenMenu(int pContainerId, Inventory inv, OvenBlockEntity oven) {
        super(ModMenus.OVEN_MENU.get(), pContainerId);
        this.oven = oven;
        this.level = inv.player.level();

        // 0~5 输入槽：3列 × 2行，上面三个、下面三个
        for (int i = 0; i < OvenBlockEntity.INPUT_COUNT; i++) {
            int col = i % 3;
            int row = i / 3;
            addSlot(new SlotItemHandler(oven.getInventory(), i,
                    30 + col * 18,
                    16 + row * 18) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return true;
                }
            });
        }

        // 6 燃料槽：在火焰图标左边
        addSlot(new SlotItemHandler(oven.getInventory(), OvenBlockEntity.FUEL_SLOT, 30, 53) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0;
            }
        });

        // 7 输出槽：箭头右边，使用自定义 OutputSlot
        addSlot(new OutputSlot(oven.getInventory(), OvenBlockEntity.OUTPUT_SLOT, 125, 27) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        // 玩家背包
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(inv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        // 快捷栏
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(inv, col, 8 + col * 18, 142));
        }

        this.data = new ContainerData() {
            private final int[] clientVals = new int[4];

            @Override
            public int get(int index) {
                if (level.isClientSide) {
                    return clientVals[index];
                }
                return switch (index) {
                    case 0 -> oven.getCookingProgress();
                    case 1 -> Math.max(1, oven.getCookingTotalTime());
                    case 2 -> oven.getLitTime();
                    case 3 -> Math.max(1, oven.getLitDuration());
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                clientVals[index] = value;
            }

            @Override
            public int getCount() {
                return 4;
            }
        };
        addDataSlots(this.data);
    }

    private static OvenBlockEntity getBlockEntity(Inventory inv, FriendlyByteBuf buf) {
        var pos = buf.readBlockPos();
        BlockEntity be = inv.player.level().getBlockEntity(pos);
        if (be instanceof OvenBlockEntity oven) {
            return oven;
        }
        throw new IllegalStateException("OvenBlockEntity not found at " + pos);
    }

    public OvenBlockEntity getOven() {
        return oven;
    }

    public int getCookingProgress() {
        return data.get(0);
    }

    public int getCookingTotalTime() {
        return data.get(1);
    }

    public int getLitTime() {
        return data.get(2);
    }

    public int getLitDuration() {
        return data.get(3);
    }

    public boolean isLit() {
        return getLitTime() > 0;
    }

    public int getLitProgress() {
        int lit = getLitTime();
        int dur = getLitDuration();
        return lit != 0 && dur != 0 ? lit * 13 / dur : 0;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(net.minecraft.world.inventory.ContainerLevelAccess.create(level, oven.getBlockPos()),
                player, oven.getBlockState().getBlock());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (slot == null || !slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        int ovenSlotCount = OvenBlockEntity.TOTAL_SLOTS;
        int playerStart = ovenSlotCount;
        int playerEnd = playerStart + 36;

        if (index < ovenSlotCount) {
            if (!moveItemStackTo(stack, playerStart, playerEnd, true)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0) {
                if (!moveItemStackTo(stack, OvenBlockEntity.FUEL_SLOT, OvenBlockEntity.FUEL_SLOT + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(stack, 0, OvenBlockEntity.INPUT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        }

        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }


    public static class OutputSlot extends SlotItemHandler {
        private boolean hideItem = false;

        public OutputSlot(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
            super(itemHandler, index, xPosition, yPosition);
        }

        public void setHideItem(boolean hide) {
            this.hideItem = hide;
        }

        @Override
        public ItemStack getItem() {
            return hideItem ? ItemStack.EMPTY : super.getItem();
        }
    }
}