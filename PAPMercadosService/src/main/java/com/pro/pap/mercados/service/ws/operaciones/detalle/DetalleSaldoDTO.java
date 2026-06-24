package com.pro.pap.mercados.service.ws.operaciones.detalle;

public class DetalleSaldoDTO {

	private String cargoAbono;
    private String contraparte;
    private String emisora;
    private Double importe;
    private String operacion;
    private String serie;
    
    private String descripcion;

    private String tipoValor;
    private String contrato;
    private Double razon;
  
	
	public String getContraparte() {
		return contraparte;
	}
	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}
	public String getEmisora() {
		return emisora;
	}
	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public String getOperacion() {
		return operacion;
	}
	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getTipoValor() {
		return tipoValor;
	}
	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public Double getRazon() {
		return razon;
	}
	public void setRazon(Double razon) {
		this.razon = razon;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getCargoAbono() {
		return cargoAbono;
	}
	public void setCargoAbono(String cargoAbono) {
		this.cargoAbono = cargoAbono;
	}
    
	
}
