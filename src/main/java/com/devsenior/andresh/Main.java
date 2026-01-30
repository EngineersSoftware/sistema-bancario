package com.devsenior.andresh;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.devsenior.andresh.domain.exceptions.DatabaseTimeoutException;
import com.devsenior.andresh.domain.exceptions.SaldoInsuficienteException;
import com.devsenior.andresh.domain.models.Cuenta;
import com.devsenior.andresh.domain.services.CajeroService;

public class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        LOG.info("Iniciando sistema bancario...");
        var miCuenta = new Cuenta("123-456", 500.00, "Juan Manuel");
        CajeroService cajero = new CajeroService();

        try {
            cajero.retirarDinero(miCuenta, 100.00);
            cajero.retirarDinero(miCuenta, 1000.00);
        } catch (SaldoInsuficienteException e) {
            LOG.warn("[ALERTA] El usuario intento retirar mucho dinero", e.getMessage());
        } catch (DatabaseTimeoutException e) {
            LOG.error("[EMERGENCIA] La base de datos no responde: {}", e.getMessage());
        } catch (Exception e) {
            LOG.error("[ERROR INESPERADO] Se ha producido un error inesperado: {}", e.getMessage());
        }
        
        LOG.info("Saldo final en la cuenta: ${}", miCuenta.getSaldo());
        LOG.info("Sistema bancario finalizado.");
    }
}