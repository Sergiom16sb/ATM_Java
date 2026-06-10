package com.cajero.service;

import com.cajero.config.DatabaseManager;
import com.cajero.model.Cuenta;

public class AuthService {

    private final CuentaService cuentaService;
    private int intentosFallidos;
    private static final int MAX_INTENTOS = 3;

    public AuthService(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
        this.intentosFallidos = 0;
    }

    public Cuenta autenticar(String tarjeta, String pin) {
        if (intentosFallidos >= MAX_INTENTOS) {
            return null;
        }
        Cuenta cuenta = cuentaService.buscarPorTarjeta(tarjeta);
        if (cuenta != null && validarPin(cuenta, pin)) {
            intentosFallidos = 0;
            return cuenta;
        }
        intentosFallidos++;
        return null;
    }

    private boolean validarPin(Cuenta cuenta, String pin) {
        String hash = DatabaseManager.hashPin(pin);
        return hash.equals(cuenta.getPinHash());
    }

    public boolean estaBloqueado() {
        return intentosFallidos >= MAX_INTENTOS;
    }

    public int getIntentosRestantes() {
        return MAX_INTENTOS - intentosFallidos;
    }

    public void reiniciarIntentos() {
        intentosFallidos = 0;
    }
}
