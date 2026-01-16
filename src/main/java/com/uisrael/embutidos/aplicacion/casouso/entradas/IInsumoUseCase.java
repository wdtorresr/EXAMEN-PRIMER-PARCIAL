package com.uisrael.embutidos.aplicacion.casouso.entradas;

import java.util.List;

import com.uisrael.embutidos.dominio.entidades.Insumo;

public interface IInsumoUseCase {
	Insumo crear(Insumo insumo);
	Insumo obtenerPorId(int id);
	List<Insumo> listar();
	void eliminar(int id);
}
