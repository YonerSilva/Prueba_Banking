package com.prueba.cuentas.infrastructure.persistence;

import com.prueba.cuentas.domain.model.MovimientoEntity;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Proporciona consultas JPA para movimientos.
 *
 * @author Yoner Silva
 */
interface SpringDataMovimientoRepository extends JpaRepository<MovimientoEntity, Long> {
	List<MovimientoEntity> findByNumeroCuentaOrderByFechaAscIdAsc(Long numeroCuenta);

	List<MovimientoEntity> findByNumeroCuentaInAndFechaBetweenOrderByFechaAsc(List<Long> nums, LocalDateTime desde,
			LocalDateTime hasta);
}
