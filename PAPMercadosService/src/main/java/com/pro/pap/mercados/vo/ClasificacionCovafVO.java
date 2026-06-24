package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;


/**
 * The persistent class for the log database table.
 * 
 */
public class ClasificacionCovafVO implements Serializable {

		private static final long serialVersionUID = 1L;

		private Integer idClasificacionCovaf;

		private Date fecha;
		
		private Date fechaConfirmacion;
		
		private Long fechaL;

		private Integer idEstatusClasificacion;

		private String consecutivo;

		private String descripcion;
		
		private String  clasificacionCovaf;

		private String clasificacionInfonavit;
		
		private String clasificacionDescInfonavit;
		
		private String clasificacionDescCovaf;
		
		private Integer idUsuario;
		
		private SecurityUserVO securityUserVO;
		
		private EstatusClasificacionVO estatusClasificacionVO;
		
		private String clavePortafolio;

		public static long getSerialversionuid() {
			return serialVersionUID;
		}

		public Integer getIdClasificacionCovaf() {
			return idClasificacionCovaf;
		}

		public void setIdClasificacionCovaf(Integer idClasificacionCovaf) {
			this.idClasificacionCovaf = idClasificacionCovaf;
		}

		public Date getFecha() {
			return fecha;
		}

		public void setFecha(Date fecha) {
			this.fecha = fecha;
		}
		
		public Long getFechaL() {
			return fechaL;
		}

		public void setFechaL(Long fechaL) {
			this.fechaL = fechaL;
		}

		public Integer getIdEstatusClasificacion() {
			return idEstatusClasificacion;
		}

		public void setIdEstatusClasificacion(Integer idEstatusClasificacion) {
			this.idEstatusClasificacion = idEstatusClasificacion;
		}

		public String getConsecutivo() {
			return consecutivo;
		}

		public void setConsecutivo(String consecutivo) {
			this.consecutivo = consecutivo;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}

		public String getClasificacionCovaf() {
			return clasificacionCovaf;
		}

		public void setClasificacionCovaf(String clasificacionCovaf) {
			this.clasificacionCovaf = clasificacionCovaf;
		}

		public String getClasificacionInfonavit() {
			return clasificacionInfonavit;
		}

		public void setClasificacionInfonavit(String clasificacionInfonavit) {
			this.clasificacionInfonavit = clasificacionInfonavit;
		}

		public Integer getIdUsuario() {
			return idUsuario;
		}

		public void setIdUsuario(Integer idUsuario) {
			this.idUsuario = idUsuario;
		}

		public SecurityUserVO getSecurityUserVO() {
			return securityUserVO;
		}

		public void setSecurityUserVO(SecurityUserVO securityUserVO) {
			this.securityUserVO = securityUserVO;
		}

		public EstatusClasificacionVO getEstatusClasificacionVO() {
			return estatusClasificacionVO;
		}

		public void setEstatusClasificacionVO(EstatusClasificacionVO estatusClasificacionVO) {
			this.estatusClasificacionVO = estatusClasificacionVO;
		}

		public Date getFechaConfirmacion() {
			return fechaConfirmacion;
		}

		public void setFechaConfirmacion(Date fechaConfirmacion) {
			this.fechaConfirmacion = fechaConfirmacion;
		}

		public String getClasificacionDescInfonavit() {
			return clasificacionDescInfonavit;
		}

		public void setClasificacionDescInfonavit(String clasificacionDescInfonavit) {
			this.clasificacionDescInfonavit = clasificacionDescInfonavit;
		}

		public String getClasificacionDescCovaf() {
			return clasificacionDescCovaf;
		}

		public void setClasificacionDescCovaf(String clasificacionDescCovaf) {
			this.clasificacionDescCovaf = clasificacionDescCovaf;
		}


		@Override
	public String toString() {
		return "ClasificacionCovafVO [idClasificacionCovaf=" + idClasificacionCovaf + ", fecha=" + fecha
				+ ", fechaConfirmacion=" + fechaConfirmacion + ", fechaL=" + fechaL + ", idEstatusClasificacion="
				+ idEstatusClasificacion + ", consecutivo=" + consecutivo + ", descripcion=" + descripcion
				+ ", clasificacionCovaf=" + clasificacionCovaf + ", clasificacionInfonavit=" + clasificacionInfonavit
				+ ", clasificacionDescInfonavit=" + clasificacionDescInfonavit + ", clasificacionDescCovaf="
				+ clasificacionDescCovaf + ", idUsuario=" + idUsuario + ", securityUserVO=" + securityUserVO
				+ ", estatusClasificacionVO=" + estatusClasificacionVO + "]";
	}

		public String getClavePortafolio() {
			return clavePortafolio;
		}

		public void setClavePortafolio(String clavePortafolio) {
			this.clavePortafolio = clavePortafolio;
		}


	}