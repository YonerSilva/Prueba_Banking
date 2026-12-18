package com.prueba.cuentas.infrastructure.persistence;

import com.prueba.cuentas.domain.model.ClienteSnapshotEntity;
import com.prueba.cuentas.domain.port.ClienteSnapshotRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

/**
 * Adapta Spring Data al puerto de datos replicados de clientes.
 *
 * @author Yoner Silva
 */
@Repository
public class ClienteSnapshotRepositoryAdapter implements ClienteSnapshotRepository {
	private final SpringDataClienteSnapshotRepository springClienteSnapRepository;

	public ClienteSnapshotRepositoryAdapter(SpringDataClienteSnapshotRepository springClienteSnapRepository) {
		this.springClienteSnapRepository = springClienteSnapRepository;
	}

	public Optional<ClienteSnapshotEntity> buscarPorId(Long id) {		
		return springClienteSnapRepository.findById(id);
	}

	public void guardar(ClienteSnapshotEntity clienteSnapshot) {
		springClienteSnapRepository.findById(clienteSnapshot.getId()).ifPresentOrElse(
			e -> e.actualizar(clienteSnapshot.getNombre(), clienteSnapshot.isEstado()),
			() -> springClienteSnapRepository.save(clienteSnapshot)
		);
	}

	public void eliminar(Long id) {
		springClienteSnapRepository.deleteById(id);
	}
}
