package com.cajero.config;

import com.cajero.model.Cuenta;
import com.cajero.model.Transaccion;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.mapper.reflect.BeanMapper;

public class DatabaseManager {

    private static Jdbi jdbi;

    public static Jdbi create() {
        jdbi = Jdbi.create("jdbc:sqlite:cajero_real.db");
        jdbi.registerRowMapper(Cuenta.class, BeanMapper.of(Cuenta.class));
        jdbi.registerRowMapper(Transaccion.class, BeanMapper.of(Transaccion.class));
        crearTablas();
        seedData();
        return jdbi;
    }

    public static Jdbi get() {
        return jdbi;
    }

    private static void crearTablas() {
        jdbi.useHandle(handle -> {
            handle.execute("CREATE TABLE IF NOT EXISTS cuentas (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "titular TEXT NOT NULL," +
                    "tarjeta TEXT NOT NULL UNIQUE," +
                    "pin_hash TEXT NOT NULL," +
                    "saldo REAL NOT NULL DEFAULT 0.0)");

            handle.execute("CREATE TABLE IF NOT EXISTS transacciones (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "tipo TEXT NOT NULL," +
                    "monto REAL NOT NULL," +
                    "fecha TEXT NOT NULL," +
                    "cuenta_id INTEGER NOT NULL," +
                    "cuenta_destino TEXT," +
                    "saldo_posterior REAL NOT NULL)");
        });
    }

    private static void seedData() {
        long count = jdbi.withHandle(handle ->
                handle.createQuery("SELECT COUNT(*) FROM cuentas")
                        .mapTo(Long.class)
                        .findFirst()
                        .orElse(0L));

        if (count > 0) return;

        jdbi.useHandle(handle -> {
            handle.createUpdate("INSERT INTO cuentas (titular, tarjeta, pin_hash, saldo) " +
                    "VALUES (?, ?, ?, ?)")
                    .bind(0, "Carlos Rodriguez")
                    .bind(1, "4821")
                    .bind(2, hashPin("1234"))
                    .bind(3, 15000.0)
                    .execute();

            handle.createUpdate("INSERT INTO cuentas (titular, tarjeta, pin_hash, saldo) " +
                    "VALUES (?, ?, ?, ?)")
                    .bind(0, "Maria Garcia")
                    .bind(1, "9734")
                    .bind(2, hashPin("5678"))
                    .bind(3, 25000.0)
                    .execute();
        });

        System.out.println("Datos de prueba creados: Carlos Rodriguez, Maria Garcia");
    }

    public static String hashPin(String pin) {
        return Integer.toHexString(pin.hashCode());
    }
}
