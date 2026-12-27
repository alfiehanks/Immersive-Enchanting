package me.alfie.immersiveenchanting.gui.core;

import me.alfie.alfinolib.gui.ScreenEventListener;
import me.alfie.alfinolib.gui.util.MousePos;

/** {@link ScreenEventListener} with a click method that has the same parameters on every version. */
public interface ClickListener extends ScreenEventListener {

    /** @return true if the click was handled */
    default boolean onClick(MousePos mousePos, int button) {
        return false;
    }
}
