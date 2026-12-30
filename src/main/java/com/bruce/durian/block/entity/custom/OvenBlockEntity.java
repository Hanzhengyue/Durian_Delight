package com.bruce.durian.block.entity.custom;

import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.block.custom.OvenBlock;
import com.bruce.durian.block.entity.ModBlockEntities;
import com.bruce.durian.recipe.ModRecipes;
import com.bruce.durian.recipe.OvenRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class OvenBlockEntity extends BlockEntity {

    public static final int INPUT_COUNT = 6;
    public static final int FUEL_SLOT = 6;
    public static final int OUTPUT_SLOT = 7;
    public static final int TOTAL_SLOTS = 8;

    private final ItemStackHandler inventory = new ItemStackHandler(TOTAL_SLOTS) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, @NotNull ItemStack stack) {
            if (slot < INPUT_COUNT) {
                return true;
            }
            if (slot == FUEL_SLOT) {
                return ForgeHooks.getBurnTime(stack, RecipeType.SMELTING) > 0;
            }
            return false;
        }
    };

    private int litTime = 0;
    private int litDuration = 0;
    private int cookingProgress = 0;
    private int cookingTotalTime = 200;

    private final LazyOptional<IItemHandler> itemHandler = LazyOptional.of(() -> inventory);

    public OvenBlockEntity(BlockPos pPos, BlockState pState) {
        super(ModBlockEntities.OVEN.get(), pPos, pState);
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public int getLitTime() { return litTime; }
    public int getLitDuration() { return litDuration; }
    public int getCookingProgress() { return cookingProgress; }
    public int getCookingTotalTime() { return cookingTotalTime; }

    private Container getInputContainer() {
        return new Container() {
            @Override
            public int getContainerSize() {
                return INPUT_COUNT;
            }

            @Override
            public boolean isEmpty() {
                for (int i = 0; i < INPUT_COUNT; i++) {
                    if (!inventory.getStackInSlot(i).isEmpty()) {
                        return false;
                    }
                }
                return true;
            }

            @Override
            public ItemStack getItem(int slot) {
                return inventory.getStackInSlot(slot);
            }

            @Override
            public ItemStack removeItem(int slot, int amount) {
                return inventory.extractItem(slot, amount, false);
            }

            @Override
            public ItemStack removeItemNoUpdate(int slot) {
                return inventory.extractItem(slot, 1, false);
            }

            @Override
            public void setItem(int slot, ItemStack stack) {
                inventory.setStackInSlot(slot, stack);
            }

            @Override
            public void setChanged() {
                OvenBlockEntity.this.setChanged();
            }

            @Override
            public boolean stillValid(Player player) {
                return true;
            }

            @Override
            public void clearContent() {
                for (int i = 0; i < INPUT_COUNT; i++) {
                    inventory.setStackInSlot(i, ItemStack.EMPTY);
                }
            }
        };
    }

    @Nullable
    private OvenRecipe findMatchingRecipe() {
        if (level == null) return null;
        Container inputContainer = getInputContainer();
        Optional<OvenRecipe> opt = level.getRecipeManager()
                .getRecipeFor(ModRecipes.OVEN_TYPE.get(), inputContainer, level);
        return opt.orElse(null);
    }

    private boolean canOutputAccept(OvenRecipe recipe) {
        if (recipe == null || level == null) return false;
        ItemStack result = recipe.getResultItem(level.registryAccess());
        ItemStack output = inventory.getStackInSlot(OUTPUT_SLOT);

        if (output.isEmpty()) return true;
        if (!ItemStack.isSameItemSameTags(output, result)) return false;
        return output.getCount() + result.getCount() <= output.getMaxStackSize();
    }

    public void serverTick(BlockState state) {
        if (level == null || level.isClientSide || !state.is(ModBlocks.OVEN.get())) {
            return;
        }

        boolean wasLit = litTime > 0;
        boolean changed = false;

        OvenRecipe matchedRecipe = findMatchingRecipe();
        boolean canCook = matchedRecipe != null && canOutputAccept(matchedRecipe);

        // 1. 燃料燃烧
        if (litTime > 0) {
            litTime--;
            changed = true;
        } else if (canCook) {
            ItemStack fuel = inventory.getStackInSlot(FUEL_SLOT);
            int burn = ForgeHooks.getBurnTime(fuel, RecipeType.SMELTING);
            if (burn > 0) {
                litTime = burn;
                litDuration = burn;
                ItemStack remainder = fuel.getCraftingRemainingItem();
                inventory.extractItem(FUEL_SLOT, 1, false);
                if (!remainder.isEmpty()) {
                    inventory.insertItem(FUEL_SLOT, remainder, false);
                }
                changed = true;
            }
        }

        // 2. 只有正在燃烧且配方可烤时才推进
        boolean burning = litTime > 0;
        boolean cooking = burning && canCook;

        if (matchedRecipe != null) {
            cookingTotalTime = matchedRecipe.getCookingTime();
        }

        if (cooking) {
            cookingProgress++;
            changed = true;

            if (cookingProgress >= cookingTotalTime) {
                cook(matchedRecipe);
                cookingProgress = 0;
            }
        } else {
            // 没火 / 没配方 / 输出满：进度退回，类似原版熔炉
            if (cookingProgress > 0) {
                cookingProgress = Math.max(0, cookingProgress - 2);
                changed = true;
            }
            if (matchedRecipe == null && cookingProgress == 0) {
                cookingTotalTime = 200;
            }
        }

        // 3. 安全同步 LIT 状态
        boolean isLit = litTime > 0;
        if (wasLit != isLit) {
            if (state.hasProperty(OvenBlock.LIT) && state.getValue(OvenBlock.LIT) != isLit) {
                level.setBlock(worldPosition, state.setValue(OvenBlock.LIT, isLit), 3);
            }
        }

        if (changed) {
            setChanged();
        }
    }

    private void cook(OvenRecipe recipe) {
        Container inputContainer = getInputContainer();
        recipe.consumeInputs(inputContainer);

        ItemStack result = recipe.getResultItem(level.registryAccess());
        ItemStack output = inventory.getStackInSlot(OUTPUT_SLOT);
        if (output.isEmpty()) {
            inventory.setStackInSlot(OUTPUT_SLOT, result.copy());
        } else {
            output.grow(result.getCount());
        }
        setChanged();
    }

    @NotNull
    @Override
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return itemHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        itemHandler.invalidate();
    }

    @Override
    protected void saveAdditional(CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.put("Inventory", inventory.serializeNBT());
        pTag.putInt("LitTime", litTime);
        pTag.putInt("LitDuration", litDuration);
        pTag.putInt("CookingProgress", cookingProgress);
        pTag.putInt("CookingTotalTime", cookingTotalTime);
    }

    @Override
    public void load(CompoundTag pTag) {
        super.load(pTag);
        inventory.deserializeNBT(pTag.getCompound("Inventory"));
        litTime = pTag.getInt("LitTime");
        litDuration = pTag.getInt("LitDuration");
        cookingProgress = pTag.getInt("CookingProgress");
        cookingTotalTime = pTag.getInt("CookingTotalTime");
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        saveAdditional(tag);
        return tag;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}