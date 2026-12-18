package com.prueba.clientes;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;

/**
 * Punto de entrada del microservicio de clientes.
 *
 * @author Yoner Silva
 */
@SpringBootApplication
public class ClientesApplication {
	public static void main(String[] a) {
		SpringApplication.run(ClientesApplication.class, a);
	}
}
