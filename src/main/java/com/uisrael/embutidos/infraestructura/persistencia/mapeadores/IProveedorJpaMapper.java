package com.uisrael.embutidos.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.Proveedor;
import com.uisrael.embutidos.infraestructura.persistencia.jpa.ProveedorJpa;

@Mapper(componentModel = "spring")
public interface IProveedorJpaMapper {
	Proveedor toDomain(ProveedorJpa entity);
	ProveedorJpa toEntity(Proveedor proveedor);
}
