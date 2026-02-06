package com.devsenior.andresh.domain.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.devsenior.andresh.domain.exceptions.SaldoInsuficienteException;
import com.devsenior.andresh.domain.models.Cuenta;

public class CajeroService {

    private static final Logger LOG = LoggerFactory.getLogger(CajeroService.class);

    public void retirarDinero(Cuenta cuenta, double monto) throws SaldoInsuficienteException {
        LOG.info("Iniciando solicitud de retiro por: ${}", monto);

        if ( monto > cuenta.getSaldo()) {
            LOG.warn("[REGLA DE NEGOCIO VIOLADA] Fondos insuficientes en cuenta: {}", cuenta.getNumeroCuenta());
            throw new SaldoInsuficienteException(monto, cuenta.getSaldo());
        }

        double nuevoSaldo = cuenta.getSaldo() - monto;
        cuenta.setSaldo(nuevoSaldo);
        LOG.info("RETIRO EXITOSO. Titular: {}. Nuevo saldo: ${}", cuenta.getTitular(), cuenta.getSaldo());
    }

    // Screaming Architecture
}
