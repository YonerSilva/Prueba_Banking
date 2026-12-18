package com.prueba.cuentas.infrastructure.persistence;

import com.prueba.cuentas.domain.model.CuentaEntity;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Proporciona consultas JPA para cuentas.
 *
 * @author Yoner Silva
 */
interface SpringDataCuentaRepository extends JpaRepository<CuentaEntity, Long> {
	List<CuentaEntity> findByClienteId(Long id);
	
	Optional<CuentaEntity> findByNumeroCuenta(Long numeroCuenta);
}