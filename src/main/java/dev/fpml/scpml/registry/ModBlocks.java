package dev.fpml.scpml.registry;

import dev.fpml.scpml.ScpMod;
import dev.fpml.scpml.block.PillBottleBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ScpMod.MODID);

    public static final DeferredBlock<PillBottleBlock> PILL_BOTTLE_BLOCK = BLOCKS.register("scp_500_pill_bottle",
        () -> new PillBottleBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.WOOD)
            .strength(0.5f)
            .noOcclusion()));

    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.register("example_block",
        () -> new Block(BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .strength(3.0f, 6.0f) // (hardness, blast resistance)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

}
