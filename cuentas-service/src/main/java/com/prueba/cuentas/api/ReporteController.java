package com.prueba.cuentas.api;

import com.prueba.cuentas.api.dto.EstadoCuentaReporteDTO;
import com.prueba.cuentas.application.MovimientoServiceImpl;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone los endpoints REST de movimientos y reportes.
 *
 * @author Yoner Silva
 */
@RestController
@RequestMapping("/api/reportes")
public class ReporteController {
	@Autowired
	private MovimientoServiceImpl serviceMovimiento;

	public ReporteController(MovimientoServiceImpl service) {
		this.serviceMovimiento = service;
	}

	@GetMapping
	public EstadoCuentaReporteDTO reporte(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta, 
			@RequestParam Long cliente
	) {
		return serviceMovimiento.reporte(desde, hasta, cliente);
	}
}