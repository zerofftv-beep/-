package com.nargisa.tacticalbackpacks.client;

import com.nargisa.tacticalbackpacks.TacticalBackpacks;
import com.nargisa.tacticalbackpacks.inventory.BackpackMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class BackpackScreen extends AbstractContainerScreen<BackpackMenu> {
    private static final ResourceLocation[] TEXTURES = new ResourceLocation[] {
            new ResourceLocation(TacticalBackpacks.MOD_ID, "textures/gui/backpack_1.png"),
            new ResourceLocation(TacticalBackpacks.MOD_ID, "textures/gui/backpack_2.png"),
            new ResourceLocation(TacticalBackpacks.MOD_ID, "textures/gui/backpack_3.png"),
            new ResourceLocation(TacticalBackpacks.MOD_ID, "textures/gui/backpack_4.png")
    };

    public BackpackScreen(BackpackMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 114 + menu.getRows() * 18;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        int textureIndex = Math.max(0, Math.min(TEXTURES.length - 1, menu.getRows() - 1));
        guiGraphics.blit(TEXTURES[textureIndex], x, y, 0, 0, this.imageWidth, this.imageHeight);
    }
}
