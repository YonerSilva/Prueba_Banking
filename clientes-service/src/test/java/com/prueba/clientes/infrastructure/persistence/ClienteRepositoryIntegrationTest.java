package com.prueba.clientes.infrastructure.persistence;

import static org.junit.jupiter.api.Assertions.*;

import com.prueba.clientes.domain.model.ClienteEntity;
import com.prueba.clientes.domain.port.ClienteRepository;
import com.prueba.clientes.infrastructure.persistence.ClienteRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

/**
 * Verifica la persistencia JPA de clientes.
 *
 * @author Yoner Silva
 */
@DataJpaTest(properties = { 
	"spring.jpa.hibernate.ddl-auto=create-drop",
	"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect" 
})
@Import(ClienteRepositoryAdapter.class)
class ClienteRepositoryIntegrationTest {
	@Autowired
	ClienteRepository clienteRepository;
	
	@Autowired
	TestEntityManager entityManager;
	
	/*
	 * Valida la persistencia de un cliente en la base de datos, creando, buscandolo por su ID asignado y 
	 * listando. 
	 */
	@Test
	void crearClienteValidarPersistencia() {
		ClienteEntity cliente = crearCliente("Marianela Montalvo", "1008882618");
		clienteRepository.guardar(cliente);
		
		assertTrue(clienteRepository.buscarPorId(cliente.getId()).isPresent());
		assertTrue(clienteRepository.listar().size() > 0);
	}

	/*
	 * Valida la excepción lanzada por JPA al crear dos clientes con la misma IDENTIFIACION (UK).
	 */
	@Test
	void noPermiteCrearClientesIgualIdentificacion() {
		clienteRepository.guardar(crearCliente("Marianela Montalvo", "1008882618"));
		entityManager.flush();

		ClienteEntity duplicado = crearCliente("Juan Osorio", "1008882618");

		assertThrows(DataIntegrityViolationException.class, () -> {
			clienteRepository.guardar(duplicado);
			entityManager.flush();
		});
	}

	private ClienteEntity crearCliente(String nombre, String identificacion) {
		ClienteEntity cliente = new ClienteEntity();
		cliente.setNombre(nombre);
		cliente.setGenero("F");
		cliente.setEdad(25);
		cliente.setIdentificacion(identificacion);
		cliente.setDireccion("Amazonas y NNUU");
		cliente.setTelefono("097548965");
		cliente.setContrasena("5678");
		cliente.setEstado(true);
		cliente.setCreatedBy("Yoner Silva");
		return cliente;
	}
}
