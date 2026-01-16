package com.uisrael.embutidos.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.embutidos.aplicacion.casouso.entradas.IInsumoUseCase;
import com.uisrael.embutidos.aplicacion.casouso.entradas.IProveedorUseCase;
import com.uisrael.embutidos.aplicacion.casouso.impl.InsumoUseCaseImpl;
import com.uisrael.embutidos.aplicacion.casouso.impl.ProveedorUseCaseImpl;
import com.uisrael.embutidos.dominio.repositorios.IInsumoRepositorio;
import com.uisrael.embutidos.dominio.repositorios.IProveedorRepositorio;
import com.uisrael.embutidos.infraestructura.persistencia.adaptadores.InsumoRepositorioImpl;
import com.uisrael.embutidos.infraestructura.persistencia.adaptadores.ProveedorRepositorioImpl;
import com.uisrael.embutidos.infraestructura.persistencia.mapeadores.IInsumoJpaMapper;
import com.uisrael.embutidos.infraestructura.persistencia.mapeadores.IProveedorJpaMapper;
import com.uisrael.embutidos.infraestructura.repositorios.IInsumoJpaRepositorio;
import com.uisrael.embutidos.infraestructura.repositorios.IProveedorJpaRepositorio;



@Configuration
public class ConfigGen {

	@Bean
	IProveedorRepositorio proveedorRepositorio(IProveedorJpaRepositorio jpaRepositorio, IProveedorJpaMapper mapper) {
		return new ProveedorRepositorioImpl(jpaRepositorio, mapper);
	}
	
	@Bean
	IProveedorUseCase cursoUseCase(IProveedorRepositorio repositorio) {
		return new ProveedorUseCaseImpl(repositorio);
	}
		
	
	@Bean
	IInsumoRepositorio insumoRepositorio(IInsumoJpaRepositorio jpaRepositorio, IInsumoJpaMapper mapper) {
		return new InsumoRepositorioImpl(jpaRepositorio, mapper);
	}
	
	@Bean
	IInsumoUseCase insumoUseCase(IInsumoRepositorio repositorio) {
		return new InsumoUseCaseImpl(repositorio);
	}
	
	
	
	
}
