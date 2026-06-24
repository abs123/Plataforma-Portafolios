package com.pro.base.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity
@Table(name = "cat_pantalla_bitacora")
public class CatalogoPantallaBitacora {
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id_pantalla")
	    private Integer idPantalla;

	    @Column(name = "nombre", nullable = false)
	    private String nombre;

	    @Column(name = "url_pantalla", nullable = false)
	    private String urlPantalla;

	    @Column(name = "activo", nullable = false)
	    private Integer activo;

	    @Column(name = "fecha_ultima_actualizacion")
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date fechaUltimaActualizacion;

	    @Column(name = "usuario", nullable = false)
	    private String usuario;

	    @Column(name = "id_modulo", nullable = false)
	    private Integer idModulo;
	    
	    @Transient
		private String modulo;
	    
	 // Getters y Setters

		public Integer getIdPantalla() {
			return idPantalla;
		}

		public void setIdPantalla(Integer idPantalla) {
			this.idPantalla = idPantalla;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getUrlPantalla() {
			return urlPantalla;
		}

		public void setUrlPantalla(String urlPantalla) {
			this.urlPantalla = urlPantalla;
		}

		public Integer getActivo() {
			return activo;
		}

		public void setActivo(Integer activo) {
			this.activo = activo;
		}

		public Date getFechaUltimaActualizacion() {
			return fechaUltimaActualizacion;
		}

		public void setFechaUltimaActualizacion(Date fechaUltimaActualizacion) {
			this.fechaUltimaActualizacion = fechaUltimaActualizacion;
		}

		public String getUsuario() {
			return usuario;
		}

		public void setUsuario(String usuario) {
			this.usuario = usuario;
		}

		public Integer getIdModulo() {
			return idModulo;
		}

		public void setIdModulo(Integer idModulo) {
			this.idModulo = idModulo;
		}

		public String getModulo() {
			return modulo;
		}

		public void setModulo(String modulo) {
			this.modulo = modulo;
		}

		@Override
		public String toString() {
			return "CatPantallaBitacora [idPantalla=" + idPantalla + ", nombre=" + nombre + ", urlPantalla="
					+ urlPantalla + ", activo=" + activo + ", fechaUltimaActualizacion=" + fechaUltimaActualizacion
					+ ", usuario=" + usuario + ", idModulo=" + idModulo + ", modulo=" + modulo + "]";
		}

}
