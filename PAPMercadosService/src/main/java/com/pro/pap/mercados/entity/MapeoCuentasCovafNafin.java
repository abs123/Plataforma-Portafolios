package com.pro.pap.mercados.entity;

import java.math.BigInteger;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

@Entity
@Table(name="mapeo_cuentas_covaf_nafin")
@EntityListeners(RegistraEntidadListener.class)
public class MapeoCuentasCovafNafin implements Persistable<BigInteger> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private BigInteger id;
	
	@Column(name = "mayor_covaf", nullable = false)
	private Integer mayor_covaf;	
	
	@Column(name = "n2", nullable = false)
	private Integer n2;		
	
	@Column(name = "n3", nullable = false)
	private Integer n3;	
	
	@Column(name = "n4", nullable = false)
	private Integer n4;	
	
	@Column(name = "n5", nullable = false)
	private Integer n5;
	
	@Column(name = "n6", nullable = false)
	private Integer n6;
	
	@Column(name = "descripcion", nullable = false)
	private String descripcion;
	
	@Column(name = "mayor_nafin", nullable = false)
	private Integer mayor_nafin;
	
	@Column(name = "s1", nullable = false)
	private Integer s1;	
	
	@Column(name = "s2", nullable = false)
	private Integer s2;	
	
	@Column(name = "s3", nullable = false)
	private Integer s3;	
	
	@Column(name = "s4", nullable = false)
	private Integer s4;	
	
	@Column(name = "s5", nullable = false)
	private Integer s5;	
	
	@Column(name = "grupo_instr", nullable = true)
	String grupo_instr;
    
	 @Transient
	private boolean isNew;

	public BigInteger getId() {
		return id;
	}

	public void setId(BigInteger id) {
		this.id = id;
	}

	public Integer getMayor_covaf() {
		return mayor_covaf;
	}

	public void setMayor_covaf(Integer mayor_covaf) {
		this.mayor_covaf = mayor_covaf;
	}

	public Integer getN2() {
		return n2;
	}

	public void setN2(Integer n2) {
		this.n2 = n2;
	}

	public Integer getN3() {
		return n3;
	}

	public void setN3(Integer n3) {
		this.n3 = n3;
	}

	public Integer getN4() {
		return n4;
	}

	public void setN4(Integer n4) {
		this.n4 = n4;
	}

	public Integer getN5() {
		return n5;
	}

	public void setN5(Integer n5) {
		this.n5 = n5;
	}

	public Integer getN6() {
		return n6;
	}

	public void setN6(Integer n6) {
		this.n6 = n6;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public Integer getMayor_nafin() {
		return mayor_nafin;
	}

	public void setMayor_nafin(Integer mayor_nafin) {
		this.mayor_nafin = mayor_nafin;
	}

	public Integer getS1() {
		return s1;
	}

	public void setS1(Integer s1) {
		this.s1 = s1;
	}

	public Integer getS2() {
		return s2;
	}

	public void setS2(Integer s2) {
		this.s2 = s2;
	}

	public Integer getS3() {
		return s3;
	}

	public void setS3(Integer s3) {
		this.s3 = s3;
	}

	public Integer getS4() {
		return s4;
	}

	public void setS4(Integer s4) {
		this.s4 = s4;
	}

	public Integer getS5() {
		return s5;
	}

	public void setS5(Integer s5) {
		this.s5 = s5;
	}

	public String getGrupo_instr() {
		return grupo_instr;
	}

	public void setGrupo_instr(String grupo_instr) {
		this.grupo_instr = grupo_instr;
	}
	
	
	//TODO EIBISA01  AcitividadBitacoras 
    public boolean isNew() {
        return isNew;
    }

    // Getters y setters adicionales
    
    // Método para establecer el estado de la entidad
  //TODO EIBISA01  AcitividadBitacoras 
    public void setNew(boolean isNew) {
        this.isNew = isNew;
    }

	@Override
	public String toString() {
		return "MapeoCuentasCovafNafin [id=" + id + ", mayor_covaf=" + mayor_covaf + ", n2=" + n2 + ", n3=" + n3
				+ ", n4=" + n4 + ", n5=" + n5 + ", n6=" + n6 + ", descripcion=" + descripcion + ", mayor_nafin="
				+ mayor_nafin + ", s1=" + s1 + ", s2=" + s2 + ", s3=" + s3 + ", s4=" + s4 + ", s5=" + s5
				+ ", grupo_instr=" + grupo_instr + "]";
	}
	
	
	
	
}
