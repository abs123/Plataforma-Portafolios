package com.pro.pap.mercados.vo;

import java.math.BigInteger;
import java.util.Date;

public class ComentariosMejorEjecucionVO {
private BigInteger idComentario;
private String observacionesGenerales;
private Date fechaComentario;
private BigInteger id;
private String userName;
private String errorDescripcion;
private long tiempoComentario;
private long idOrdenCrims;

public BigInteger getIdComentario() {
	return idComentario;
}
public void setIdComentario(BigInteger idComentario) {
	this.idComentario = idComentario;
}
public String getObservacionesGenerales() {
	return observacionesGenerales;
}
public void setObservacionesGenerales(String observacionesGenerales) {
	this.observacionesGenerales = observacionesGenerales;
}
public Date getFechaComentario() {
	return fechaComentario;
}
public void setFechaComentario(Date fechaComentario) {
	this.fechaComentario = fechaComentario;
}
public BigInteger getId() {
	return id;
}
public void setId(BigInteger id) {
	this.id = id;
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getErrorDescripcion() {
	return errorDescripcion;
}
public void setErrorDescripcion(String errorDescripcion) {
	this.errorDescripcion = errorDescripcion;
}
public long getTiempoComentario() {
	return tiempoComentario;
}
public void setTiempoComentario(long tiempoComentario) {
	this.tiempoComentario = tiempoComentario;
}
public long getIdOrdenCrims() {
	return idOrdenCrims;
}
public void setIdOrdenCrims(long idOrdenCrims) {
	this.idOrdenCrims = idOrdenCrims;
}











}
