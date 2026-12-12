package me.wolfii;

import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

public interface DrawContextFloatDrawTexture {
    default void centered_crosshair$blitSprite(GuiPipeline pipeline, Identifier location, float x, float y, int width, int height) {
    }
}
