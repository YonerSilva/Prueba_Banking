package com.prueba.cuentas.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.prueba.cuentas.domain.model.TipoMovimiento;

/**
 * Representa el reporte de movimientos de un cliente.
 *
 * @author Yoner Silva
 */
public record EstadoCuentaReporteDTO(
	String cliente, 
	LocalDate desde, 
	LocalDate hasta, 
	List<CuentaReporte> cuentas
) {
	public record CuentaReporte(
		Long numeroCuenta, String tipoCuenta, BigDecimal saldoInicial,
		BigDecimal saldoDisponible, boolean estado, List<MovimientoReporte> movimientos
	) {}

	public record MovimientoReporte(LocalDateTime fecha, TipoMovimiento tipoMovimiento, BigDecimal valor, BigDecimal saldo) {}
}
