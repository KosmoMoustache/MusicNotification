package net.kosmo.music.test.gametest;

import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.kosmo.music.Helper;
import net.kosmo.music.resource.TrackData;
import net.kosmo.music.resource.TrackDataManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.slf4j.Logger;

@SuppressWarnings("UnstableApiUsage")
final class SoundEventGameTests {
	private final Logger logger;

	SoundEventGameTests(Logger logger) {
		this.logger = logger;
	}

	private void testPlayback(ClientGameTestContext context, Identifier id) {
		SimpleSoundInstance sound = context.computeOnClient(client -> createSound(client, id));
		try {
			context.runOnClient(client -> {
				client.getSoundManager().play(sound);
				if (!client.getSoundManager().isActive(sound)) throw new AssertionError("Sound did not start: " + id);
				if (client.getResourceManager().getResource(sound.getSound().getPath()).isEmpty()) {
					throw new AssertionError("Sound event references a missing file: " + sound.getSound().getPath());
				}
			});
			// Playback and channel cleanup are asynchronous, especially for streamed music.
			context.waitTicks(5);
		} finally {
			context.runOnClient(client -> client.getSoundManager().stop(sound));
			context.waitTicks(5);
		}
	}

	private SimpleSoundInstance createSound(Minecraft client, Identifier id) {
		SoundManager soundManager = client.getSoundManager();
		SoundEvent event = Helper.getSoundEvent(soundManager, id);
		if (event == null) throw new AssertionError("Missing sound event: " + id);
		return Helper.forMusic(event);
	}

	public void run(ClientGameTestContext context) {
		Suite suite = new Suite(logger, "soundevent");

		for (TrackData entry : TrackDataManager.getInstance().tracks.values()) {
			Suite.Group group = suite.addGroup(entry.key().toString(), Suite.GroupMode.ALL);

			group.add("sound file: " + entry.key(), () -> context.runOnClient(client -> {
				Identifier path = entry.key().withPrefix("sounds/").withSuffix(".ogg");
				if (client.getResourceManager().getResource(path).isEmpty()) {
					throw new AssertionError("Missing sound file: " + path);
				}
			}));

			entry.customId().ifPresent(id -> group.add("customId playback: " + id, () -> {
				testPlayback(context, id);
			}));
		}

		context.runOnClient(client -> {
			// 1.21.4: Sound engine won't start music at zero volume
			client.options.getSoundSourceOptionInstance(SoundSource.MASTER).set(0.1);
			client.options.getSoundSourceOptionInstance(SoundSource.MUSIC).set(0.1);
		});
		suite.run();
		suite.result();
	}
}
