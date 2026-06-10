package com.cajero.ui;

import com.cajero.controller.*;
import com.cajero.model.Cuenta;
import com.cajero.service.*;
import com.cajero.ui.panel.*;
import org.jdbi.v3.core.Jdbi;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel panelPadre;

    private final LoginPanel loginPanel;
    private final MenuPanel menuPanel;
    private final RetiroPanel retiroPanel;
    private final DepositoPanel depositoPanel;
    private final TransferenciaPanel transferenciaPanel;
    private final HistorialPanel historialPanel;
    private final CambioPinPanel cambioPinPanel;

    private Cuenta cuentaActual;
    private final MenuController menuController;

    public MainFrame(Jdbi jdbi) {
        setTitle("Cajero Automático");
        setSize(600, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        CuentaService cuentaService = new CuentaService(jdbi);
        TransaccionService transaccionService = new TransaccionService(jdbi, cuentaService);
        AuthService authService = new AuthService(cuentaService);

        LoginController loginController = new LoginController(authService);
        menuController = new MenuController(cuentaService);
        RetiroController retiroController = new RetiroController(transaccionService);
        DepositoController depositoController = new DepositoController(transaccionService);
        TransferenciaController transferenciaController = new TransferenciaController(transaccionService);
        HistorialController historialController = new HistorialController(transaccionService);
        CambioPinController cambioPinController = new CambioPinController(cuentaService);

        cardLayout = new CardLayout();
        panelPadre = new JPanel(cardLayout);

        loginPanel = new LoginPanel(this, loginController);
        menuPanel = new MenuPanel(this, menuController);
        retiroPanel = new RetiroPanel(this, retiroController);
        depositoPanel = new DepositoPanel(this, depositoController);
        transferenciaPanel = new TransferenciaPanel(this, transferenciaController);
        historialPanel = new HistorialPanel(this, historialController);
        cambioPinPanel = new CambioPinPanel(this, cambioPinController);

        panelPadre.add(loginPanel, "login");
        panelPadre.add(menuPanel, "menu");
        panelPadre.add(retiroPanel, "retiro");
        panelPadre.add(depositoPanel, "deposito");
        panelPadre.add(transferenciaPanel, "transferencia");
        panelPadre.add(historialPanel, "historial");
        panelPadre.add(cambioPinPanel, "cambioPin");

        add(panelPadre);
        cardLayout.show(panelPadre, "login");
    }

    public void mostrarPanel(String nombre, boolean animar) {
        cardLayout.show(panelPadre, nombre);
        configurarPanel(nombre);
    }

    private void configurarPanel(String nombre) {
        if (cuentaActual == null) return;

        switch (nombre) {
            case "login" -> loginPanel.reset();
            case "menu" -> menuPanel.actualizarSaldo();
            case "retiro" -> retiroPanel.setCuenta(cuentaActual);
            case "deposito" -> depositoPanel.setCuenta(cuentaActual);
            case "transferencia" -> transferenciaPanel.setCuenta(cuentaActual);
            case "historial" -> historialPanel.setCuenta(cuentaActual);
            case "cambioPin" -> cambioPinPanel.setCuenta(cuentaActual);
        }
    }

    public void setCuentaActual(Cuenta cuenta) {
        this.cuentaActual = cuenta;
        menuController.setCuenta(cuenta);
        menuPanel.actualizarSaldo();
    }

    public void actualizarSaldoMenu() {
        menuPanel.actualizarSaldo();
    }
}
