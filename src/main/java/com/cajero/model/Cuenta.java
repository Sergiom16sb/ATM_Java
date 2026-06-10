package com.cajero.model;

public class Cuenta {

    private Long id;
    private String titular;
    private String tarjeta;
    private String pinHash;
    private Double saldo;

    public Cuenta() {}

    public Cuenta(String titular, String tarjeta, Double saldo) {
        this.titular = titular;
        this.tarjeta = tarjeta;
        this.saldo = saldo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public String getTarjeta() { return tarjeta; }
    public void setTarjeta(String tarjeta) { this.tarjeta = tarjeta; }

    public String getPinHash() { return pinHash; }
    public void setPinHash(String pinHash) { this.pinHash = pinHash; }

    public Double getSaldo() { return saldo; }
    public void setSaldo(Double saldo) { this.saldo = saldo; }

    public String getTarjetaOculta() {
        return "**** **** **** " + tarjeta;
    }
}
