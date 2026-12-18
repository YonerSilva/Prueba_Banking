package com.prueba.clientes.application;

import com.prueba.clientes.domain.exception.ClienteNoEncontradoException;
import com.prueba.clientes.domain.model.ClienteEntity;
import com.prueba.clientes.domain.model.ClienteEvent;
import com.prueba.clientes.domain.port.ClienteEventPublisher;
import com.prueba.clientes.domain.port.ClienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementa los casos de uso y publica eventos de cliente.
 *
 * @author Yoner Silva
 */
@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {
	private final ClienteRepository clienteRepository;
	private final ClienteEventPublisher clienteEventoPublisher;

	public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteEventPublisher clienteEventPublisher) {
		this.clienteRepository = clienteRepository;
		this.clienteEventoPublisher = clienteEventPublisher;
	}

	public ClienteEntity crear(ClienteEntity cliente, String usuario) {
		cliente.setCreatedBy(usuario);
		ClienteEntity guardado = clienteRepository.guardar(cliente);
		publicar(guardado, ClienteEvent.Accion.UPSERT);
		return guardado;
	}

	@Transactional(readOnly = true)
	public List<ClienteEntity> listar() {
		return clienteRepository.listar();
	}

	@Transactional(readOnly = true)
	public ClienteEntity obtener(Long id) {
		return clienteRepository.buscarPorId(id).orElseThrow(() -> new ClienteNoEncontradoException(id));
	}

	public ClienteEntity actualizar(Long id, ClienteEntity cliente_update, String usuario) {
		ClienteEntity cliente = obtener(id);
		cliente.actualizar(
			cliente_update.getNombre(), cliente_update.getGenero(), cliente_update.getEdad(), 
			cliente_update.getIdentificacion(), cliente_update.getDireccion(), cliente_update.getTelefono(), 
			cliente_update.getContrasena(), cliente_update.isEstado()
		);
		cliente.setUpdatedBy(usuario);
		ClienteEntity clienteGuardado = clienteRepository.guardar(cliente);
		publicar(clienteGuardado, ClienteEvent.Accion.UPSERT);
		return clienteGuardado;
	}

	public ClienteEntity cambiarEstado(Long id, boolean estado, String usuario) {
		ClienteEntity cliente = obtener(id);
		cliente.cambiarEstado(estado);
		cliente.setUpdatedBy(usuario);
		ClienteEntity clienteGuardado = clienteRepository.guardar(cliente);
		publicar(clienteGuardado, ClienteEvent.Accion.UPSERT);
		return clienteGuardado;
	}

	public void eliminar(Long id) {
		ClienteEntity cliente = obtener(id);
		clienteRepository.eliminar(cliente);
		clienteEventoPublisher.publicar(
			new ClienteEvent(id, cliente.getNombre(), false, ClienteEvent.Accion.DELETE)
		);
	}

	private void publicar(ClienteEntity cliente, ClienteEvent.Accion accion) {
		clienteEventoPublisher.publicar(
			new ClienteEvent(cliente.getId(), cliente.getNombre(), cliente.isEstado(), accion)
		);
	}
}
