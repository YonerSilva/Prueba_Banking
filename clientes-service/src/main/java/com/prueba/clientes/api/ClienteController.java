package com.prueba.clientes.api;

import com.prueba.clientes.api.dto.*;
import com.prueba.clientes.application.ClienteServiceImpl;
import com.prueba.clientes.domain.model.ClienteEntity;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Expone los endpoints REST para administrar clientes.
 *
 * @author Yoner Silva
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
	@Autowired
	private ClienteServiceImpl serviceCliente;

	public ClienteController(ClienteServiceImpl service) {
		serviceCliente = service;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ClienteResponseDTO crear(@Valid @RequestBody ClienteRequestDTO request) {
		return ClienteResponseDTO.desde(serviceCliente.crear(toDomain(request), request.usuario()));
	}

	@GetMapping
	public List<ClienteResponseDTO> listar() {
		return serviceCliente.listar().stream().map(ClienteResponseDTO::desde).toList();
	}

	@GetMapping("/{id}")
	public ClienteResponseDTO obtener(@PathVariable Long id) {
		return ClienteResponseDTO.desde(serviceCliente.obtener(id));
	}

	@PutMapping("/{id}")
	public ClienteResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequestDTO request) {
		return ClienteResponseDTO.desde(serviceCliente.actualizar(id, toDomain(request), request.usuario()));
	}

	@PatchMapping("/{id}/estado")
	public ClienteResponseDTO estado(@PathVariable Long id, @Valid @RequestBody EstadoRequestDTO request) {
		return ClienteResponseDTO.desde(serviceCliente.cambiarEstado(id, request.estado(), request.usuario()));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void eliminar(@PathVariable Long id) {
		serviceCliente.eliminar(id);
	}

	private ClienteEntity toDomain(ClienteRequestDTO cliente) {
		ClienteEntity nuevoCliente = new ClienteEntity();
		nuevoCliente.setNombre(cliente.nombre());
		nuevoCliente.setGenero(cliente.genero());
		nuevoCliente.setEdad(cliente.edad());
		nuevoCliente.setIdentificacion(cliente.identificacion());
		nuevoCliente.setDireccion(cliente.direccion());
		nuevoCliente.setTelefono(cliente.telefono());
		nuevoCliente.setContrasena(cliente.contrasena());
		nuevoCliente.setEstado(cliente.estado());
		return nuevoCliente;
	}
}
