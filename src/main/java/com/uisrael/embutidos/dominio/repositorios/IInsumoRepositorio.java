package com.uisrael.embutidos.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.dominio.entidades.Insumo;

public interface IInsumoRepositorio {
	
	Insumo guardar(Insumo insumo);
	Optional<Insumo> buscarPorId(int id);
	List<Insumo> listarTodos();
	void eliminar(int id);

}
