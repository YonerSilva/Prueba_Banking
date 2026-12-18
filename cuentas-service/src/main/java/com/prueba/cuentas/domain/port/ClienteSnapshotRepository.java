package com.prueba.cuentas.domain.port;

import java.util.Optional;

import com.prueba.cuentas.domain.model.ClienteSnapshotEntity;

/**
 * Define el acceso a la proyección local de clientes.
 *
 * @author Yoner Silva
 */
public interface ClienteSnapshotRepository {
	Optional<ClienteSnapshotEntity> buscarPorId(Long id);

	void guardar(ClienteSnapshotEntity clienteSnapshot);

	void eliminar(Long id);
}