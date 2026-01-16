package com.uisrael.embutidos.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.embutidos.aplicacion.casouso.entradas.IInsumoUseCase;
import com.uisrael.embutidos.presentacion.dto.request.InsumoRequestDTO;
import com.uisrael.embutidos.presentacion.dto.response.InsumoResponseDTO;
import com.uisrael.embutidos.presentacion.mapeadores.IInsumoDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/insumo")
public class InsumoControlador {
	
	
	private final IInsumoUseCase insumoUseCase;
	private final IInsumoDtoMapper mapper;
	
	
	
	public InsumoControlador(IInsumoUseCase insumoUseCase, IInsumoDtoMapper mapper) {		
		this.insumoUseCase = insumoUseCase;
		this.mapper = mapper;
	}


	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public InsumoResponseDTO crear(@Valid @RequestBody InsumoRequestDTO request) {
		return mapper.toResponseDto(insumoUseCase.crear(mapper.toDomain(request)));		
	}
	
	
	@GetMapping
	public List<InsumoResponseDTO> listar(){
		return insumoUseCase.listar().stream().map(mapper::toResponseDto).toList();
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id){
		insumoUseCase.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
