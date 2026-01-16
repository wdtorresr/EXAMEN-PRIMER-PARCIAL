package com.uisrael.embutidos.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InsumoRequestDTO {
	
	@NotBlank
	private int idInsumo;
	@NotBlank
    private String codigo;
	@NotBlank
    private String nombre;
	@NotBlank
    private String unidadMedida;
	@NotBlank
    private double costoReferencial;
	@NotBlank
    private boolean estado;

}
