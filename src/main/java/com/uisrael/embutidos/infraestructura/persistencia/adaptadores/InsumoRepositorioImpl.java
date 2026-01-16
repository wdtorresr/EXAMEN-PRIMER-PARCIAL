package com.uisrael.embutidos.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.dominio.entidades.Insumo;
import com.uisrael.embutidos.dominio.repositorios.IInsumoRepositorio;

import com.uisrael.embutidos.infraestructura.persistencia.jpa.InsumoJpa;
import com.uisrael.embutidos.infraestructura.persistencia.mapeadores.IInsumoJpaMapper;

import com.uisrael.embutidos.infraestructura.repositorios.IInsumoJpaRepositorio;


public class InsumoRepositorioImpl implements IInsumoRepositorio {
	
	private final IInsumoJpaRepositorio jpaRepository;
	private final IInsumoJpaMapper entityMapper;
			

	public InsumoRepositorioImpl(IInsumoJpaRepositorio jpaRepository, IInsumoJpaMapper entityMapper) {		
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Insumo guardar(Insumo insumo) {
		InsumoJpa entity=entityMapper.toEntity(insumo);
		InsumoJpa guardado=jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);	

	}

	@Override
	public Optional<Insumo> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Insumo> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
		
	}
	
	

}
