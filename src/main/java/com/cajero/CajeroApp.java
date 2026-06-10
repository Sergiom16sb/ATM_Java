package com.cajero;

import com.cajero.config.DatabaseManager;
import com.cajero.service.CuentaService;
import com.cajero.ui.MainFrame;
import com.formdev.flatlaf.FlatIntelliJLaf;
import org.jdbi.v3.core.Jdbi;
import javax.swing.*;

public class CajeroApp {

    public static void main(String[] args) {
        FlatIntelliJLaf.setup();
        UIManager.put("Component.arc", 10);
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.focusWidth", 1);

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Jdbi jdbi = DatabaseManager.create();
                CuentaService cuentaService = new CuentaService(jdbi);
                MainFrame frame = new MainFrame(jdbi);
                frame.setVisible(true);
            }
        });
    }
}
