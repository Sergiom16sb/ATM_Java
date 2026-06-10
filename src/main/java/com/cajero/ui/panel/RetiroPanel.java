package com.cajero.ui.panel;

import com.cajero.controller.RetiroController;
import com.cajero.model.Cuenta;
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
        setBackground(Color.WHITE);
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
        removeAll();
        inicializarComponentes();
        animator.fadeIn(null);
    }

    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("RETIRO DE DINERO");
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0, 153, 153));
        lblTitulo.setBounds(50, 20, 400, 30);
        add(lblTitulo);

        lblSaldo = new JLabel("Saldo disponible: $" + retiroController.getSaldoDisponible(cuenta));
        lblSaldo.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        lblSaldo.setForeground(Color.GRAY);
        lblSaldo.setBounds(50, 60, 300, 20);
        add(lblSaldo);

        Double[] montos = {100.0, 200.0, 500.0, 1000.0};
        int[] cols = {80, 320};
        int[] filas = {110, 180};

        for (int i = 0; i < 4; i++) {
            JButton btn = new JButton("$" + String.format("%.0f", montos[i]));
            btn.setFont(new Font("Times New Roman", Font.BOLD, 16));
            btn.setBounds(cols[i % 2], filas[i / 2], 200, 50);
            btn.setBackground(new Color(0, 153, 153));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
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
        btnOtro.setFont(new Font("Times New Roman", Font.BOLD, 14));
        btnOtro.setBounds(160, 260, 200, 40);
        btnOtro.setBackground(new Color(0, 153, 153));
        btnOtro.setForeground(Color.WHITE);
        btnOtro.setFocusPainted(false);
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
        btnVolver.setFont(new Font("Times New Roman", Font.BOLD, 14));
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
        lblMensaje.setFont(new Font("Times New Roman", Font.PLAIN, 14));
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
