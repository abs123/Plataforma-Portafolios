package com.pro.calculadoras.vo;

public class TipoCurvasVO {
	
	private Integer idArchCve;
	
	private String tipoCurva;
	
	private String columnaPlazo;
	
	private String columnasValor;
	
	private Boolean cargaTodo;
	
	private Boolean encabezado;
	
	private Double totalRenglones;
	
	public TipoCurvasVO(){
		
	}

	public String getTipoCurva() {
		return tipoCurva;
	}
	

	public void setTipoCurva(String tipoCurva) {
		this.tipoCurva = tipoCurva;
	}

	public String getColumnaPlazo() {
		return columnaPlazo;
	}

	public void setColumnaPlazo(String columnaPlazo) {
		this.columnaPlazo = columnaPlazo;
	}

	public String getColumnasValor() {
		return columnasValor;
	}

	public void setColumnasValor(String columnasValor) {
		this.columnasValor = columnasValor;
	}

	public Boolean getCargaTodo() {
		return cargaTodo;
	}

	public void setCargaTodo(Boolean cargaTodo) {
		this.cargaTodo = cargaTodo;
	}

	public Boolean getEncabezado() {
		return encabezado;
	}

	public void setEncabezado(Boolean encabezado) {
		this.encabezado = encabezado;
	}

	public Integer getIdArchCve() {
		return idArchCve;
	}
	
	public void setIdArchCve(Integer idArchCve){
		this.idArchCve = idArchCve;
	}	

	public Double getTotalRenglones() {
		return totalRenglones;
	}

	public void setTotalRenglones(Double totalRenglones) {
		this.totalRenglones = totalRenglones;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("TipoCurvasVO [idArchCve=");
		builder.append(idArchCve);
		builder.append(", tipoCurva=");
		builder.append(tipoCurva);
		builder.append(", columnaPlazo=");
		builder.append(columnaPlazo);
		builder.append(", columnasValor=");
		builder.append(columnasValor);
		builder.append(", cargaTodo=");
		builder.append(cargaTodo);
		builder.append(", encabezado=");
		builder.append(encabezado);
		builder.append("]");
		return builder.toString();
	}
}
