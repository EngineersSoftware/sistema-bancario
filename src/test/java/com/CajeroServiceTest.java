package com;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.devsenior.andresh.domain.exceptions.SaldoInsuficienteException;
import com.devsenior.andresh.domain.models.Cuenta;
import com.devsenior.andresh.domain.services.CajeroService;

class CajeroServiceTest {

    // Aislamiento 
    private CajeroService cajeroService;
    private Cuenta cuentaTest;

    // Esta anotacion hace que este metodo se ejecute antes de cada test

    @BeforeEach
    void setUp(){
        cajeroService = new CajeroService();
        cuentaTest = new Cuenta("123456",  500.0, "Andres");
    }

    @Test
    @DisplayName("Deberia descontar el saldo cuando el retiro es exitoso")
    void testRetiroExitoso() {
        
        // Actuar 
        cajeroService.retirarDinero(cuentaTest, 200.0);

        // Assert
        assertEquals(300.0, cuentaTest.getSaldo(), "El saldo deberia ser 300.0 despues del retiro");

    }

    @Test
    @DisplayName("Deberia lanzar SaldoInsuficienteException cuando los fondos son insuficientes")
    void testRetiroSinFondos(){
        assertThrows(SaldoInsuficienteException.class, () -> {
            cajeroService.retirarDinero(cuentaTest, 600.0);
        });
    }

    @Test
    @DisplayName("Deberia dejar el saldo en cero cuando se retira todo el saldo disponible")
    void testRetiroTotal() throws SaldoInsuficienteException {
        cajeroService.retirarDinero(cuentaTest, 500.0);
        assertEquals(0.0, cuentaTest.getSaldo(), "El saldo deberia ser 0.0 despues de retirar todo el monto");
    }
}
