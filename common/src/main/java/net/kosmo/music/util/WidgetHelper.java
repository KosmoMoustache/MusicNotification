package net.kosmo.music.util;

import net.minecraft.client.gui.components.AbstractWidget;

public final class WidgetHelper {
	private WidgetHelper() {
	}

	public static void setVisible(AbstractWidget widget, boolean visible) {
		//? if >=26.4 {
		widget.setVisible(visible);
		//? } else {
		/*widget.visible = visible;
		*///? }
	}
}
