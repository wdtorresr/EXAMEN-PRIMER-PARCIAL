package com.uisrael.embutidos.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.persistencia.jpa.InsumoJpa;

public interface IInsumoJpaRepositorio extends JpaRepository<InsumoJpa, Integer>{

}
