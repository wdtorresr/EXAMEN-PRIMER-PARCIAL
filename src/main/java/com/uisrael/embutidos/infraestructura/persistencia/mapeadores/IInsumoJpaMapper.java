package com.uisrael.embutidos.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.Insumo;

import com.uisrael.embutidos.infraestructura.persistencia.jpa.InsumoJpa;

@Mapper(componentModel = "spring")
public interface IInsumoJpaMapper {
	Insumo toDomain(InsumoJpa entity);
	InsumoJpa toEntity(Insumo insumo);

}
