//? if >=26.2 {
package net.kosmo.music.gui.nouveau;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;

public class MuteTab extends AbstractJukeboxTab {
	public static final Component TAB_TITLE = Component.translatable("gui.musicnotification.jukebox.mute.title");

	MuteTab(Minecraft minecraft, JukeboxScreenNouveau screen, int width, int height) {
		super(minecraft, screen, width, height);
	}

	@Override
	protected List<? extends AbstractJukeboxEntryContainerWidget> buildEntries() {
		return buildSoundEntries(this.minecraft.getSoundManager().getAvailableSounds());
	}

	@Override
	Component emptyListMessage() {
		return Component.translatable("gui.musicnotification.jukebox.mute.empty");
	}

	//? if <26.4 {
	/*@Override
	public Component getTabTitle() {
		return TAB_TITLE;
	}
	*///? }

	@Override
	public Component getTabExtraNarration() {
		return Component.empty();
	}
}
//? }
