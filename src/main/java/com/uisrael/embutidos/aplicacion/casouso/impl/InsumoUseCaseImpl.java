package com.uisrael.embutidos.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.embutidos.aplicacion.casouso.entradas.IInsumoUseCase;

import com.uisrael.embutidos.dominio.entidades.Insumo;
import com.uisrael.embutidos.dominio.repositorios.IInsumoRepositorio;


public class InsumoUseCaseImpl implements IInsumoUseCase{
	
	private final IInsumoRepositorio repositorio;
	
	

	public InsumoUseCaseImpl(IInsumoRepositorio repositorio) {		
		this.repositorio = repositorio;
	}

	@Override
	public Insumo crear(Insumo insumo) {
		// TODO Auto-generated method stub
		return repositorio.guardar(insumo);
	}

	@Override
	public Insumo obtenerPorId(int id) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(id).orElseThrow(()-> new RuntimeException("Insumo no encontrado"));
	}

	@Override
	public List<Insumo> listar() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
		
	}

}
