package io.github.sprainedspark89.c0._30ify.client.mixin;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;

@Mixin(PlayerTabOverlay.class)
public interface PlayerTabOverlayAccessor {
	@Invoker("extractContents")
	void c030ify$extractContents(GuiGraphicsExtractor graphics, int screenWidth, Scoreboard scoreboard,
			@Nullable Objective displayObjective);
}
