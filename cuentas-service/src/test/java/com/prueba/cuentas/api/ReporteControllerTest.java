package com.prueba.cuentas.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.prueba.cuentas.api.dto.EstadoCuentaReporteDTO;
import com.prueba.cuentas.application.MovimientoServiceImpl;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


/** Verifica el método REST de reportes. 
 * 
 * @author Yoner Silva
 * */
class ReporteControllerTest {
	@Mock
	private MovimientoServiceImpl service;
	private ReporteController controller;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		controller = new ReporteController(service);
	}

	@Test
	void reporteDevuelveEstadoDeCuenta() {
		LocalDate desde = LocalDate.parse("2026-01-01");
		LocalDate hasta = LocalDate.parse("2026-01-31");
		EstadoCuentaReporteDTO reporte = new EstadoCuentaReporteDTO("Yoner Silva", desde, hasta, List.of());
		when(service.reporte(desde, hasta, 1L)).thenReturn(reporte);
		assertEquals("Yoner Silva", controller.reporte(desde, hasta, 1L).cliente());
	}
}
