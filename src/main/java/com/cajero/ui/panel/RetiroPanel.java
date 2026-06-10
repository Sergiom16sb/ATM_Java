package com.cajero.ui.panel;

import com.cajero.controller.RetiroController;
import com.cajero.model.Cuenta;
import com.cajero.ui.component.Fuente;
import com.cajero.ui.component.PanelAnimator;
import com.cajero.ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RetiroPanel extends JPanel {

    private final MainFrame marcoPrincipal;
    private final RetiroController retiroController;
    private final PanelAnimator animator;
    private Cuenta cuenta;
    private JLabel lblSaldo;
    private JLabel lblMensaje;

    public RetiroPanel(MainFrame marcoPrincipal, RetiroController retiroController) {
        this.marcoPrincipal = marcoPrincipal;
        this.retiroController = retiroController;
        this.animator = new PanelAnimator(this, 500);
        setLayout(null);
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
        removeAll();
        inicializarComponentes();
        animator.fadeIn(null);
    }

    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("RETIRO DE DINERO");
        lblTitulo.setFont(Fuente.bold(24));
        lblTitulo.setForeground(new Color(0, 153, 153));
        lblTitulo.setBounds(50, 20, 400, 30);
        add(lblTitulo);

        lblSaldo = new JLabel("Saldo disponible: $" + retiroController.getSaldoDisponible(cuenta));
        lblSaldo.setFont(Fuente.plain(16));
        lblSaldo.setForeground(Color.GRAY);
        lblSaldo.setBounds(50, 60, 300, 20);
        add(lblSaldo);

        Double[] montos = {100.0, 200.0, 500.0, 1000.0};
        int[] cols = {80, 320};
        int[] filas = {110, 180};

        for (int i = 0; i < 4; i++) {
            JButton btn = new JButton("$" + String.format("%.0f", montos[i]));
            btn.setFont(Fuente.bold(16));
            btn.setBounds(cols[i % 2], filas[i / 2], 200, 50);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            final Double monto = montos[i];
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    confirmarRetiro(monto);
                }
            });
            add(btn);
        }

        JButton btnOtro = new JButton("OTRO MONTO");
        btnOtro.setFont(Fuente.bold(14));
        btnOtro.setBounds(160, 260, 200, 40);
        btnOtro.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnOtro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String input = JOptionPane.showInputDialog(RetiroPanel.this,
                        "Ingrese el monto a retirar:", "Otro Monto",
                        JOptionPane.PLAIN_MESSAGE);
                if (input != null && !input.isEmpty()) {
                    try {
                        double monto = Double.parseDouble(input);
                        confirmarRetiro(monto);
                    } catch (NumberFormatException ex) {
                        lblMensaje.setText("Ingrese un monto válido");
                    }
                }
            }
        });
        add(btnOtro);

        JButton btnVolver = new JButton("VOLVER AL MENÚ");
        btnVolver.setFont(Fuente.bold(14));
        btnVolver.setBounds(200, 380, 180, 35);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverAlMenu();
            }
        });
        add(btnVolver);

        lblMensaje = new JLabel("");
        lblMensaje.setFont(Fuente.plain(14));
        lblMensaje.setForeground(Color.RED);
        lblMensaje.setBounds(50, 330, 400, 25);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblMensaje);
    }

    private void confirmarRetiro(Double monto) {
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Confirmar retiro de $" + String.format("%.2f", monto) + "?",
                "Confirmar Retiro", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        String error = retiroController.procesarRetiro(cuenta, monto);
        if (error != null) {
            lblMensaje.setText(error);
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Retiro exitoso.\nMonto: $" + String.format("%.2f", monto)
                        + "\nNuevo saldo: $" + retiroController.getNuevoSaldo(cuenta, monto),
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        volverAlMenu();
    }

    private void volverAlMenu() {
        animator.fadeOut(new Runnable() {
            @Override
            public void run() {
                marcoPrincipal.actualizarSaldoMenu();
                marcoPrincipal.mostrarPanel("menu", true);
            }
        });
    }
}
