package com.cajero.ui.panel;

import com.cajero.controller.TransferenciaController;
import com.cajero.model.Cuenta;
import com.cajero.ui.component.PanelAnimator;
import com.cajero.ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TransferenciaPanel extends JPanel {

    private final MainFrame marcoPrincipal;
    private final TransferenciaController transferenciaController;
    private final PanelAnimator animator;
    private Cuenta cuenta;
    private JTextField txtCuenta;
    private JTextField txtMonto;
    private JLabel lblMensaje;

    public TransferenciaPanel(MainFrame marcoPrincipal, TransferenciaController transferenciaController) {
        this.marcoPrincipal = marcoPrincipal;
        this.transferenciaController = transferenciaController;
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
        JLabel lblTitulo = new JLabel("TRANSFERENCIA DE FONDOS");
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0, 153, 153));
        lblTitulo.setBounds(50, 20, 400, 30);
        add(lblTitulo);

        JLabel lblSaldo = new JLabel("Saldo disponible: $" + String.format("%.2f", cuenta.getSaldo()));
        lblSaldo.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        lblSaldo.setForeground(Color.GRAY);
        lblSaldo.setBounds(50, 60, 300, 20);
        add(lblSaldo);

        JLabel lblCuenta = new JLabel("Cuenta destino (16 dígitos):");
        lblCuenta.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblCuenta.setBounds(50, 110, 220, 25);
        add(lblCuenta);

        txtCuenta = new JTextField();
        txtCuenta.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        txtCuenta.setBounds(280, 110, 220, 30);
        txtCuenta.setHorizontalAlignment(JTextField.CENTER);
        add(txtCuenta);

        JLabel lblMonto = new JLabel("Monto a transferir:");
        lblMonto.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblMonto.setBounds(50, 170, 150, 25);
        add(lblMonto);

        txtMonto = new JTextField();
        txtMonto.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        txtMonto.setBounds(210, 170, 180, 30);
        add(txtMonto);

        JButton btnTransferir = new JButton("TRANSFERIR");
        btnTransferir.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnTransferir.setBounds(200, 240, 200, 40);
        btnTransferir.setBackground(new Color(0, 153, 153));
        btnTransferir.setForeground(Color.WHITE);
        btnTransferir.setFocusPainted(false);
        btnTransferir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTransferir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarTransferencia();
            }
        });
        add(btnTransferir);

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
        lblMensaje.setBounds(50, 310, 500, 25);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblMensaje);
    }

    private void realizarTransferencia() {
        String cuentaDestino = txtCuenta.getText().trim();
        try {
            double monto = Double.parseDouble(txtMonto.getText().trim());
            String error = transferenciaController.procesarTransferencia(cuenta, cuentaDestino, monto);
            if (error != null) {
                lblMensaje.setText(error);
                return;
            }
            JOptionPane.showMessageDialog(this,
                    "Transferencia exitosa.\nCuenta destino: " + cuentaDestino
                            + "\nMonto: $" + String.format("%.2f", monto),
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            volverAlMenu();
        } catch (NumberFormatException e) {
            lblMensaje.setText("Ingrese un monto válido");
        }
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
