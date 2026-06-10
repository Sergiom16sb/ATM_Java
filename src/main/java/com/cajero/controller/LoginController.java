package com.cajero.controller;

import com.cajero.model.Cuenta;
import com.cajero.service.AuthService;

public class LoginController {

    private final AuthService authService;
    private Cuenta cuentaAutenticada;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    public Cuenta autenticar(String tarjeta, String pin) {
        cuentaAutenticada = authService.autenticar(tarjeta, pin);
        return cuentaAutenticada;
    }

    public boolean estaBloqueado() {
        return authService.estaBloqueado();
    }

    public int getIntentosRestantes() {
        return authService.getIntentosRestantes();
    }

    public Cuenta getCuentaAutenticada() {
        return cuentaAutenticada;
    }

    public void reiniciar() {
        authService.reiniciarIntentos();
        cuentaAutenticada = null;
    }
}
