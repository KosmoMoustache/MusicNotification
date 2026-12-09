package net.kosmo.music.test.gametest;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.gui.screens.TitleScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("UnstableApiUsage")
public class ClientGameTest implements FabricClientGameTest {
	public static final Logger LOGGER = LoggerFactory.getLogger("MusicNotification/GameTest");
	private final SoundEventGameTests soundEventGameTests = new SoundEventGameTests(LOGGER);
	private final NotificationGameTests notificationGameTests = new NotificationGameTests(LOGGER);
	private final CommandGameTests commandGameTests = new CommandGameTests(LOGGER);

	@Override
	public void runTest(ClientGameTestContext context) {
		context.waitForScreen(TitleScreen.class);

		Suite suite = new Suite(LOGGER, "jukebox");
		Suite.Test jukeboxScreen = suite.add("Jukebox screen", () -> PlaybackGameTests.testJukeboxScreen(context, TitleScreen.class));
		jukeboxScreen.run();
		suite.result();

		try (TestSingleplayerContext singleplayer = context.worldBuilder().create()) {
			//~ if <=1.21.11 'getConnection()' -> 'getClientWorld()'
			//~ if >1.21.11 <=26.2 'getConnection()' -> 'getClientLevel()'
			singleplayer.getConnection().waitForChunksRender();

			// All entry in musics.json are valid and can be played
			soundEventGameTests.run(context);

			// Notifications
			notificationGameTests.run(context);

			// Command Jukebox Song
			commandGameTests.run(context);
		}
	}

}
