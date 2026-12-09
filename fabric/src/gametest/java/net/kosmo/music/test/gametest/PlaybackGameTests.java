package net.kosmo.music.test.gametest;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
//? if >=26.2 {
import net.kosmo.music.gui.nouveau.JukeboxScreenNouveau;
//? } else {
/*import net.kosmo.music.gui.JukeboxScreen;
*///? }
import net.minecraft.client.gui.screens.Screen;

@SuppressWarnings("UnstableApiUsage")
final class PlaybackGameTests {
	static void testJukeboxScreen(ClientGameTestContext context, Class<? extends Screen> screen) {
		context.clickScreenButton("gui.musicnotification.jukebox.menu");
		context.waitForScreen(/*? if >=26.2 {*/JukeboxScreenNouveau.class/*?} else {*//*JukeboxScreen.class*//*?}*/);

		context.getInput().pressKey(InputConstants.KEY_ESCAPE);
		context.waitForScreen(screen);
	}
}
