package com.uisrael.embutidos.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.Insumo;

import com.uisrael.embutidos.presentacion.dto.request.InsumoRequestDTO;

import com.uisrael.embutidos.presentacion.dto.response.InsumoResponseDTO;


@Mapper(componentModel = "spring")
public interface IInsumoDtoMapper {
	
	Insumo toDomain(InsumoRequestDTO dto);
	InsumoResponseDTO toResponseDto(Insumo insumo);

}
