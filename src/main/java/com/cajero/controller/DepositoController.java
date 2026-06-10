package com.cajero.controller;

import com.cajero.model.Cuenta;
import com.cajero.service.TransaccionService;

public class DepositoController {

    private final TransaccionService transaccionService;

    public DepositoController(TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    public String procesarDeposito(Cuenta cuenta, Double monto) {
        if (monto <= 0) {
            return "El monto debe ser positivo";
        }
        transaccionService.registrarDeposito(cuenta, monto);
        return null;
    }

    public String getNuevoSaldo(Cuenta cuenta, Double monto) {
        return String.format("%.2f", cuenta.getSaldo() + monto);
    }
}
