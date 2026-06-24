package com.pro.pap.mercados.vo;

public class MatrizDispersionVO {
	private Integer id;
	private Integer conceptoNafin;
	private Integer operacionNafin;
	private Integer mayorC;
	private Integer s1C;
	private Integer s2C;
	private Integer s3C;
	private Integer s4C;
	private Integer s5C;

	private Integer tipoEnteCargo;
	private String enteCargo;
	private Integer mayorA;
	private Integer s1A;

	private Integer s2A;
	private Integer s3A;
	private Integer s4A;
	private Integer s5A;

	private Integer tipoEnteAbono;
	private String enteAbono;
	private String textoNafin;

	private String emisora;
	private String serie;
	private String descripcion;

	private String errorDescripcion;

	

	public Integer getId() {
		return id;
	}



	public void setId(Integer id) {
		this.id = id;
	}



	public Integer getConceptoNafin() {
		return conceptoNafin;
	}



	public void setConceptoNafin(Integer conceptoNafin) {
		this.conceptoNafin = conceptoNafin;
	}



	public Integer getOperacionNafin() {
		return operacionNafin;
	}



	public void setOperacionNafin(Integer operacionNafin) {
		this.operacionNafin = operacionNafin;
	}



	public Integer getMayorC() {
		return mayorC;
	}



	public void setMayorC(Integer mayorC) {
		this.mayorC = mayorC;
	}



	public Integer getS1C() {
		return s1C;
	}



	public void setS1C(Integer s1c) {
		s1C = s1c;
	}



	public Integer getS2C() {
		return s2C;
	}



	public void setS2C(Integer s2c) {
		s2C = s2c;
	}



	public Integer getS3C() {
		return s3C;
	}



	public void setS3C(Integer s3c) {
		s3C = s3c;
	}



	public Integer getS4C() {
		return s4C;
	}



	public void setS4C(Integer s4c) {
		s4C = s4c;
	}



	public Integer getS5C() {
		return s5C;
	}



	public void setS5C(Integer s5c) {
		s5C = s5c;
	}



	public Integer getTipoEnteCargo() {
		return tipoEnteCargo;
	}



	public void setTipoEnteCargo(Integer tipoEnteCargo) {
		this.tipoEnteCargo = tipoEnteCargo;
	}



	public String getEnteCargo() {
		return enteCargo;
	}



	public void setEnteCargo(String enteCargo) {
		this.enteCargo = enteCargo;
	}



	public Integer getMayorA() {
		return mayorA;
	}



	public void setMayorA(Integer mayorA) {
		this.mayorA = mayorA;
	}



	public Integer getS1A() {
		return s1A;
	}



	public void setS1A(Integer s1a) {
		s1A = s1a;
	}



	public Integer getS2A() {
		return s2A;
	}



	public void setS2A(Integer s2a) {
		s2A = s2a;
	}



	public Integer getS3A() {
		return s3A;
	}



	public void setS3A(Integer s3a) {
		s3A = s3a;
	}



	public Integer getS4A() {
		return s4A;
	}



	public void setS4A(Integer s4a) {
		s4A = s4a;
	}



	public Integer getS5A() {
		return s5A;
	}



	public void setS5A(Integer s5a) {
		s5A = s5a;
	}



	public Integer getTipoEnteAbono() {
		return tipoEnteAbono;
	}



	public void setTipoEnteAbono(Integer tipoEnteAbono) {
		this.tipoEnteAbono = tipoEnteAbono;
	}



	public String getEnteAbono() {
		return enteAbono;
	}



	public void setEnteAbono(String enteAbono) {
		this.enteAbono = enteAbono;
	}



	public String getTextoNafin() {
		return textoNafin;
	}



	public void setTextoNafin(String textoNafin) {
		this.textoNafin = textoNafin;
	}



	public String getEmisora() {
		return emisora;
	}



	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}



	public String getSerie() {
		return serie;
	}



	public void setSerie(String serie) {
		this.serie = serie;
	}



	public String getDescripcion() {
		return descripcion;
	}



	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}



	public String getErrorDescripcion() {
		return errorDescripcion;
	}



	public void setErrorDescripcion(String errorDescripcion) {
		this.errorDescripcion = errorDescripcion;
	}



	@Override
	public String toString() {
		return "MatrizDispersionVO [id=" + id + ", conceptoNafin=" + conceptoNafin + ", operacionNafin="
				+ operacionNafin + ", mayorC=" + mayorC + ", s1C=" + s1C + ", s2C=" + s2C + ", s3C=" + s3C
				+ ", s4C=" + s4C + ", s5C=" + s5C + ", tipoEnteCargo=" + tipoEnteCargo + ", enteCargo="
				+ enteCargo + ", mayorA=" + mayorA + ", s1A=" + s1A + ", s2A=" + s2A + ", s3A=" + s3A
				+ ", s4A=" + s4A + ", s5A=" + s5A + ", tipoEnteAbono=" + tipoEnteAbono + ", enteAbono="
				+ enteAbono + ", textoNafin=" + textoNafin + ", emisora=" + emisora + ", serie=" + serie
				+ ", descripcion=" + descripcion + "]";
	}

}
