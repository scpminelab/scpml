package dev.fpml.scpml.registry;

import dev.fpml.scpml.ScpMod;
import dev.fpml.scpml.menu.PillBottleMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
        DeferredRegister.create(Registries.MENU, ScpMod.MODID);

    public static final Supplier<MenuType<PillBottleMenu>> PILL_BOTTLE_MENU =
        MENUS.register("pill_bottle_menu",
            () -> new MenuType<>(PillBottleMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
