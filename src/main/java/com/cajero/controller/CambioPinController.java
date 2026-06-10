package com.cajero.controller;

import com.cajero.config.DatabaseManager;
import com.cajero.model.Cuenta;
import com.cajero.service.CuentaService;

public class CambioPinController {

    private final CuentaService cuentaService;

    public CambioPinController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    public String cambiarPin(Cuenta cuenta, String pinActual, String pinNuevo, String pinConfirmacion) {
        String hashActual = DatabaseManager.hashPin(pinActual);
        if (!hashActual.equals(cuenta.getPinHash())) {
            return "El PIN actual no es correcto";
        }
        if (pinNuevo.length() != 4 || !pinNuevo.matches("\\d+")) {
            return "El nuevo PIN debe tener 4 dígitos numéricos";
        }
        if (!pinNuevo.equals(pinConfirmacion)) {
            return "Los PIN nuevos no coinciden";
        }
        if (pinNuevo.equals(pinActual)) {
            return "El nuevo PIN debe ser diferente al actual";
        }
        cuenta.setPinHash(DatabaseManager.hashPin(pinNuevo));
        cuentaService.actualizarPin(cuenta.getId(), cuenta.getPinHash());
        return null;
    }
}
