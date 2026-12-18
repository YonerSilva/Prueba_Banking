package com.prueba.clientes.application;

import com.prueba.clientes.domain.model.ClienteEntity;
import java.util.List;

/**
 * Define los casos de uso disponibles para clientes.
 *
 * @author Yoner Silva
 */
public interface ClienteService {
	public ClienteEntity crear(ClienteEntity cliente, String usuario);

	public List<ClienteEntity> listar();

	public ClienteEntity obtener(Long id);

	public ClienteEntity actualizar(Long id, ClienteEntity datos, String usuario);

	public ClienteEntity cambiarEstado(Long id, boolean estado, String usuario);

	public void eliminar(Long id);
}
