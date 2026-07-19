package dev.fpml.scpml.registry;

import dev.fpml.scpml.ScpMod;
import dev.fpml.scpml.item.Scp500Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import dev.fpml.scpml.item.PillBottleItem;
import net.minecraft.world.item.BlockItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems(ScpMod.MODID);

    public static final DeferredItem<Item> SCP_500 = ITEMS.register("scp_500",
        () -> new Scp500Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                .nutrition(4)
                .saturationModifier(0.3f)
                .alwaysEdible()
                .build())
            .stacksTo(1)));

    public static final DeferredItem<Item> SCP_500_PILL_BOTTLE = ITEMS.register("scp_500_pill_bottle",
        () -> new PillBottleItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.EXAMPLE_BLOCK);

}
