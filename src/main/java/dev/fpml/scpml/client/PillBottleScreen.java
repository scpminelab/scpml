package dev.fpml.scpml.client;

import dev.fpml.scpml.menu.PillBottleMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class PillBottleScreen extends AbstractContainerScreen<PillBottleMenu> {
    // Reusing vanilla's hopper GUI texture as a placeholder — its 5-slot
    // single row layout happens to match what we need
    private static final ResourceLocation TEXTURE =
        ResourceLocation.withDefaultNamespace("textures/gui/container/generic_54.png");

    public PillBottleScreen(PillBottleMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 168;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int rows = 3;
        graphics.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, rows * 18 + 17);
        graphics.blit(TEXTURE, this.leftPos, this.topPos + rows * 18 + 17, 0, 126, this.imageWidth, 96);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
