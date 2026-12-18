package com.prueba.clientes.api.dto;

import com.prueba.clientes.domain.model.ClienteEntity;

/**
 * Define los datos de cliente que devuelve la API.
 *
 * @author Yoner Silva
 */
public record ClienteResponseDTO(
    Long id,
    String nombre,
    String genero,
    Integer edad,
    String identificacion,
    String direccion,
    String telefono,
    boolean estado
) {
  public static ClienteResponseDTO desde(ClienteEntity cliente) {
    return new ClienteResponseDTO(
    	cliente.getId(),
    	cliente.getNombre(),
    	cliente.getGenero(),
    	cliente.getEdad(),
    	cliente.getIdentificacion(),
    	cliente.getDireccion(),
    	cliente.getTelefono(),
    	cliente.isEstado());
  }
}
