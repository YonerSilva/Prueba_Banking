package com.prueba.clientes.infrastructure.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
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
	public Jackson2JsonMessageConverter jsonMessageConverter() {
		Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();

		DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
		typeMapper.setTrustedPackages("com.prueba.clientes.domain.model", "java.util", "java.lang");

		converter.setJavaTypeMapper(typeMapper);
		return converter;
	}

	@Bean
	public TopicExchange clientesExchange() {
		return new TopicExchange("clientes.events");
	}

	@Bean
	public Queue clientesQueue() {
		return QueueBuilder.durable("cuentas.clientes").build();
	}

	@Bean
	public Binding clientesBinding(Queue clientesQueue, TopicExchange clientesExchange) {
		return BindingBuilder.bind(clientesQueue).to(clientesExchange).with("");
	}
}
