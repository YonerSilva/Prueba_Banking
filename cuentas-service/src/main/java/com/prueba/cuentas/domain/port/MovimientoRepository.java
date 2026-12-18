package com.prueba.cuentas.domain.port;

import com.prueba.cuentas.domain.model.MovimientoEntity;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Define las operaciones de persistencia de movimientos.
 *
 * @author Yoner Silva
 */
public interface MovimientoRepository {
	MovimientoEntity guardar(MovimientoEntity movimiento);

	Optional<MovimientoEntity> buscarPorId(Long id);

	List<MovimientoEntity> listar();

	List<MovimientoEntity> buscarPorCuentaOrdenados(Long numeroCuenta);

	List<MovimientoEntity> buscarPorCuentasYRango(List<Long> cuentas, LocalDateTime desde, LocalDateTime hasta);
}
