package com.prueba.cuentas.infrastructure.messaging;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.*;

/**
 * Configura el intercambio y la conversión de mensajes RabbitMQ.
 *
 * @author Yoner Silva
 */
@Configuration
public class RabbitMessagingConfiguration {
	@Bean
	Jackson2JsonMessageConverter jsonMessageConverter() {
		return new Jackson2JsonMessageConverter();
	}

	@Bean
	TopicExchange clientesExchange() {
		return new TopicExchange("clientes.events");
	}

	@Bean
	Queue clientesQueue() {
		return QueueBuilder.durable("cuentas.clientes").build();
	}

	@Bean
	Binding clientesBinding(Queue clientesQueue, TopicExchange clientesExchange) {
		return BindingBuilder.bind(clientesQueue).to(clientesExchange).with("");
	}
}