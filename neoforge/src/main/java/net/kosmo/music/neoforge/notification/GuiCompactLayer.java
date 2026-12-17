package net.kosmo.music.neoforge.notification;

import net.kosmo.music.notification.CompactNotification;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
//? if >=1.21.6 {
import net.neoforged.neoforge.client.gui.HudLayer;
//? } else {
/*import net.minecraft.client.gui.LayeredDraw;
*///? }
//? if <26.4 {
/*import net.minecraft.client.DeltaTracker;
*///? }
import org.jetbrains.annotations.NotNull;

//~ if >=1.21.6 'LayeredDraw.Layer' -> 'GuiLayer'
//~ if >=26.4 'GuiLayer' -> 'HudLayer'
public class GuiCompactLayer implements HudLayer {
	private static GuiCompactLayer INSTANCE;

	private Component message;
	private int time;

	public GuiCompactLayer() {
		INSTANCE = this;
	}

	public static GuiCompactLayer getInstance() {
		return INSTANCE;
	}

	public void setNotification(Component message, int time) {
		this.message = message;
		this.time = time;
	}

	public void tick() {
		if (this.time > 0) {
			this.time--;
			if (this.time == 0) {
				this.message = null;
			}
		}
	}

	@Override
	public void render(@NotNull GuiGraphicsExtractor graphics/*? if >=26.4 {*//*?} else {*//*, @NotNull DeltaTracker deltaTracker*//*?}*/) {
		CompactNotification.render(graphics, /*? if >=26.4 {*/graphics.deltaTracker()/*?} else {*//*deltaTracker*//*?}*/, this.message, this.time);
	}
}
