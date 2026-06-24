package com.pro.pap.mercados.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.Column;

@Entity
@Table (name = "configuracion_mejor_ejecucion")
public class ConfiguracionAlertasMejorEjecucion {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

@Column (name = "id" ,nullable = false)
Integer id;

@Column(name = "acronimo",nullable = true )
String acronimo;

@Column(name = "descripcion",nullable = true )
String descripcion;

@Column(name = "tiempo",nullable = true)
Integer tiempo;

@Column (name = "activo",nullable = true)
Boolean activo;

@Transient
Integer hora;

@Transient
Integer minutos;

public Integer getId() {
	return id;
}

public void setId(Integer id) {
	this.id = id;
}

public String getAcronimo() {
	return acronimo;
}

public void setAcronimo(String acronimo) {
	this.acronimo = acronimo;
}

public String getDescripcion() {
	return descripcion;
}

public void setDescripcion(String descripcion) {
	this.descripcion = descripcion;
}

public Integer getTiempo() {
	return tiempo;
}

public void setTiempo(Integer tiempo) {
	this.tiempo = tiempo;
}

public Boolean getActivo() {
	return activo;
}

public void setActivo(Boolean activo) {
	this.activo = activo;
}

public Integer getHora() {
	return hora;
}

public void setHora(Integer hora) {
	this.hora = hora;
}

public Integer getMinutos() {
	return minutos;
}

public void setMinutos(Integer minutos) {
	this.minutos = minutos;
}





	
}
