package net.kosmo.music.test.gametest;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.slf4j.Logger;

import java.util.Objects;

@SuppressWarnings("UnstableApiUsage")
final class CommandGameTests {
	private final Logger logger;

	CommandGameTests(Logger logger) {
		this.logger = logger;
	}

	private static void assertJukeboxSongCommand(Minecraft client, String id, boolean expectedResult) {
		//~ if >=26.0 'ClientCommandManager' -> 'ClientCommands'
		CommandDispatcher<FabricClientCommandSource> dispatcher = ClientCommands.getActiveDispatcher();
		FabricClientCommandSource source = (FabricClientCommandSource) client.getConnection().getSuggestionsProvider();
		try {
			int result = dispatcher.execute("jukeboxsong " + id, source);
			if (!expectedResult) throw new AssertionError("Expected jukeboxsong " + id + " to fail");
			if (result != Command.SINGLE_SUCCESS)
				throw new AssertionError("Unexpected result for jukeboxsong " + id + ": " + result);
		} catch (CommandSyntaxException e) {
			if (expectedResult || !(e.getRawMessage() instanceof Component message)
				|| !(message.getContents() instanceof TranslatableContents translation)
				|| !translation.getKey().equals("commands.jukeboxsong.not_found")
				|| !message.getString().contains(id)) {
				throw new AssertionError("Unexpected error for jukeboxsong " + id, e);
			}
		}
	}

	void run(ClientGameTestContext context) {
		Suite suite = new Suite(logger, "jukebox song commands");
		suite.add("missing song: minecraft:12", () -> context.runOnClient(client -> assertJukeboxSongCommand(client, "minecraft:12", false)));
		suite.add("vanilla song: minecraft:13", () -> context.runOnClient(client -> assertJukeboxSongCommand(client, "minecraft:13", true)));
		suite.add("custom song: custom_disc:aria_math", () -> context.runOnClient(client -> assertJukeboxSongCommand(client, "custom_disc:aria_math", true)));

		suite.run();
		suite.result();
	}
}
