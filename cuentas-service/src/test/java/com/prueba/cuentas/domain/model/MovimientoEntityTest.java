package com.prueba.cuentas.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.prueba.cuentas.domain.model.MovimientoEntity;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/** Verifica el comportamiento de actualización de la entidad de movimiento. 
 * 
 * @author Yoner Silva
 * */
class MovimientoEntityTest {
    @Test
    void actualizaTipoValorYSaldo() {
        MovimientoEntity movimiento = new MovimientoEntity();
        movimiento.setTipoMovimiento(TipoMovimiento.DEPOSITO);
        movimiento.setValor(new BigDecimal("50.00"));
        movimiento.setSaldo(new BigDecimal("150.00"));

        movimiento.actualizar(TipoMovimiento.RETIRO, new BigDecimal("-20.00"), new BigDecimal("130.00"));

        assertEquals(TipoMovimiento.RETIRO, movimiento.getTipoMovimiento());
        assertEquals(new BigDecimal("-20.00"), movimiento.getValor());
        assertEquals(new BigDecimal("130.00"), movimiento.getSaldo());
    }
}
