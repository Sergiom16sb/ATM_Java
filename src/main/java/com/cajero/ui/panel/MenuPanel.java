package com.cajero.ui.panel;

import com.cajero.controller.MenuController;
import com.cajero.ui.component.PanelAnimator;
import com.cajero.ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPanel extends JPanel {

    private final MainFrame marcoPrincipal;
    private final MenuController menuController;
    private final PanelAnimator animator;
    private JLabel lblBienvenida;
    private JLabel lblTarjeta;
    private JLabel lblSaldo;

    public MenuPanel(MainFrame marcoPrincipal, MenuController menuController) {
        this.marcoPrincipal = marcoPrincipal;
        this.menuController = menuController;
        this.animator = new PanelAnimator(this, 500);
        setLayout(null);
        setBackground(Color.WHITE);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        lblBienvenida = new JLabel("Bienvenido");
        lblBienvenida.setFont(new Font("Times New Roman", Font.BOLD, 22));
        lblBienvenida.setForeground(new Color(0, 153, 153));
        lblBienvenida.setBounds(30, 20, 400, 30);
        add(lblBienvenida);

        lblTarjeta = new JLabel("");
        lblTarjeta.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblTarjeta.setForeground(Color.GRAY);
        lblTarjeta.setBounds(30, 55, 300, 20);
        add(lblTarjeta);

        lblSaldo = new JLabel("");
        lblSaldo.setFont(new Font("Times New Roman", Font.BOLD, 18));
        lblSaldo.setForeground(new Color(0, 153, 153));
        lblSaldo.setBounds(30, 85, 400, 25);
        add(lblSaldo);

        String[] etiquetas = {"RETIRAR", "DEPOSITAR", "TRANSFERIR", "HISTORIAL", "CAMBIAR PIN", "SALIR"};
        int[] cols = {50, 330};
        int[] filas = {140, 210, 280};
        JButton[] botones = new JButton[6];

        for (int i = 0; i < 6; i++) {
            botones[i] = new JButton(etiquetas[i]);
            botones[i].setFont(new Font("Times New Roman", Font.BOLD, 14));
            botones[i].setBounds(cols[i % 2], filas[i / 2], 260, 50);
            botones[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            botones[i].setBackground(new Color(0, 153, 153));
            botones[i].setForeground(Color.WHITE);
            botones[i].setFocusPainted(false);
            final int index = i;
            botones[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    botonClick(index);
                }
            });
            add(botones[i]);
        }
    }

    private void botonClick(int index) {
        String[] paneles = {"retiro", "deposito", "transferencia", "historial", "cambioPin", "salir"};
        String destino = paneles[index];

        if (destino.equals("salir")) {
            int opcion = JOptionPane.showConfirmDialog(
                    this, "¿Está seguro que desea salir?",
                    "Confirmar salida", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                animator.fadeOut(new Runnable() {
                    @Override
                    public void run() {
                        System.exit(0);
                    }
                });
            }
            return;
        }

        animator.fadeOut(new Runnable() {
            @Override
            public void run() {
                marcoPrincipal.mostrarPanel(destino, true);
            }
        });
    }

    public void actualizarSaldo() {
        menuController.refrescarSaldo();
        lblBienvenida.setText("Bienvenido, " + menuController.getTitular());
        lblTarjeta.setText("Tarjeta: " + menuController.getTarjetaOculta());
        lblSaldo.setText("Saldo disponible: " + menuController.getSaldoFormateado());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
