package com.prueba.clientes.domain.port;

import com.prueba.clientes.domain.model.ClienteEvent;

/**
 * Define el puerto para publicar eventos de cliente.
 *
 * @author Yoner Silva
 */
public interface ClienteEventPublisher {
	void publicar(ClienteEvent evento);
}