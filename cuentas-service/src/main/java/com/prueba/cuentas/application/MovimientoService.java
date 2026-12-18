package com.prueba.cuentas.application;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.prueba.cuentas.api.dto.EstadoCuentaReporteDTO;
import com.prueba.cuentas.domain.model.MovimientoEntity;
import com.prueba.cuentas.domain.model.TipoMovimiento;

public interface MovimientoService {
	public MovimientoEntity registrar(Long numero, TipoMovimiento tipo, BigDecimal valor, String usuario);
	
	public MovimientoEntity actualizar(Long id, Long numero, TipoMovimiento tipo, BigDecimal valor, String usuario);
	
	public List<MovimientoEntity> listar();
	
	public MovimientoEntity obtener(Long id);
		
	public EstadoCuentaReporteDTO reporte(LocalDate desde, LocalDate hasta, Long clienteId);
}
