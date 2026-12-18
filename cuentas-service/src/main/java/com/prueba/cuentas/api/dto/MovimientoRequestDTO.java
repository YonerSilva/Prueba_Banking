package com.prueba.cuentas.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import com.prueba.cuentas.domain.model.TipoMovimiento;

/**
 * Valida los datos para registrar o actualizar movimientos.
 *
 * @author Yoner Silva
 */
public record MovimientoRequestDTO(
    @NotNull Long numeroCuenta, 
    @NotNull TipoMovimiento tipoMovimiento,
    @NotNull BigDecimal valor,
    @NotNull @NotBlank String usuario
) {}
