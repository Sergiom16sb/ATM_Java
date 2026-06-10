package com.cajero.controller;

import com.cajero.model.Cuenta;
import com.cajero.service.TransaccionService;

public class TransferenciaController {

    private final TransaccionService transaccionService;

    public TransferenciaController(TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    public String procesarTransferencia(Cuenta origen, String cuentaDestino, Double monto) {
        if (cuentaDestino == null || cuentaDestino.length() != 16 || !cuentaDestino.matches("\\d+")) {
            return "La cuenta destino debe tener 16 dígitos numéricos";
        }
        if (monto <= 0) {
            return "El monto debe ser positivo";
        }
        if (monto > origen.getSaldo()) {
            return "Saldo insuficiente. Saldo disponible: $" + String.format("%.2f", origen.getSaldo());
        }
        transaccionService.registrarTransferencia(origen, cuentaDestino, monto);
        return null;
    }
}
