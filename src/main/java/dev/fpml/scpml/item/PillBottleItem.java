package dev.fpml.scpml.item;

import dev.fpml.scpml.menu.PillBottleMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ComponentItemHandler;
import net.minecraft.core.component.DataComponents;
import dev.fpml.scpml.blockentity.PillBottleBlockEntity;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import dev.fpml.scpml.registry.ModBlocks;


public class PillBottleItem extends Item {
    public static final int SLOT_COUNT = 15;

    public PillBottleItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null || !player.isShiftKeyDown()) {
            return InteractionResult.PASS; // not sneaking — fall through to use() and open the GUI
        }

        Level level = context.getLevel();
        BlockPos placePos = context.getClickedPos().relative(context.getClickedFace());

        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        if (!level.getBlockState(placePos).canBeReplaced()) {
            return InteractionResult.FAIL;
        }

        ItemStack stack = context.getItemInHand();
        level.setBlockAndUpdate(placePos, ModBlocks.PILL_BOTTLE_BLOCK.get().defaultBlockState());

        if (level.getBlockEntity(placePos) instanceof PillBottleBlockEntity blockEntity) {
            IItemHandler source = new ComponentItemHandler(stack, DataComponents.CONTAINER, SLOT_COUNT);
            for (int i = 0; i < SLOT_COUNT; i++) {
                blockEntity.itemHandler.setStackInSlot(i, source.getStackInSlot(i));
            }
        }

        stack.shrink(1);
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new SimpleMenuProvider(
                (containerId, playerInventory, p) -> new PillBottleMenu(containerId, playerInventory, stack),
                Component.translatable("item.scpml.scp_500_pill_bottle")
            ));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
