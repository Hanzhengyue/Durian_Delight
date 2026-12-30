package com.bruce.durian.block.entity.custom;

import com.bruce.durian.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class DryingRackBlockEntity extends BlockEntity {

    private ItemStack inputItem = ItemStack.EMPTY;
    private ItemStack outputItem = ItemStack.EMPTY;
    private long dryStartTime = -1L;
    private int dryDuration = 0;

    public DryingRackBlockEntity(BlockPos pPos, BlockState pState) {
        super(ModBlockEntities.DRYING_RACK.get(), pPos, pState);
    }

    public ItemStack getInputItem() {
        return inputItem;
    }

    public ItemStack getOutputItem() {
        return outputItem;
    }

    public long getDryStartTime() {
        return dryStartTime;
    }

    public int getDryDuration() {
        return dryDuration;
    }

    public boolean hasItem() {
        return !inputItem.isEmpty();
    }

    public void startDrying(ItemStack input, ItemStack output, int duration, long gameTime) {
        this.inputItem = input.copy();
        this.outputItem = output.copy();
        this.dryStartTime = gameTime;
        this.dryDuration = Math.max(1, duration);
        setChanged();
    }

    public void clear() {
        this.inputItem = ItemStack.EMPTY;
        this.outputItem = ItemStack.EMPTY;
        this.dryStartTime = -1L;
        this.dryDuration = 0;
        setChanged();
    }

    public boolean isDried(long currentGameTime) {
        if (inputItem.isEmpty() || dryStartTime < 0 || dryDuration <= 0) {
            return false;
        }
        return currentGameTime - dryStartTime >= dryDuration;
    }

    public boolean isDrying(long currentGameTime) {
        return !inputItem.isEmpty() && dryStartTime >= 0 && !isDried(currentGameTime);
    }

    public float getProgress(long currentGameTime) {
        if (inputItem.isEmpty() || dryStartTime < 0 || dryDuration <= 0) {
            return 0.0F;
        }
        return Math.min(1.0F, (float) (currentGameTime - dryStartTime) / (float) dryDuration);
    }

    /** 当前应显示/取出的物品：干了就是 output，没干就是 input */
    public ItemStack getDisplayItem(long currentGameTime) {
        if (inputItem.isEmpty()) {
            return ItemStack.EMPTY;
        }
        return isDried(currentGameTime) ? outputItem : inputItem;
    }

    /** 主动同步到客户端 */
    public void syncToClient() {
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.put("InputItem", inputItem.save(new CompoundTag()));
        pTag.put("OutputItem", outputItem.save(new CompoundTag()));
        pTag.putLong("DryStartTime", dryStartTime);
        pTag.putInt("DryDuration", dryDuration);
    }

    @Override
    public void load(CompoundTag pTag) {
        super.load(pTag);
        this.inputItem = pTag.contains("InputItem")
                ? ItemStack.of(pTag.getCompound("InputItem")) : ItemStack.EMPTY;
        this.outputItem = pTag.contains("OutputItem")
                ? ItemStack.of(pTag.getCompound("OutputItem")) : ItemStack.EMPTY;
        this.dryStartTime = pTag.contains("DryStartTime") ? pTag.getLong("DryStartTime") : -1L;
        this.dryDuration = pTag.contains("DryDuration") ? pTag.getInt("DryDuration") : 0;
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        tag.put("InputItem", inputItem.save(new CompoundTag()));
        tag.put("OutputItem", outputItem.save(new CompoundTag()));
        tag.putLong("DryStartTime", dryStartTime);
        tag.putInt("DryDuration", dryDuration);
        return tag;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);
        this.inputItem = tag.contains("InputItem")
                ? ItemStack.of(tag.getCompound("InputItem")) : ItemStack.EMPTY;
        this.outputItem = tag.contains("OutputItem")
                ? ItemStack.of(tag.getCompound("OutputItem")) : ItemStack.EMPTY;
        this.dryStartTime = tag.contains("DryStartTime") ? tag.getLong("DryStartTime") : -1L;
        this.dryDuration = tag.contains("DryDuration") ? tag.getInt("DryDuration") : 0;
    }
}