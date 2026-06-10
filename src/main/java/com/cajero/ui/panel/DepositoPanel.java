package com.cajero.ui.panel;

import com.cajero.controller.DepositoController;
import com.cajero.model.Cuenta;
import com.cajero.ui.component.PanelAnimator;
import com.cajero.ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DepositoPanel extends JPanel {

    private final MainFrame marcoPrincipal;
    private final DepositoController depositoController;
    private final PanelAnimator animator;
    private Cuenta cuenta;
    private JTextField txtMonto;
    private JLabel lblMensaje;

    public DepositoPanel(MainFrame marcoPrincipal, DepositoController depositoController) {
        this.marcoPrincipal = marcoPrincipal;
        this.depositoController = depositoController;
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
        JLabel lblTitulo = new JLabel("DEPÓSITO DE DINERO");
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0, 153, 153));
        lblTitulo.setBounds(50, 20, 400, 30);
        add(lblTitulo);

        JLabel lblSaldo = new JLabel("Saldo actual: $" + String.format("%.2f", cuenta.getSaldo()));
        lblSaldo.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        lblSaldo.setForeground(Color.GRAY);
        lblSaldo.setBounds(50, 60, 300, 20);
        add(lblSaldo);

        JLabel lblMonto = new JLabel("Monto a depositar:");
        lblMonto.setFont(new Font("Times New Roman", Font.BOLD, 16));
        lblMonto.setBounds(50, 120, 150, 25);
        add(lblMonto);

        txtMonto = new JTextField();
        txtMonto.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtMonto.setBounds(210, 120, 180, 30);
        add(txtMonto);

        JButton btnDepositar = new JButton("DEPOSITAR");
        btnDepositar.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnDepositar.setBounds(200, 190, 160, 40);
        btnDepositar.setBackground(new Color(0, 153, 153));
        btnDepositar.setForeground(Color.WHITE);
        btnDepositar.setFocusPainted(false);
        btnDepositar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDepositar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarDeposito();
            }
        });
        add(btnDepositar);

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
        lblMensaje.setBounds(50, 260, 400, 25);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblMensaje);
    }

    private void realizarDeposito() {
        try {
            double monto = Double.parseDouble(txtMonto.getText().trim());
            String error = depositoController.procesarDeposito(cuenta, monto);
            if (error != null) {
                lblMensaje.setText(error);
                return;
            }
            JOptionPane.showMessageDialog(this,
                    "Depósito exitoso.\nMonto: $" + String.format("%.2f", monto)
                            + "\nNuevo saldo: $" + depositoController.getNuevoSaldo(cuenta, monto),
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
