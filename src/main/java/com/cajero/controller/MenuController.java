package com.cajero.controller;

import com.cajero.model.Cuenta;
import com.cajero.service.CuentaService;

public class MenuController {

    private final CuentaService cuentaService;
    private Cuenta cuenta;

    public MenuController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public String getTitular() {
        return cuenta.getTitular();
    }

    public String getTarjetaOculta() {
        return cuenta.getTarjetaOculta();
    }

    public String getSaldoFormateado() {
        return String.format("$%.2f", cuenta.getSaldo());
    }

    public void refrescarSaldo() {
        cuenta = cuentaService.buscarPorId(cuenta.getId());
    }
}
