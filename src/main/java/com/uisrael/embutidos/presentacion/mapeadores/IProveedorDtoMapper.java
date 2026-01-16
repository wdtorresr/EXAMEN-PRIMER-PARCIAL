package com.uisrael.embutidos.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.Proveedor;
import com.uisrael.embutidos.presentacion.dto.request.ProveedorRequestDTO;
import com.uisrael.embutidos.presentacion.dto.response.ProveedorResponseDTO;

@Mapper(componentModel = "spring")
public interface IProveedorDtoMapper {
	
	Proveedor toDomain(ProveedorRequestDTO dto);
	ProveedorResponseDTO toResponseDto(Proveedor proveeedor);

}
