package com.uisrael.embutidos.presentacion.dto.response;

public class InsumoResponseDTO {
	
	private int idInsumo;
    private String codigo;
    private String nombre;
    private String unidadMedida;
    private double costoReferencial;
    private boolean estado;
	public int getIdInsumo() {
		return idInsumo;
	}
	public void setIdInsumo(int idInsumo) {
		this.idInsumo = idInsumo;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getUnidadMedida() {
		return unidadMedida;
	}
	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
	public double getCostoReferencial() {
		return costoReferencial;
	}
	public void setCostoReferencial(double costoReferencial) {
		this.costoReferencial = costoReferencial;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
    
    

}
