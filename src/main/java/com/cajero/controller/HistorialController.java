package com.cajero.controller;

import com.cajero.model.Transaccion;
import com.cajero.service.TransaccionService;
import java.util.List;

public class HistorialController {

    private final TransaccionService transaccionService;

    public HistorialController(TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    public String obtenerHistorial(Long cuentaId) {
        List<Transaccion> transacciones = transaccionService.obtenerHistorial(cuentaId);
        if (transacciones.isEmpty()) {
            return "No se realizaron operaciones en esta sesión.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("=== HISTORIAL DE OPERACIONES ===\n\n");
        for (Transaccion t : transacciones) {
            sb.append(t.getDescripcion()).append("\n");
        }
        return sb.toString();
    }
}
