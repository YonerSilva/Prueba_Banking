package com.prueba.cuentas.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import com.prueba.cuentas.api.dto.CuentaRequestDTO;
import com.prueba.cuentas.api.dto.EstadoRequestDTO;
import com.prueba.cuentas.application.CuentaServiceImpl;
import com.prueba.cuentas.domain.model.CuentaEntity;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

/** Verifica los métodos del controlador REST de cuentas. 
 * 
 * @author Yoner Silva
 * */
class CuentaControllerTest {
	@Mock
	private CuentaServiceImpl service;
	private CuentaController controller;
	
	private final Long numeroCuenta = 585545L;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		controller = new CuentaController(service);
	}

	@Test
	void crearDevuelveCuenta() {
		when(service.crear(any(CuentaEntity.class), eq("Yoner Silva"))).thenReturn(cuenta());
		assertEquals(numeroCuenta, controller.crear(request()).numeroCuenta());
	}

	@Test
	void listarDevuelveCuentas() {
		when(service.listar()).thenReturn(List.of(cuenta()));
		assertEquals(numeroCuenta, controller.listar().get(0).numeroCuenta());
	}

	@Test
	void obtenerDevuelveCuenta() {
		when(service.obtener(numeroCuenta)).thenReturn(cuenta());
		assertEquals(1L, controller.obtener(numeroCuenta).clienteId());
	}

	@Test
	void actualizarDevuelveCuenta() {
		when(service.actualizar(eq(numeroCuenta), any(CuentaEntity.class), eq("Yoner Silva"))).thenReturn(cuenta());
		assertEquals(585545L, controller.actualizar(numeroCuenta, request()).numeroCuenta());
	}

	@Test
	void cambiarEstadoDevuelveCuenta() {
		CuentaEntity inactiva = cuenta();
		inactiva.setEstado(false);
		when(service.cambiarEstado(numeroCuenta, false, "Yoner Silva")).thenReturn(inactiva);
		assertFalse(controller.cambiarEstado(numeroCuenta, new EstadoRequestDTO(false, "Yoner Silva")).estado());
	}

	private CuentaRequestDTO request() {
		return new CuentaRequestDTO(numeroCuenta, "Ahorros", new BigDecimal("100000"), true, 1L, "Yoner Silva");
	}

	private CuentaEntity cuenta() {
		CuentaEntity cuenta = new CuentaEntity();
		cuenta.setNumeroCuenta(numeroCuenta);
		cuenta.setTipoCuenta("Corriente");
		cuenta.setSaldoInicial(new BigDecimal("100000"));
		cuenta.setSaldoDisponible(new BigDecimal("100000"));
		cuenta.setEstado(true);
		cuenta.setClienteId(1L);
		return cuenta;
	}
}
