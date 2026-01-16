package com.uisrael.embutidos.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.persistencia.jpa.ProveedorJpa;

public interface IProveedorJpaRepositorio extends JpaRepository<ProveedorJpa, Integer>{

}
