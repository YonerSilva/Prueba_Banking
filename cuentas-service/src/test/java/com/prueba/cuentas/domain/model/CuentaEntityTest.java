package com.prueba.cuentas.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.prueba.cuentas.domain.exception.SaldoNoDisponibleException;
import com.prueba.cuentas.domain.model.CuentaEntity;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/** Verifica las reglas de saldo de la entidad de cuenta. 
 * 
 * @author Yoner Silva
 * */
class CuentaEntityTest {
    @Test
    void aplicaDepositoAlSaldoDisponible() {
        CuentaEntity cuenta = cuenta("100.00");
        cuenta.aplicarMovimiento(new BigDecimal("50.00"));
        assertEquals(new BigDecimal("150.00"), cuenta.getSaldoDisponible());
    }

    @Test
    void rechazaRetiroSuperiorAlSaldoDisponible() {
        CuentaEntity cuenta = cuenta("100.00");
        assertThrows(SaldoNoDisponibleException.class, () -> cuenta.aplicarMovimiento(new BigDecimal("-101.00")));
    }

    private CuentaEntity cuenta(String saldo) {
        CuentaEntity cuenta = new CuentaEntity();
        cuenta.setSaldoDisponible(new BigDecimal(saldo));
        return cuenta;
    }
}
