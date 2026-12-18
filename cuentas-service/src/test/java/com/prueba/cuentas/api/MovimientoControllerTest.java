package com.prueba.cuentas.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import com.prueba.cuentas.api.dto.MovimientoRequestDTO;
import com.prueba.cuentas.application.MovimientoServiceImpl;
import com.prueba.cuentas.domain.model.MovimientoEntity;
import com.prueba.cuentas.domain.model.TipoMovimiento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

/** Verifica los métodos del controlador REST de movimientos. 
 * 
 * @author Yoner Silva
 * */
class MovimientoControllerTest {
	@Mock
	private MovimientoServiceImpl service;
	private MovimientoController controller;
	
	private final Long numeroCuenta = 585545L;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		controller = new MovimientoController(service);
	}

	@Test
	void registrarDevuelveMovimiento() {
		when(service.registrar(numeroCuenta, TipoMovimiento.DEPOSITO, new BigDecimal("50000"), "Yoner Silva")).thenReturn(movimiento(TipoMovimiento.DEPOSITO));
		assertEquals(1L, controller.registrar(request()).id());
	}

	@Test
	void listarDevuelveMovimientos() {
		when(service.listar()).thenReturn(List.of(movimiento(TipoMovimiento.DEPOSITO)));
		assertEquals(1L, controller.listar().get(0).id());
	}

	@Test
	void obtenerDevuelveMovimiento() {
		when(service.obtener(1L)).thenReturn(movimiento(TipoMovimiento.DEPOSITO));
		assertEquals(numeroCuenta, controller.obtener(1L).numeroCuenta());
	}

	@Test
	void actualizarDevuelveMovimiento() {
		when(service.actualizar(eq(1L), eq(numeroCuenta), eq(TipoMovimiento.DEPOSITO), any(BigDecimal.class), eq("Yoner Silva")))
				.thenReturn(movimiento(TipoMovimiento.DEPOSITO));
		assertEquals(new BigDecimal("150000"), controller.actualizar(1L, request()).saldo());
	}

	private MovimientoRequestDTO request() {
		return new MovimientoRequestDTO(numeroCuenta, TipoMovimiento.DEPOSITO, new BigDecimal("50000"), "Yoner Silva");
	}

	private MovimientoEntity movimiento(TipoMovimiento tipoMovimiento) {
		MovimientoEntity movimiento = new MovimientoEntity();
		movimiento.setId(1L);
		movimiento.setFecha(LocalDateTime.of(2026, 1, 1, 12, 0));
		movimiento.setTipoMovimiento(tipoMovimiento);
		movimiento.setValor(new BigDecimal("50000"));
		movimiento.setSaldo(new BigDecimal("150000"));
		movimiento.setNumeroCuenta(numeroCuenta);
		return movimiento;
	}
}
