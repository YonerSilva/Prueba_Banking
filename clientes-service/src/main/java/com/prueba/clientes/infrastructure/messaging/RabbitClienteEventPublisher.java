package com.prueba.clientes.infrastructure.messaging;

import com.prueba.clientes.domain.model.ClienteEvent;
import com.prueba.clientes.domain.port.ClienteEventPublisher;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * Publica eventos de cliente en RabbitMQ.
 *
 * @author Yoner Silva
 */
@Component
public class RabbitClienteEventPublisher implements ClienteEventPublisher {
	private final RabbitTemplate rabbitTemplate;

	public RabbitClienteEventPublisher(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

	public void publicar(ClienteEvent evento) {
		rabbitTemplate.convertAndSend("clientes.events", "", evento);
	}
}