package com.prueba.clientes.infrastructure.persistence;

import com.prueba.clientes.domain.model.ClienteEntity;
import com.prueba.clientes.domain.port.ClienteRepository;
import java.util.*;
import org.springframework.stereotype.Repository;

/**
 * Adapta el repositorio JPA al puerto de clientes.
 *
 * @author Yoner Silva
 */
@Repository
public class ClienteRepositoryAdapter implements ClienteRepository {
	private final SpringDataClienteRepository springClienteRepository;

	public ClienteRepositoryAdapter(SpringDataClienteRepository springClienteRepository) {
		this.springClienteRepository = springClienteRepository;
	}

	public ClienteEntity guardar(ClienteEntity cliente) {
		return springClienteRepository.save(cliente);
	}

	public Optional<ClienteEntity> buscarPorId(Long id) {
		return springClienteRepository.findById(id);
	}

	public List<ClienteEntity> listar() {
		return springClienteRepository.findAll();
	}

	public void eliminar(ClienteEntity cliente) {
		springClienteRepository.delete(cliente);
	}
}