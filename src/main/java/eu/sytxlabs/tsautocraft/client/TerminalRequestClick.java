package eu.sytxlabs.tsautocraft.client;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;

/**
 * Request click in Tom's terminals (implemented by {@code mixin/client/AbstractStorageTerminalScreenMixin}). The loader
 * entry points also call {@link #handle} before any other screen mouse listener: mods like JEI consume Ctrl + click on
 * the ingredient under the mouse before Tom's {@code mouseClicked} runs.
 */
public interface TerminalRequestClick {
	/** Opens {@link CraftRequestScreen} for the craftable item under the mouse; true = click consumed. */
	boolean tsac$requestClick(MouseButtonEvent event);

	static boolean handle(Screen screen, MouseButtonEvent event) {
		return screen instanceof TerminalRequestClick t && t.tsac$requestClick(event);
	}
}
