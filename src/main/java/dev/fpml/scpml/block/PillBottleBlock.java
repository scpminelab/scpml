package dev.fpml.scpml.block;

import com.mojang.serialization.MapCodec;
import dev.fpml.scpml.blockentity.PillBottleBlockEntity;
import dev.fpml.scpml.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class PillBottleBlock extends BaseEntityBlock {
    public static final MapCodec<PillBottleBlock> CODEC = simpleCodec(PillBottleBlock::new);
    private static final VoxelShape SHAPE = Block.box(7, 0, 7, 9, 3.75, 9);

    public PillBottleBlock(Properties props) {
        super(props);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PillBottleBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer
            && level.getBlockEntity(pos) instanceof PillBottleBlockEntity blockEntity) {
            serverPlayer.openMenu(blockEntity);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && !player.isCreative()
            && level.getBlockEntity(pos) instanceof PillBottleBlockEntity blockEntity) {

            List<ItemStack> pills = new ArrayList<>();
            for (int i = 0; i < blockEntity.itemHandler.getSlots(); i++) {
                pills.add(blockEntity.itemHandler.getStackInSlot(i));
            }

            ItemStack droppedBottle = new ItemStack(ModItems.SCP_500_PILL_BOTTLE.get());
            droppedBottle.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(pills));

            popResource(level, pos, droppedBottle);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}
