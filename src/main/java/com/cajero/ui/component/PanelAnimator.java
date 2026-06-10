package com.cajero.ui.component;

import javax.swing.*;

public class PanelAnimator {

    private final JPanel panel;

    public PanelAnimator(JPanel panel, int duracionMs) {
        this.panel = panel;
    }

    public void fadeIn(Runnable onEnd) {
        panel.repaint();
        if (onEnd != null) onEnd.run();
    }

    public void fadeOut(Runnable onEnd) {
        panel.repaint();
        if (onEnd != null) onEnd.run();
    }

    public float getAlpha() {
        return 1f;
    }
}
