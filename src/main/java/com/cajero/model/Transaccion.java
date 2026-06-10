package com.cajero.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaccion {

    private Long id;
    private TipoTransaccion tipo;
    private Double monto;
    private String fecha;
    private Long cuentaId;
    private String cuentaDestino;
    private Double saldoPosterior;

    public Transaccion() {}

    public Transaccion(TipoTransaccion tipo, Double monto, Long cuentaId, Double saldoPosterior) {
        this.tipo = tipo;
        this.monto = monto;
        this.cuentaId = cuentaId;
        this.saldoPosterior = saldoPosterior;
        this.fecha = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public Transaccion(TipoTransaccion tipo, Double monto, Long cuentaId, String cuentaDestino, Double saldoPosterior) {
        this(tipo, monto, cuentaId, saldoPosterior);
        this.cuentaDestino = cuentaDestino;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TipoTransaccion getTipo() { return tipo; }
    public void setTipo(TipoTransaccion tipo) { this.tipo = tipo; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public Long getCuentaId() { return cuentaId; }
    public void setCuentaId(Long cuentaId) { this.cuentaId = cuentaId; }

    public String getCuentaDestino() { return cuentaDestino; }
    public void setCuentaDestino(String cuentaDestino) { this.cuentaDestino = cuentaDestino; }

    public Double getSaldoPosterior() { return saldoPosterior; }
    public void setSaldoPosterior(Double saldoPosterior) { this.saldoPosterior = saldoPosterior; }

    public String getDescripcion() {
        String signo = (tipo == TipoTransaccion.RETIRO || tipo == TipoTransaccion.TRANSFERENCIA) ? "-" : "+";
        String base = tipo + " $" + signo + String.format("%.2f", monto) + " | Saldo: $" + String.format("%.2f", saldoPosterior);
        if (tipo == TipoTransaccion.TRANSFERENCIA && cuentaDestino != null) {
            base += " | Cuenta: " + cuentaDestino;
        }
        return base;
    }
}
