package com.cajero.ui.panel;

import com.cajero.controller.LoginController;
import com.cajero.model.Cuenta;
import com.cajero.ui.component.PanelAnimator;
import com.cajero.ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPanel extends JPanel {

    private final MainFrame marcoPrincipal;
    private final LoginController loginController;
    private final PanelAnimator animator;
    private JPasswordField txtPin;
    private JLabel lblMensaje;
    private JButton btnIngresar;

    public LoginPanel(MainFrame marcoPrincipal, LoginController loginController) {
        this.marcoPrincipal = marcoPrincipal;
        this.loginController = loginController;
        this.animator = new PanelAnimator(this, 500);
        setLayout(null);
        setBackground(new Color(0, 153, 153));
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("CAJERO AUTOMÁTICO");
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(160, 60, 320, 40);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Ingrese su PIN para acceder");
        lblSubtitulo.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        lblSubtitulo.setForeground(new Color(230, 255, 255));
        lblSubtitulo.setBounds(200, 110, 240, 25);
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblSubtitulo);

        JLabel lblPin = new JLabel("PIN:");
        lblPin.setFont(new Font("Times New Roman", Font.BOLD, 18));
        lblPin.setForeground(Color.WHITE);
        lblPin.setBounds(200, 170, 60, 30);
        add(lblPin);

        txtPin = new JPasswordField();
        txtPin.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtPin.setBounds(260, 170, 180, 30);
        txtPin.setHorizontalAlignment(JTextField.CENTER);
        add(txtPin);

        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnIngresar.setBounds(240, 230, 160, 40);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnIngresar);

        lblMensaje = new JLabel("");
        lblMensaje.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMensaje.setForeground(new Color(255, 200, 200));
        lblMensaje.setBounds(150, 290, 340, 25);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblMensaje);

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ingresar();
            }
        });

        txtPin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ingresar();
            }
        });
    }

    private void ingresar() {
        String pin = new String(txtPin.getPassword());

        if (pin.length() != 4 || !pin.matches("\\d+")) {
            lblMensaje.setText("Ingrese un PIN de 4 dígitos numéricos");
            return;
        }

        Cuenta cuenta = loginController.autenticar("4821", pin);

        if (cuenta != null) {
            marcoPrincipal.setCuentaActual(cuenta);
            animator.fadeOut(new Runnable() {
                @Override
                public void run() {
                    marcoPrincipal.mostrarPanel("menu", true);
                }
            });
        } else {
            if (loginController.estaBloqueado()) {
                lblMensaje.setText("TARJETA BLOQUEADA. Demasiados intentos fallidos.");
                btnIngresar.setEnabled(false);
                Timer timer = new Timer(3000, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        System.exit(0);
                    }
                });
                timer.setRepeats(false);
                timer.start();
            } else {
                lblMensaje.setText("PIN incorrecto. Intentos restantes: "
                        + loginController.getIntentosRestantes());
                txtPin.setText("");
            }
        }
    }

    public void reset() {
        loginController.reiniciar();
        txtPin.setText("");
        lblMensaje.setText("");
        btnIngresar.setEnabled(true);
    }
}
