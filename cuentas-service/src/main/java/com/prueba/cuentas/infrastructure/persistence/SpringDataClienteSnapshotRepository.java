package com.prueba.cuentas.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prueba.cuentas.domain.model.ClienteSnapshotEntity;

/**
 * Proporciona consultas JPA para la proyección de clientes.
 *
 * @author Yoner Silva
 */
interface SpringDataClienteSnapshotRepository extends JpaRepository<ClienteSnapshotEntity, Long> {}