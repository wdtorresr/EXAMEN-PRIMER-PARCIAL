package com.uisrael.embutidos.aplicacion.casouso.entradas;

import java.util.List;


import com.uisrael.embutidos.dominio.entidades.Proveedor;

public interface IProveedorUseCase {
		
	Proveedor crear(Proveedor proveedor);
	Proveedor obtenerPorId(int id);
	List<Proveedor> listar();
	void eliminar(int id);

}
