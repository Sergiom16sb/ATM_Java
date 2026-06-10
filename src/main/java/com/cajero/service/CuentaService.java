package com.cajero.service;

import com.cajero.model.Cuenta;
import org.jdbi.v3.core.Jdbi;

public class CuentaService {

    private final Jdbi jdbi;

    public CuentaService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public Cuenta buscarPorTarjeta(String tarjeta) {
        return jdbi.withHandle(handle ->
                handle.createQuery("SELECT * FROM cuentas WHERE tarjeta = :tarjeta")
                        .bind("tarjeta", tarjeta)
                        .mapTo(Cuenta.class)
                        .findFirst()
                        .orElse(null));
    }

    public Cuenta buscarPorId(Long id) {
        return jdbi.withHandle(handle ->
                handle.createQuery("SELECT * FROM cuentas WHERE id = :id")
                        .bind("id", id)
                        .mapTo(Cuenta.class)
                        .findFirst()
                        .orElse(null));
    }

    public void actualizarSaldo(Cuenta cuenta) {
        jdbi.useHandle(handle ->
                handle.createUpdate("UPDATE cuentas SET saldo = :saldo WHERE id = :id")
                        .bind("saldo", cuenta.getSaldo())
                        .bind("id", cuenta.getId())
                        .execute());
    }

    public void actualizarPin(Long id, String pinHash) {
        jdbi.useHandle(handle ->
                handle.createUpdate("UPDATE cuentas SET pin_hash = :pinHash WHERE id = :id")
                        .bind("pinHash", pinHash)
                        .bind("id", id)
                        .execute());
    }
}
