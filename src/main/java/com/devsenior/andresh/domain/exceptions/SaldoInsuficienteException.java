package com.devsenior.andresh.domain.exceptions;


public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(double monto, double saldo) {
        super(String.format("Intento de retiro de $%.2f fallido. Saldo disponible: $%.2f", monto, saldo));
    }

}
