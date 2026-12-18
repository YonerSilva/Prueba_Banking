package com.prueba.clientes.infrastructure.persistence;

import com.prueba.clientes.domain.model.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Proporciona consultas JPA para clientes.
 *
 * @author Yoner Silva
 */
interface SpringDataClienteRepository extends JpaRepository<ClienteEntity, Long> {}