package com.prueba.cuentas.domain.port;

import com.prueba.cuentas.domain.model.CuentaEntity;
import java.util.*;

/**
 * Define las operaciones de persistencia de cuentas.
 *
 * @author Yoner Silva
 */
public interface CuentaRepository {
	CuentaEntity guardar(CuentaEntity cuenta);

	Optional<CuentaEntity> buscarPorNumero(Long numeroCuenta);

	List<CuentaEntity> listar();

	List<CuentaEntity> buscarPorCliente(Long id);
}
