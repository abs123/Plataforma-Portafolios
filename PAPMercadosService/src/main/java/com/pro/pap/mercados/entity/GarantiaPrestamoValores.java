package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="garantias_prestamo_valores")
public class GarantiaPrestamoValores {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "clave_portafolio", nullable = false)
	private String clavePortafolio;
	
	@Column(name = "id_crims_prestamo_valores", nullable = false)
	private Long idCrimsPrestamoValores;
	
	@Column(name = "tipo_valor", nullable = false)
	private String tipoValor;
	
	@Column(name = "emisora", nullable = false)
	private String emisora;
	
	@Column(name = "serie", nullable = false)
	private String serie;
	
	@Column(name = "titulos", nullable = false)
	private Double titulos;
	
	@Column(name = "contraparte", nullable = false)
	private String contraparte;
	
	@Column(name = "vigente", nullable = false)
	private boolean vigente;
	
	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha_alta", nullable = true)
	private Date fechaAlta;
	
	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha_baja", nullable = true)
	private Date fechaBaja;
	
	@Column(name = "status", nullable = false)
	private String status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	public Long getIdCrimsPrestamoValores() {
		return idCrimsPrestamoValores;
	}

	public void setIdCrimsPrestamoValores(Long idCrimsPrestamoValores) {
		this.idCrimsPrestamoValores = idCrimsPrestamoValores;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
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

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public String getContraparte() {
		return contraparte;
	}

	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}

	public boolean isVigente() {
		return vigente;
	}

	public void setVigente(boolean vigente) {
		this.vigente = vigente;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Date getFechaBaja() {
		return fechaBaja;
	}

	public void setFechaBaja(Date fechaBaja) {
		this.fechaBaja = fechaBaja;
	}
	
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean matches(Object obj) {
		GarantiaPrestamoValores g = (GarantiaPrestamoValores) obj;
		if(this.getClavePortafolio().equals(getClavePortafolio()) && 
			this.getIdCrimsPrestamoValores().longValue() == g.getIdCrimsPrestamoValores().longValue() &&
			this.getTipoValor().equals(g.getTipoValor()) &&
			this.getEmisora().equals(g.getEmisora()) &&
			this.getSerie().equals(g.getSerie()) &&
			this.getTitulos().longValue() == g.getTitulos().longValue() &&
			this.getContraparte().equals(g.getContraparte()) ){
				return true;
		}
		return false;
    }

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((clavePortafolio == null) ? 0 : clavePortafolio.hashCode());
		result = prime * result + ((contraparte == null) ? 0 : contraparte.hashCode());
		result = prime * result + ((emisora == null) ? 0 : emisora.hashCode());
		result = prime * result + ((fechaAlta == null) ? 0 : fechaAlta.hashCode());
		result = prime * result + ((fechaBaja == null) ? 0 : fechaBaja.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((idCrimsPrestamoValores == null) ? 0 : idCrimsPrestamoValores.hashCode());
		result = prime * result + ((serie == null) ? 0 : serie.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + ((tipoValor == null) ? 0 : tipoValor.hashCode());
		result = prime * result + ((titulos == null) ? 0 : titulos.hashCode());
		result = prime * result + (vigente ? 1231 : 1237);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GarantiaPrestamoValores other = (GarantiaPrestamoValores) obj;
		if (clavePortafolio == null) {
			if (other.clavePortafolio != null)
				return false;
		} else if (!clavePortafolio.equals(other.clavePortafolio))
			return false;
		if (contraparte == null) {
			if (other.contraparte != null)
				return false;
		} else if (!contraparte.equals(other.contraparte))
			return false;
		if (emisora == null) {
			if (other.emisora != null)
				return false;
		} else if (!emisora.equals(other.emisora))
			return false;
		if (fechaAlta == null) {
			if (other.fechaAlta != null)
				return false;
		} else if (!fechaAlta.equals(other.fechaAlta))
			return false;
		if (fechaBaja == null) {
			if (other.fechaBaja != null)
				return false;
		} else if (!fechaBaja.equals(other.fechaBaja))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (idCrimsPrestamoValores == null) {
			if (other.idCrimsPrestamoValores != null)
				return false;
		} else if (!idCrimsPrestamoValores.equals(other.idCrimsPrestamoValores))
			return false;
		if (serie == null) {
			if (other.serie != null)
				return false;
		} else if (!serie.equals(other.serie))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (tipoValor == null) {
			if (other.tipoValor != null)
				return false;
		} else if (!tipoValor.equals(other.tipoValor))
			return false;
		if (titulos == null) {
			if (other.titulos != null)
				return false;
		} else if (!titulos.equals(other.titulos))
			return false;
		if (vigente != other.vigente)
			return false;
		return true;
	}
	
}
