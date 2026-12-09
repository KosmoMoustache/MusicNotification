//? if >=26.2 {
package net.kosmo.music.gui.nouveau;

import net.kosmo.music.resource.TrackDataManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

import java.util.List;


public class HomeTab extends AbstractJukeboxTab {
	public static final Component TAB_TITLE = Component.translatable("gui.musicnotification.jukebox.home.title");
	HomeTab(Minecraft minecraft, JukeboxScreenNouveau screen, int width, int height) {
		super(minecraft, screen, width, height);
	}

	@Override
	protected List<? extends AbstractJukeboxEntryContainerWidget> buildEntries() {
		return buildTrackEntries(TrackDataManager.getInstance().tracks.values());
	}

	//? if <26.4 {
	/*@Override
	public @NonNull Component getTabTitle() {
		return TAB_TITLE;
	}
	*///? }

	@Override
	public @NonNull Component getTabExtraNarration() {
		return Component.empty();
	}

	@Override
	Component emptyListMessage() {
		return Component.translatable("gui.musicnotification.jukebox.home.empty");
	}

}
//? }
