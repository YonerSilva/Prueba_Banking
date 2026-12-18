package com.prueba.clientes.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.prueba.clientes.api.dto.ClienteRequestDTO;
import com.prueba.clientes.application.ClienteServiceImpl;
import com.prueba.clientes.domain.model.ClienteEntity;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.prueba.clientes.api.dto.EstadoRequestDTO;

/** 
 * Verifica los endpoints REST de clientes. 
 * 
 * @author Yoner Silva
 * */
class ClienteControllerTest {

	@Mock
	private ClienteServiceImpl service;
	private ClienteController controller;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		controller = new ClienteController(service);
	}

	@Test
	void crearDevuelveCliente() {
		ClienteEntity cliente = cliente();
		cliente.setId(1L);
		when(service.crear(any(ClienteEntity.class), eq("Yoner Silva"))).thenReturn(cliente);

		assertEquals(1L, controller.crear(request()).id());
	}

	@Test
	void listarDevuelveClientes() {
		when(service.listar()).thenReturn(List.of(cliente()));
		assertEquals("Juan Osorio", controller.listar().get(0).nombre());
	}

	@Test
	void obtenerDevuelveCliente() {
		when(service.obtener(1L)).thenReturn(cliente());
		assertEquals("Juan Osorio", controller.obtener(1L).nombre());
	}

	@Test
	void actualizarDevuelveClienteActualizado() {
		ClienteEntity cliente = cliente();
		cliente.setNombre("Juan");
		when(service.actualizar(eq(1L), any(ClienteEntity.class), eq("Yoner Silva"))).thenReturn(cliente);
		assertEquals("Juan", controller.actualizar(1L, request()).nombre());
	}

	@Test
	void cambiarEstadoDevuelveCliente() {
		ClienteEntity cliente = cliente();
		cliente.setEstado(false);
		when(service.cambiarEstado(1L, false, "Yoner Silva")).thenReturn(cliente);
		assertFalse(controller.estado(1L, new EstadoRequestDTO(false, "Yoner Silva")).estado());
	}

	@Test
	void eliminarDevuelveSinResultado() {
		doNothing().when(service).eliminar(1L);
		controller.eliminar(1L);
		verify(service).eliminar(1L);
	}

	@Test
	void crearPasaDatosAlServicio() {
		ClienteEntity cliente = cliente();
		when(service.crear(any(ClienteEntity.class), eq("Yoner Silva"))).thenReturn(cliente);
		assertTrue(controller.crear(request()).estado());
		verify(service).crear(any(ClienteEntity.class), eq("Yoner Silva"));
	}

	private ClienteRequestDTO request() {
		return new ClienteRequestDTO(
			"Juan Osorio", "M", 25, "1098678987", "13 junio y Equinoccial", 
			"098874587", "1245", true,"Yoner Silva"
		);
	}

	private ClienteEntity cliente() {
		ClienteEntity cliente = new ClienteEntity();
		cliente.setNombre("Juan Osorio");
		cliente.setGenero("M");
		cliente.setEdad(25);
		cliente.setIdentificacion("1098678987");
		cliente.setDireccion("13 junio y Equinoccial");
		cliente.setTelefono("098874587");
		cliente.setContrasena("1245");
		cliente.setEstado(true);
		cliente.setCreatedBy("Yoner Silva");
		cliente.setUpdatedBy("Yoner Silva");
		return cliente;
	}
}
