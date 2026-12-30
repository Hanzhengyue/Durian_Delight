package com.bruce.durian.block.entity.custom;

import com.bruce.durian.block.entity.ModBlockEntities;
import com.bruce.durian.recipe.CurdlingRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BarrelBlockEntity extends BlockEntity {

    private ItemStack liquidInput = ItemStack.EMPTY;
    private ItemStack outputItem = ItemStack.EMPTY;
    private ItemStack requiredTool = ItemStack.EMPTY;
    private ItemStack catalystUsed = ItemStack.EMPTY;
    private long curdleStartTime = -1L;
    private int curdleDuration = 0;

    // 渲染属性
    private int liquidColor = 0xFFFFFFFF;
    private ResourceLocation liquidTexture = ResourceLocation.parse("minecraft:block/water_still");
    private int curdColor = 0xFFF5F0DC;
    private ResourceLocation curdTexture = ResourceLocation.parse("minecraft:block/snow");

    private float liquidOpacity = 1.0F;
    private float curdOpacity = 1.0F;
    private boolean renderCatalyst = true;

    public BarrelBlockEntity(BlockPos pPos, BlockState pState) {
        super(ModBlockEntities.BARREL.get(), pPos, pState);
    }

    public ItemStack getLiquidInput() { return liquidInput; }
    public ItemStack getOutputItem() { return outputItem; }
    public ItemStack getRequiredTool() { return requiredTool; }
    public ItemStack getCatalystUsed() { return catalystUsed; }

    public int getLiquidColor() { return liquidColor; }
    public ResourceLocation getLiquidTexture() { return liquidTexture; }
    public int getCurdColor() { return curdColor; }
    public ResourceLocation getCurdTexture() { return curdTexture; }

    public float getLiquidOpacity() { return liquidOpacity; }
    public float getCurdOpacity() { return curdOpacity; }
    public boolean isRenderCatalyst() { return renderCatalyst; }

    public boolean hasLiquid() { return !liquidInput.isEmpty(); }

    public void setLiquidInput(ItemStack stack,
                               int liquidColor, ResourceLocation liquidTexture,
                               int curdColor, ResourceLocation curdTexture,
                               float liquidOpacity, float curdOpacity,
                               boolean renderCatalyst) {
        this.liquidInput = stack.copy();
        this.outputItem = ItemStack.EMPTY;
        this.requiredTool = ItemStack.EMPTY;
        this.catalystUsed = ItemStack.EMPTY;
        this.curdleStartTime = -1L;
        this.curdleDuration = 0;

        this.liquidColor = liquidColor;
        this.liquidTexture = liquidTexture;
        this.curdColor = curdColor;
        this.curdTexture = curdTexture;
        this.liquidOpacity = liquidOpacity;
        this.curdOpacity = curdOpacity;
        this.renderCatalyst = renderCatalyst;
        setChanged();
    }

    public void startCurdling(ItemStack catalyst, ItemStack output, ItemStack tool, int duration, long gameTime) {
        this.catalystUsed = catalyst.copy();
        this.outputItem = output.copy();
        this.requiredTool = tool.copy();
        this.curdleStartTime = gameTime;
        this.curdleDuration = Math.max(1, duration);
        setChanged();
    }

    public void clearAll() {
        this.liquidInput = ItemStack.EMPTY;
        this.outputItem = ItemStack.EMPTY;
        this.requiredTool = ItemStack.EMPTY;
        this.catalystUsed = ItemStack.EMPTY;
        this.curdleStartTime = -1L;
        this.curdleDuration = 0;
        setChanged();
    }

    public boolean isCurdling(long gameTime) {
        return hasLiquid() && curdleStartTime >= 0 && curdleDuration > 0;
    }

    public boolean isCurdled(long gameTime) {
        return isCurdling(gameTime) && gameTime - curdleStartTime >= curdleDuration;
    }

    public float getProgress(long gameTime) {
        if (!isCurdling(gameTime)) return 0.0F;
        return Math.min(1.0F, (float) (gameTime - curdleStartTime) / (float) curdleDuration);
    }

    public void syncToClient() {
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.put("LiquidInput", liquidInput.save(new CompoundTag()));
        pTag.put("OutputItem", outputItem.save(new CompoundTag()));
        pTag.put("RequiredTool", requiredTool.save(new CompoundTag()));
        pTag.put("CatalystUsed", catalystUsed.save(new CompoundTag()));
        pTag.putLong("CurdleStartTime", curdleStartTime);
        pTag.putInt("CurdleDuration", curdleDuration);

        pTag.putInt("LiquidColor", liquidColor);
        pTag.putString("LiquidTexture", liquidTexture.toString());
        pTag.putInt("CurdColor", curdColor);
        pTag.putString("CurdTexture", curdTexture.toString());

        pTag.putFloat("LiquidOpacity", liquidOpacity);
        pTag.putFloat("CurdOpacity", curdOpacity);
        pTag.putBoolean("RenderCatalyst", renderCatalyst);
    }

    @Override
    public void load(CompoundTag pTag) {
        super.load(pTag);
        liquidInput = pTag.contains("LiquidInput") ? ItemStack.of(pTag.getCompound("LiquidInput")) : ItemStack.EMPTY;
        outputItem = pTag.contains("OutputItem") ? ItemStack.of(pTag.getCompound("OutputItem")) : ItemStack.EMPTY;
        requiredTool = pTag.contains("RequiredTool") ? ItemStack.of(pTag.getCompound("RequiredTool")) : ItemStack.EMPTY;
        catalystUsed = pTag.contains("CatalystUsed") ? ItemStack.of(pTag.getCompound("CatalystUsed")) : ItemStack.EMPTY;
        curdleStartTime = pTag.contains("CurdleStartTime") ? pTag.getLong("CurdleStartTime") : -1L;
        curdleDuration = pTag.contains("CurdleDuration") ? pTag.getInt("CurdleDuration") : 0;

        liquidColor = pTag.contains("LiquidColor") ? pTag.getInt("LiquidColor") : 0xFFFFFFFF;
        if (pTag.contains("LiquidTexture")) {
            liquidTexture = ResourceLocation.parse(pTag.getString("LiquidTexture"));
        }
        curdColor = pTag.contains("CurdColor") ? pTag.getInt("CurdColor") : 0xFFF5F0DC;
        if (pTag.contains("CurdTexture")) {
            curdTexture = ResourceLocation.parse(pTag.getString("CurdTexture"));
        }

        liquidOpacity = pTag.contains("LiquidOpacity") ? pTag.getFloat("LiquidOpacity") : 1.0F;
        curdOpacity = pTag.contains("CurdOpacity") ? pTag.getFloat("CurdOpacity") : 1.0F;
        renderCatalyst = !pTag.contains("RenderCatalyst") || pTag.getBoolean("RenderCatalyst");
    }
    public void setRenderCatalyst(boolean renderCatalyst) {
        this.renderCatalyst = renderCatalyst;
        setChanged();
    }
    public void applyRenderData(CurdlingRecipe recipe) {
        this.liquidColor = recipe.getLiquidColor();
        this.liquidTexture = recipe.getLiquidTexture();
        this.curdColor = recipe.getCurdColor();
        this.curdTexture = recipe.getCurdTexture();
        this.liquidOpacity = recipe.getLiquidOpacity();
        this.curdOpacity = recipe.getCurdOpacity();
        this.renderCatalyst = recipe.isRenderCatalyst();
        setChanged();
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

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);
        load(tag);
    }
}