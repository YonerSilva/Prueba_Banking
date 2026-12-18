package com.prueba.cuentas.infrastructure.persistence;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.prueba.cuentas.domain.model.MovimientoEntity;
import com.prueba.cuentas.domain.model.TipoMovimiento;
import com.prueba.cuentas.domain.port.MovimientoRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

/** Verifica la persistencia y consultas de movimientos con JPA. 
 * 
 * @author Yoner Silva
 * */
@DataJpaTest(properties = { 
	"spring.jpa.hibernate.ddl-auto=create-drop",
	"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect" 
})
@Import({ CuentaRepositoryAdapter.class, MovimientoRepositoryAdapter.class })
class MovimientoRepositoryIntegrationTest {
	@Autowired
	private MovimientoRepository movimientoRepository;

	/*
	 * Valida la persistencia de un movimiento en la base de datos, creando, buscandola por su ID asignado,
	 * listando y buscando por NUMERO_CUENTA y RANGO (desde y hasta). 
	 */
	@Test
	void persisteYConsultaMovimientoPorCuentaYRango() {
		Long numeroCuenta = 585545L;
		MovimientoEntity movimiento = movimientoRepository.guardar(crearMovimiento(numeroCuenta, TipoMovimiento.DEPOSITO));

		assertTrue(movimientoRepository.buscarPorId(movimiento.getId()).isPresent());
		assertTrue(movimientoRepository.listar().size() > 0);
		assertEquals(1, movimientoRepository.buscarPorCuentaOrdenados(numeroCuenta).size());
		assertTrue(movimientoRepository.buscarPorCuentasYRango(
			List.of(numeroCuenta),
			LocalDateTime.of(2026, 1, 1, 0, 0), 
			LocalDateTime.of(2026, 1, 31, 23, 59)
		).size() > 0);
	}
	
	private MovimientoEntity crearMovimiento(Long numeroCuenta, TipoMovimiento tipoMovimiento) {
		MovimientoEntity movimiento = new MovimientoEntity();
		movimiento.setFecha(LocalDateTime.of(2026, 1, 10, 12, 0));
		movimiento.setNumeroCuenta(numeroCuenta);
		movimiento.setTipoMovimiento(tipoMovimiento);
		movimiento.setValor(new BigDecimal("25.00"));
		movimiento.setSaldo(new BigDecimal("125.00"));
		movimiento.setCreatedBy("Yoner Silva");
		
		return movimiento;
	}
}
