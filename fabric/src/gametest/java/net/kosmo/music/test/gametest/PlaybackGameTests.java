package net.kosmo.music.test.gametest;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.kosmo.music.gui.nouveau.JukeboxScreenNouveau;
import net.minecraft.client.gui.screens.Screen;

@SuppressWarnings("UnstableApiUsage")
final class PlaybackGameTests {
	static void testJukeboxScreen(ClientGameTestContext context, Class<? extends Screen> screen) {
		context.clickScreenButton("gui.musicnotification.jukebox.menu");
		context.waitForScreen(JukeboxScreenNouveau.class);

		context.getInput().pressKey(InputConstants.KEY_ESCAPE);
		context.waitForScreen(screen);
	}
}
