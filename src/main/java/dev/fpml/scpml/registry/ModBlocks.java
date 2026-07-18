package dev.fpml.scpml.registry;

import dev.fpml.scpml.ScpMod;
import dev.fpml.scpml.block.PillBottleBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ScpMod.MODID);

    public static final DeferredBlock<PillBottleBlock> PILL_BOTTLE_BLOCK = BLOCKS.register("scp_500_pill_bottle",
        () -> new PillBottleBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.WOOD)
            .strength(0.5f)
            .noOcclusion()));
}
