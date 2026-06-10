package com.cajero.service;

import com.cajero.model.Cuenta;
import com.cajero.model.TipoTransaccion;
import com.cajero.model.Transaccion;
import org.jdbi.v3.core.Jdbi;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TransaccionService {

    private final Jdbi jdbi;
    private final CuentaService cuentaService;

    public TransaccionService(Jdbi jdbi, CuentaService cuentaService) {
        this.jdbi = jdbi;
        this.cuentaService = cuentaService;
    }

    public void registrarRetiro(Cuenta cuenta, Double monto) {
        cuenta.setSaldo(cuenta.getSaldo() - monto);
        cuentaService.actualizarSaldo(cuenta);
        jdbi.useHandle(handle ->
                handle.createUpdate("INSERT INTO transacciones (tipo, monto, fecha, cuenta_id, saldo_posterior) " +
                                "VALUES (:tipo, :monto, :fecha, :cuentaId, :saldoPosterior)")
                        .bind("tipo", TipoTransaccion.RETIRO.name())
                        .bind("monto", monto)
                        .bind("fecha", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                        .bind("cuentaId", cuenta.getId())
                        .bind("saldoPosterior", cuenta.getSaldo())
                        .execute());
    }

    public void registrarDeposito(Cuenta cuenta, Double monto) {
        cuenta.setSaldo(cuenta.getSaldo() + monto);
        cuentaService.actualizarSaldo(cuenta);
        jdbi.useHandle(handle ->
                handle.createUpdate("INSERT INTO transacciones (tipo, monto, fecha, cuenta_id, saldo_posterior) " +
                                "VALUES (:tipo, :monto, :fecha, :cuentaId, :saldoPosterior)")
                        .bind("tipo", TipoTransaccion.DEPOSITO.name())
                        .bind("monto", monto)
                        .bind("fecha", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                        .bind("cuentaId", cuenta.getId())
                        .bind("saldoPosterior", cuenta.getSaldo())
                        .execute());
    }

    public void registrarTransferencia(Cuenta origen, String cuentaDestino, Double monto) {
        origen.setSaldo(origen.getSaldo() - monto);
        cuentaService.actualizarSaldo(origen);
        jdbi.useHandle(handle ->
                handle.createUpdate("INSERT INTO transacciones (tipo, monto, fecha, cuenta_id, cuenta_destino, saldo_posterior) " +
                                "VALUES (:tipo, :monto, :fecha, :cuentaId, :cuentaDestino, :saldoPosterior)")
                        .bind("tipo", TipoTransaccion.TRANSFERENCIA.name())
                        .bind("monto", monto)
                        .bind("fecha", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                        .bind("cuentaId", origen.getId())
                        .bind("cuentaDestino", cuentaDestino)
                        .bind("saldoPosterior", origen.getSaldo())
                        .execute());
    }

    public List<Transaccion> obtenerHistorial(Long cuentaId) {
        return jdbi.withHandle(handle ->
                handle.createQuery("SELECT * FROM transacciones WHERE cuenta_id = :cuentaId ORDER BY id DESC")
                        .bind("cuentaId", cuentaId)
                        .mapTo(Transaccion.class)
                        .list());
    }
}
