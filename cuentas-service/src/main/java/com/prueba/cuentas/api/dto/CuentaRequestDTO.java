package com.prueba.cuentas.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * Valida los datos recibidos para crear o actualizar cuentas.
 *
 * @author Yoner Silva
 */
public record CuentaRequestDTO(
    @NotNull @Positive Long numeroCuenta,
    @NotBlank String tipoCuenta,
    @NotNull @DecimalMin("0.00") BigDecimal saldoInicial,
    boolean estado,
    @NotNull @Positive Long clienteId,
    @NotNull @NotBlank String usuario
) {}