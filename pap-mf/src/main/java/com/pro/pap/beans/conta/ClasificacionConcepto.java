package com.pro.pap.beans.conta;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="clasificacionpolizas")
public class ClasificacionConcepto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Long id;
	
	@Column(name = "consecutivo", nullable = false)
	private Integer consecutivo;
	
	@Column(name = "descripcion", nullable = false)
	private Integer descripcion;
	
	@Column(name = "clasif", nullable = false)
	private Integer clasificacion;
	
	@Column(name = "clasifSap", nullable = false)
	private Integer clasificacionSap;

}
