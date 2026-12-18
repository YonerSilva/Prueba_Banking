package com.prueba.clientes.domain.port;

import com.prueba.clientes.domain.model.ClienteEntity;
import java.util.*;

/**
 * Define las operaciones de persistencia de clientes.
 *
 * @author Yoner Silva
 */
public interface ClienteRepository {
	ClienteEntity guardar(ClienteEntity cliente);

	Optional<ClienteEntity> buscarPorId(Long id);

	List<ClienteEntity> listar();

	void eliminar(ClienteEntity cliente);
}
