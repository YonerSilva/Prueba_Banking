package com.prueba.cuentas.application;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.prueba.cuentas.domain.model.CuentaEntity;
import com.prueba.cuentas.domain.exception.SaldoNoDisponibleException;
import com.prueba.cuentas.domain.model.ClienteSnapshotEntity;
import com.prueba.cuentas.domain.model.MovimientoEntity;
import com.prueba.cuentas.domain.model.TipoMovimiento;
import com.prueba.cuentas.domain.port.ClienteSnapshotRepository;
import com.prueba.cuentas.domain.port.CuentaRepository;
import com.prueba.cuentas.domain.port.MovimientoRepository;
import com.prueba.cuentas.infrastructure.persistence.CuentaRepositoryAdapter;
import com.prueba.cuentas.infrastructure.persistence.MovimientoRepositoryAdapter;
import com.prueba.cuentas.infrastructure.persistence.ClienteSnapshotRepositoryAdapter;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

/** Verifica la funcionalidad logica y la persistencia de los movimientos 
 * 
 * @author Yoner Silva
 * */
@DataJpaTest(properties = { "spring.jpa.hibernate.ddl-auto=create-drop",
		"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect" })
@Import({ CuentaRepositoryAdapter.class, MovimientoRepositoryAdapter.class, ClienteSnapshotRepositoryAdapter.class,
		MovimientoServiceImpl.class })
class MovimientoServiceImplIntegrationTest {
	@Autowired
	private CuentaRepository cuentaRepository;

	@Autowired
	private MovimientoRepository movimientoRepository;

	@Autowired
	private ClienteSnapshotRepository clienteSnapshotRepository;

	@Autowired
	TestEntityManager entityManager;

	@Autowired
	private MovimientoServiceImpl serviceMovimiento;
	
	private final Long numeroCuenta = 585545L;
	private final Long clientId = 1L;

	/*
	 * Crea un movimiento de tipo deposito, valida el saldo contra el saldo disponible de la cuenta.
	 */
	@Test
	void crearMovimientoDeposito() {
		crearClienteCuenta();

		// Crea el movimiento y valida
		MovimientoEntity movimiento = serviceMovimiento.registrar(numeroCuenta, TipoMovimiento.DEPOSITO,
				new BigDecimal(5000), "Yoner Silva");
		assertTrue(movimientoRepository.buscarPorId(movimiento.getId()).isPresent());
		assertEquals(new BigDecimal("15000.00"), movimiento.getSaldo());
	}

	/*
	 * Crea un movimiento de tipo retiro, valida el saldo contra el saldo disponible de la cuenta.
	 */
	@Test
	void crearMovimientoRetiro() {
		crearClienteCuenta();

		// Crea el movimiento y valida
		MovimientoEntity movimiento = serviceMovimiento.registrar(numeroCuenta, TipoMovimiento.RETIRO,
				new BigDecimal(5000), "Yoner Silva");
		assertTrue(movimientoRepository.buscarPorId(movimiento.getId()).isPresent());
		assertEquals(new BigDecimal("5000.00"), movimiento.getSaldo());
	}

	@Test
	void actualizarMovimientoRecalculaSaldosPosterioresDesdeSaldoInicial() {
		crearClienteCuenta();
		MovimientoEntity primero = serviceMovimiento.registrar(numeroCuenta, TipoMovimiento.DEPOSITO,
				new BigDecimal("5000.00"), "Yoner Silva");
		MovimientoEntity segundo = serviceMovimiento.registrar(numeroCuenta, TipoMovimiento.RETIRO,
				new BigDecimal("2000.00"), "Yoner Silva");

		MovimientoEntity actualizado = serviceMovimiento.actualizar(primero.getId(), numeroCuenta,
				TipoMovimiento.DEPOSITO, new BigDecimal("7000.00"), "Yoner Silva");

		assertEquals(new BigDecimal("17000.00"), actualizado.getSaldo());
		assertEquals(new BigDecimal("15000.00"), movimientoRepository.buscarPorId(segundo.getId()).orElseThrow().getSaldo());
		assertEquals(new BigDecimal("15000.00"), cuentaRepository.buscarPorNumero(numeroCuenta).orElseThrow().getSaldoDisponible());
	}

	/*
	 * Crea un movimiento de tipo retiro, valida que haya una excepcion sobre el saldo no
	 *  disponible de la cuenta.
	 */
	@Test
	void retirarMontoNoDisponible() {
		crearClienteCuenta();
		
		assertThrows(SaldoNoDisponibleException.class, () -> {
			// Crea el movimiento y valida
			MovimientoEntity movimiento = serviceMovimiento.registrar(numeroCuenta, TipoMovimiento.RETIRO,
					new BigDecimal(50000), "Yoner Silva");
		});
	}

	private void crearClienteCuenta() {
		// Crea el cliente y valida
		ClienteSnapshotEntity cliente = new ClienteSnapshotEntity();
		cliente.setId(clientId);
		cliente.setNombre("Yoner Silva");
		cliente.setEstado(true);
		clienteSnapshotRepository.guardar(cliente);
		entityManager.flush();
		assertTrue(clienteSnapshotRepository.buscarPorId(cliente.getId()).isPresent());

		// Crea la cuenta y la valida
		CuentaEntity cuenta = new CuentaEntity();
		cuenta.setNumeroCuenta(numeroCuenta);
		cuenta.setTipoCuenta("Ahorros");
		cuenta.setSaldoInicial(new BigDecimal("10000.00"));
		cuenta.setSaldoDisponible(new BigDecimal("10000.00"));
		cuenta.setEstado(true);
		cuenta.setClienteId(clientId);
		cuenta.setCreatedBy("Yoner Silva");
		cuenta = cuentaRepository.guardar(cuenta);
		entityManager.flush();
		assertTrue(cuentaRepository.buscarPorNumero(cuenta.getNumeroCuenta()).isPresent());
		
		System.out.println("Saldo disponible Cuenta: " + cuenta.getSaldoDisponible().toString());
	}
}
