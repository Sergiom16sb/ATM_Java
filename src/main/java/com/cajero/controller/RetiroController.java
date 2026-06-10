package com.cajero.controller;

import com.cajero.model.Cuenta;
import com.cajero.service.TransaccionService;

public class RetiroController {

    private final TransaccionService transaccionService;

    public RetiroController(TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    public String procesarRetiro(Cuenta cuenta, Double monto) {
        if (monto <= 0) {
            return "El monto debe ser positivo";
        }
        if (monto > cuenta.getSaldo()) {
            return "Saldo insuficiente. Saldo disponible: $" + String.format("%.2f", cuenta.getSaldo());
        }
        transaccionService.registrarRetiro(cuenta, monto);
        return null;
    }

    public String getSaldoDisponible(Cuenta cuenta) {
        return String.format("%.2f", cuenta.getSaldo());
    }

    public String getNuevoSaldo(Cuenta cuenta, Double monto) {
        return String.format("%.2f", cuenta.getSaldo() - monto);
    }
}
