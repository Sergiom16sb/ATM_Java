package com.cajero;

import com.cajero.config.DatabaseManager;
import com.cajero.ui.MainFrame;
import com.formdev.flatlaf.FlatIntelliJLaf;
import org.jdbi.v3.core.Jdbi;
import javax.swing.*;

public class CajeroApp {

    public static void main(String[] args) {
        System.setProperty("flatlaf.accentColor", "#009999");
        FlatIntelliJLaf.setup();
        UIManager.put("Component.arc", 10);
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.focusWidth", 1);

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Jdbi jdbi = DatabaseManager.create();
                MainFrame frame = new MainFrame(jdbi);
                frame.setVisible(true);
            }
        });
    }
}
