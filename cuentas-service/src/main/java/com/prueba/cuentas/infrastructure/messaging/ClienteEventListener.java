package com.prueba.cuentas.infrastructure.messaging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.cuentas.domain.model.ClienteEvent;
import com.prueba.cuentas.domain.model.ClienteSnapshotEntity;
import com.prueba.cuentas.domain.port.ClienteSnapshotRepository;
import java.io.IOException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Consume eventos de cliente y actualiza la proyección local.
 *
 * @author Yoner Silva
 */
@Component
public class ClienteEventListener {

	private final ClienteSnapshotRepository clienteSnapshotRepository;

	public ClienteEventListener(ClienteSnapshotRepository clienteSnapshotRepository) {
		this.clienteSnapshotRepository = clienteSnapshotRepository;
	}

	@RabbitListener(queues = "cuentas.clientes")
	@Transactional
	public void recibir(ClienteEvent evento) {
		Long clienteId = evento.id();
		if ("DELETE".equals(evento.accion())) {
			clienteSnapshotRepository.eliminar(clienteId);
			return;
		}
		ClienteSnapshotEntity clienteSnapshot = new ClienteSnapshotEntity();
		clienteSnapshot.setId(clienteId);
		clienteSnapshot.actualizar(evento.nombre(), evento.estado());
		clienteSnapshotRepository.guardar(clienteSnapshot);
	}
}