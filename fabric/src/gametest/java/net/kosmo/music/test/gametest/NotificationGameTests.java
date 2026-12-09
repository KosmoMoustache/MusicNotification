package net.kosmo.music.test.gametest;

import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import org.slf4j.Logger;

@SuppressWarnings("UnstableApiUsage")
final class NotificationGameTests {
	private final Logger logger;

	NotificationGameTests(Logger logger) {
		this.logger = logger;
	}

	void run(ClientGameTestContext context) {
		context.waitTick();
		logger.info("Not implemented yet");
	}
}
