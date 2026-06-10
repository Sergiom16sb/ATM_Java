package com.cajero.ui.component;

import javax.swing.*;
import java.awt.*;

public class Fuente {

    private static final Font BASE = UIManager.getFont("defaultFont");

    public static Font bold(int size) {
        return BASE.deriveFont(Font.BOLD, size);
    }

    public static Font plain(int size) {
        return BASE.deriveFont(Font.PLAIN, size);
    }
}
