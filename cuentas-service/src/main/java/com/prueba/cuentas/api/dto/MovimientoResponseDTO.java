package com.prueba.cuentas.api.dto;

import com.prueba.cuentas.domain.model.MovimientoEntity;
import com.prueba.cuentas.domain.model.TipoMovimiento;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Define los datos de movimiento que devuelve la API.
 *
 * @author Yoner Silva
 */
public record MovimientoResponseDTO(
    Long id,
    LocalDateTime fecha,
    TipoMovimiento tipoMovimiento,
    BigDecimal valor,
    BigDecimal saldo,
    Long numeroCuenta
) {
  public static MovimientoResponseDTO desde(MovimientoEntity movimiento) {
    return new MovimientoResponseDTO(
        movimiento.getId(),
        movimiento.getFecha(),
        movimiento.getTipoMovimiento(),
        movimiento.getValor(),
        movimiento.getSaldo(),
        movimiento.getNumeroCuenta()
    );
  }
}
