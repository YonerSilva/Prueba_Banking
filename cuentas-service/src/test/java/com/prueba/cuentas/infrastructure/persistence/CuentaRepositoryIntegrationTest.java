package com.prueba.cuentas.infrastructure.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.prueba.cuentas.domain.model.CuentaEntity;
import com.prueba.cuentas.domain.port.CuentaRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

/** Verifica la persistencia relacional de cuentas. 
 * 
 * @author Yoner Silva
 * */
@DataJpaTest(properties = { 
	"spring.jpa.hibernate.ddl-auto=create-drop",
	"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect" 
})
@Import(CuentaRepositoryAdapter.class)
class CuentaRepositoryIntegrationTest {
	@Autowired
	private CuentaRepository cuentaRepository;
	
	@Autowired
	TestEntityManager entityManager;
	
	/*
	 * Valida la persistencia de una cuenta en la base de datos, creando, 
	 * buscandola por su NUMERO_CUENTA asignado, buscandola por CLIENTE y listandola. 
	 */
	@Test
	void crearCuentaValidarPersistencia() {
		Long numeroCuenta = 585545L;
		Long clienteId = 1L;
		CuentaEntity cuenta = crearCuenta(numeroCuenta, clienteId);
		cuentaRepository.guardar(cuenta);

		assertTrue(cuentaRepository.buscarPorNumero(numeroCuenta).isPresent());
		assertEquals(clienteId, cuentaRepository.buscarPorCliente(cuenta.getClienteId()).size());
		assertTrue(cuentaRepository.listar().size() > 0);
	}

	/*
	 * Valida la excepción lanzada por JPA al crear dos cuentas con el mismo NUMERO_CUENTA (UK).
	 */
	@Test
	void noPermiteCrearCuentasIgualNumeroCuenta() {
		cuentaRepository.guardar(crearCuenta(585545L, 1L));
		entityManager.flush();

		CuentaEntity duplicado = crearCuenta(585545L, 1L);

		assertThrows(DataIntegrityViolationException.class, () -> {
			cuentaRepository.guardar(duplicado);
			entityManager.flush();
		});
	}
	
	private CuentaEntity crearCuenta(Long numeroCuenta, Long clienteId) {
		CuentaEntity cuenta = new CuentaEntity();
		cuenta.setNumeroCuenta(numeroCuenta);
		cuenta.setTipoCuenta("Ahorros");
		cuenta.setSaldoInicial(new BigDecimal("100.00"));
		cuenta.setSaldoDisponible(new BigDecimal("100.00"));
		cuenta.setEstado(true);
		cuenta.setClienteId(clienteId);
		cuenta.setCreatedBy("Yoner Silva");
		return cuenta;
	}
}
