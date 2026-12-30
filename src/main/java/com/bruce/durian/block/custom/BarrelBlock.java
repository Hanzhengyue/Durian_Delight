package com.bruce.durian.block.custom;

import com.bruce.durian.block.entity.custom.BarrelBlockEntity;
import com.bruce.durian.item.ModItems;
import com.bruce.durian.recipe.CurdlingRecipe;
import com.bruce.durian.recipe.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class BarrelBlock extends Block implements EntityBlock {

    public static final int STAGE_EMPTY = 0;   // 空桶
    public static final int STAGE_LIQUID = 1;  // 已倒入液体
    public static final int STAGE_WAITING = 2; // 凝固中
    public static final int STAGE_READY = 3;   // 凝固完成

    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 3);

    public BarrelBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(STAGE, STAGE_EMPTY));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(STAGE);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new BarrelBlockEntity(pPos, pState);
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos,
                                 Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (pLevel.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        BlockEntity be = pLevel.getBlockEntity(pPos);
        if (!(be instanceof BarrelBlockEntity barrel)) {
            return InteractionResult.PASS;
        }

        int stage = pState.getValue(STAGE);
        ItemStack held = pPlayer.getItemInHand(pHand);
        long gameTime = pLevel.getGameTime();

        // ================= 1. 空桶 + 配方输入液体：倒入液体 =================
        if (stage == STAGE_EMPTY) {
            Optional<CurdlingRecipe> recipeOpt = findRecipeByInput(pLevel, held);
            if (recipeOpt.isPresent()) {
                CurdlingRecipe recipe = recipeOpt.get();

                // 写入液体物品以及对应的颜色/纹理渲染信息
                barrel.setLiquidInput(
                        held.copyWithCount(1),
                        recipe.getLiquidColor(),
                        recipe.getLiquidTexture(),
                        recipe.getCurdColor(),
                        recipe.getCurdTexture(),
                        recipe.getLiquidOpacity(),
                        recipe.getCurdOpacity(),
                        recipe.isRenderCatalyst()
                );
                barrel.syncToClient();

                pLevel.setBlock(pPos, pState.setValue(STAGE, STAGE_LIQUID), 3);
                pLevel.playSound(null, pPos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);

                if (!pPlayer.isCreative()) {
                    held.shrink(1);
                    if (!recipe.getContainer().isEmpty()) {
                        giveItem(pPlayer, recipe.getContainer());
                    }
                }
                return InteractionResult.CONSUME;
            }
        }

        // ================= 2. 有液体 + 凝固剂：开始凝固 =================
        if (stage == STAGE_LIQUID && barrel.hasLiquid()) {
            Optional<CurdlingRecipe> recipeOpt = findRecipeForCatalyst(pLevel, barrel.getLiquidInput(), held);
            if (recipeOpt.isPresent()) {
                CurdlingRecipe recipe = recipeOpt.get();
                int duration = Math.max(1, recipe.getCurdlingTime());

                // 记录凝固剂、产物、取出工具、时间
                ItemStack toolStack = ItemStack.EMPTY;
                if (recipe.getTool().getItems().length > 0) {
                    toolStack = recipe.getTool().getItems()[0].copy();
                }


                barrel.setRenderCatalyst(recipe.isRenderCatalyst());

                barrel.startCurdling(
                        held.copyWithCount(1),
                        recipe.getResultItem(pLevel.registryAccess()).copy(),
                        toolStack,
                        duration,
                        gameTime
                );
                barrel.syncToClient();

                pLevel.setBlock(pPos, pState.setValue(STAGE, STAGE_WAITING), 3);
                pLevel.scheduleTick(pPos, this, duration);
                pLevel.playSound(null, pPos, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1.0F, 1.0F);

                if (!pPlayer.isCreative()) {
                    ItemStack remainder = ItemStack.EMPTY;
                    boolean wasRennet = held.is(ModItems.RENNET_BOTTLE.get());
                    if (held.hasCraftingRemainingItem()) {
                        remainder = held.getCraftingRemainingItem().copy();
                    }

                    held.shrink(1);

                    if (!remainder.isEmpty()) {
                        giveItem(pPlayer, remainder);
                    } else if (wasRennet) {
                        giveItem(pPlayer, new ItemStack(Items.GLASS_BOTTLE));
                    }
                }
                return InteractionResult.CONSUME;
            }
        }

        // ================= 3. 空铁桶：取出液体（中断凝固） =================
        if ((stage == STAGE_LIQUID || stage == STAGE_WAITING)
                && held.is(Items.BUCKET)
                && barrel.hasLiquid()) {
            ItemStack liquidReturn = barrel.getLiquidInput().copy();

            barrel.clearAll();
            barrel.syncToClient();

            pLevel.setBlock(pPos, pState.setValue(STAGE, STAGE_EMPTY), 3);
            pLevel.playSound(null, pPos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);

            if (!pPlayer.isCreative()) {
                held.shrink(1);
                giveItem(pPlayer, liquidReturn);
            }
            return InteractionResult.CONSUME;
        }

        // ================= 4. 凝固完成：用配方指定工具取出产物 =================
        if (stage == STAGE_READY) {
            ItemStack requiredTool = barrel.getRequiredTool();
            boolean toolMatches = requiredTool.isEmpty()
                    || requiredTool.getItem() == Items.AIR
                    || held.is(requiredTool.getItem());

            if (!toolMatches) {
                return InteractionResult.PASS;
            }

            ItemStack result = barrel.getOutputItem().copy();
            barrel.clearAll();
            barrel.syncToClient();

            pLevel.setBlock(pPos, pState.setValue(STAGE, STAGE_EMPTY), 3);
            pLevel.playSound(null, pPos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0F, 1.0F);

            if (!pPlayer.isCreative()
                    && !requiredTool.isEmpty()
                    && requiredTool.getItem() != Items.AIR) {
                held.shrink(1);
            }

            giveItem(pPlayer, result);
            return InteractionResult.CONSUME;
        }

        return InteractionResult.PASS;
    }

    private Optional<CurdlingRecipe> findRecipeByInput(Level level, ItemStack stack) {
        SimpleContainer container = new SimpleContainer(stack.copyWithCount(1));
        return level.getRecipeManager().getRecipeFor(ModRecipes.CURDLING_TYPE.get(), container, level);
    }

    private Optional<CurdlingRecipe> findRecipeForCatalyst(Level level, ItemStack liquidInput, ItemStack held) {
        List<CurdlingRecipe> recipes = level.getRecipeManager().getAllRecipesFor(ModRecipes.CURDLING_TYPE.get());
        for (CurdlingRecipe recipe : recipes) {
            if (recipe.getInput().test(liquidInput) && recipe.getCatalyst().test(held)) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    @Override
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pState.getValue(STAGE) != STAGE_WAITING) {
            return;
        }

        BlockEntity be = pLevel.getBlockEntity(pPos);
        if (!(be instanceof BarrelBlockEntity barrel)) {
            return;
        }

        long now = pLevel.getGameTime();
        if (barrel.isCurdled(now)) {
            pLevel.setBlock(pPos, pState.setValue(STAGE, STAGE_READY), 3);
            barrel.syncToClient();
            pLevel.playSound(null, pPos, SoundEvents.COMPOSTER_READY, SoundSource.BLOCKS, 1.0F, 1.0F);
        } else {
            // 防止区块卸载重载后计划刻丢失，每秒兜底检查一次
            pLevel.scheduleTick(pPos, this, 20);
        }
    }

    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pState.getValue(STAGE) == STAGE_WAITING && pRandom.nextInt(5) == 0) {
            double x = pPos.getX() + 0.3D + pRandom.nextDouble() * 0.4D;
            double y = pPos.getY() + 0.85D;
            double z = pPos.getZ() + 0.3D + pRandom.nextDouble() * 0.4D;

            pLevel.addParticle(
                    ParticleTypes.CLOUD,
                    x, y, z,
                    0.0D, 0.015D, 0.0D
            );
        }
    }

    @Override
    public List<ItemStack> getDrops(BlockState pState, LootParams.Builder pParams) {
        List<ItemStack> drops = super.getDrops(pState, pParams);

        BlockEntity be = pParams.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (be instanceof BarrelBlockEntity barrel) {
            int stage = pState.getValue(STAGE);
            if (stage == STAGE_LIQUID || stage == STAGE_WAITING) {
                if (!barrel.getLiquidInput().isEmpty()) {
                    drops.add(barrel.getLiquidInput().copy());
                }
            } else if (stage == STAGE_READY) {
                if (!barrel.getOutputItem().isEmpty()) {
                    drops.add(barrel.getOutputItem().copy());
                }
            }
        }
        return drops;
    }

    private void giveItem(Player player, ItemStack stack) {
        if (stack.isEmpty()) {
            return;
        }
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }
}