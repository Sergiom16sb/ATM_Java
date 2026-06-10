package com.cajero.ui.panel;

import com.cajero.controller.CambioPinController;
import com.cajero.model.Cuenta;
import com.cajero.ui.component.PanelAnimator;
import com.cajero.ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CambioPinPanel extends JPanel {

    private final MainFrame marcoPrincipal;
    private final CambioPinController cambioPinController;
    private final PanelAnimator animator;
    private Cuenta cuenta;
    private JPasswordField txtPinActual;
    private JPasswordField txtPinNuevo;
    private JPasswordField txtPinConfirmar;
    private JLabel lblMensaje;

    public CambioPinPanel(MainFrame marcoPrincipal, CambioPinController cambioPinController) {
        this.marcoPrincipal = marcoPrincipal;
        this.cambioPinController = cambioPinController;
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
        JLabel lblTitulo = new JLabel("CAMBIAR PIN");
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0, 153, 153));
        lblTitulo.setBounds(50, 20, 400, 30);
        add(lblTitulo);

        JLabel lblPinActual = new JLabel("PIN actual:");
        lblPinActual.setFont(new Font("Times New Roman", Font.BOLD, 16));
        lblPinActual.setBounds(100, 90, 120, 25);
        add(lblPinActual);

        txtPinActual = new JPasswordField();
        txtPinActual.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtPinActual.setBounds(230, 90, 180, 30);
        txtPinActual.setHorizontalAlignment(JTextField.CENTER);
        add(txtPinActual);

        JLabel lblPinNuevo = new JLabel("PIN nuevo:");
        lblPinNuevo.setFont(new Font("Times New Roman", Font.BOLD, 16));
        lblPinNuevo.setBounds(100, 150, 120, 25);
        add(lblPinNuevo);

        txtPinNuevo = new JPasswordField();
        txtPinNuevo.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtPinNuevo.setBounds(230, 150, 180, 30);
        txtPinNuevo.setHorizontalAlignment(JTextField.CENTER);
        add(txtPinNuevo);

        JLabel lblConfirmar = new JLabel("Confirmar PIN:");
        lblConfirmar.setFont(new Font("Times New Roman", Font.BOLD, 16));
        lblConfirmar.setBounds(100, 210, 120, 25);
        add(lblConfirmar);

        txtPinConfirmar = new JPasswordField();
        txtPinConfirmar.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtPinConfirmar.setBounds(230, 210, 180, 30);
        txtPinConfirmar.setHorizontalAlignment(JTextField.CENTER);
        add(txtPinConfirmar);

        JButton btnCambiar = new JButton("CAMBIAR PIN");
        btnCambiar.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnCambiar.setBounds(200, 280, 200, 40);
        btnCambiar.setBackground(new Color(0, 153, 153));
        btnCambiar.setForeground(Color.WHITE);
        btnCambiar.setFocusPainted(false);
        btnCambiar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCambiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarPin();
            }
        });
        add(btnCambiar);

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
        lblMensaje.setBounds(50, 340, 500, 25);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblMensaje);
    }

    private void cambiarPin() {
        String pinActual = new String(txtPinActual.getPassword());
        String pinNuevo = new String(txtPinNuevo.getPassword());
        String pinConfirmar = new String(txtPinConfirmar.getPassword());

        String error = cambioPinController.cambiarPin(cuenta, pinActual, pinNuevo, pinConfirmar);
        if (error != null) {
            lblMensaje.setText(error);
            return;
        }
        JOptionPane.showMessageDialog(this,
                "PIN cambiado exitosamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        volverAlMenu();
    }

    private void volverAlMenu() {
        animator.fadeOut(new Runnable() {
            @Override
            public void run() {
                marcoPrincipal.mostrarPanel("menu", true);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
