package com.prueba.cuentas.api.dto;

import com.prueba.cuentas.domain.model.CuentaEntity;
import java.math.BigDecimal;

/**
 * Define los datos de cuenta que devuelve la API.
 *
 * @author Yoner Silva
 */
public record CuentaResponseDTO(
    Long numeroCuenta,
    String tipoCuenta,
    BigDecimal saldoInicial,
    BigDecimal saldoDisponible,
    boolean estado,
    Long clienteId
) {
  public static CuentaResponseDTO desde(CuentaEntity cuenta) {
    return new CuentaResponseDTO(
        cuenta.getNumeroCuenta(),
        cuenta.getTipoCuenta(),
        cuenta.getSaldoInicial(),
        cuenta.getSaldoDisponible(),
        cuenta.isEstado(),
        cuenta.getClienteId());
  }
}