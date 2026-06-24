package com.pro.pap.beans;

import java.util.ArrayList;
import java.util.List;

import com.pro.pap.beans.conta.MapeoCovafNafin;

public class PolizaBean implements Comparable<PolizaBean>{
	
	private String fecha;
	private String numPoliza;
	private String tipoPoliza;
	private String mayor;
	private String n2;
	private String n3;
	private String n4;
	private String n5;
	private String n6;
	private String descCuenta;
	private String consecutivo;
	private int concepto;
	private Double cargo;
	private Double abono;
	private Double dif;
	private String descPoliza;
	private String tipoValor;
	private String emisora;
	private String serie;
	private String intermediario;
	private int tipoCA;
	private String reglaCA;
	
	private String mayorI;
	private String s1;
	private String s2;
	private String s3;
	private String s4;
	private String clasificacion;;
	private String nombreClasificacion;
	private Integer orden;
	private String comentarios;
	private Double montoOriginal;
	private String clasificacionCovaf;
	private String error;
	private String grupoInstr;
	private boolean aplica;
	private boolean nivel3;
	private boolean nivel4;
	
	private List<MapeoCovafNafin> mapeoNafin = new ArrayList<MapeoCovafNafin>();
	
	public PolizaBean(){}
	
	public PolizaBean(Integer mayor, Integer n2, Integer n3, Integer n4, Integer n5, Integer n6, Integer concepto){
		this.mayor = mayor.toString();
		this.n2 = n2.toString();
		this.n3 = n3.toString();
		this.n4 = n4.toString();
		this.n5 = n5.toString();
		this.n6 = n6.toString();
		this.concepto = concepto;
	}
	
	public PolizaBean(String mayorI, String s1, String s2, String s3, String s4){
		this.mayorI = mayorI;
		this.s1 = s1;
		this.s2 = s2;
		this.s3 = s3;
		this.s4 = s4;
	}
	
	public void setCargoAbono(double cargo, double abono){
		this.cargo = cargo;
		this.abono = abono;
	}
	
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getNumPoliza() {
		return numPoliza;
	}
	public void setNumPoliza(String numPoliza) {
		this.numPoliza = numPoliza;
	}
	public String getTipoPoliza() {
		return tipoPoliza;
	}
	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}
	public String getMayor() {
		return mayor;
	}
	public void setMayor(String mayor) {
		this.mayor = mayor;
	}
	public String getN2() {
		return n2;
	}
	public void setN2(String n2) {
		this.n2 = n2;
	}
	public String getN3() {
		return n3;
	}
	public void setN3(String n3) {
		this.n3 = n3;
	}
	public String getN4() {
		return n4;
	}
	public void setN4(String n4) {
		this.n4 = n4;
	}
	public String getN5() {
		return n5;
	}
	public void setN5(String n5) {
		this.n5 = n5;
	}
	public String getN6() {
		return n6;
	}
	public void setN6(String n6) {
		this.n6 = n6;
	}
	public String getDescCuenta() {
		return descCuenta;
	}
	public void setDescCuenta(String descCuenta) {
		this.descCuenta = descCuenta;
	}
	public String getConsecutivo() {
		return consecutivo;
	}
	public void setConsecutivo(String consecutivo) {
		this.consecutivo = consecutivo;
	}
	public int getConcepto() {
		return concepto;
	}
	public void setConcepto(int concepto) {
		this.concepto = concepto;
	}
	public Double getCargo() {
		return cargo;
	}
	public void setCargo(Double cargo) {
		this.cargo = cargo;
	}
	public Double getAbono() {
		return abono;
	}
	public void setAbono(Double abono) {
		this.abono = abono;
	}
	public Double getDif() {
		return dif;
	}
	public void setDif(Double dif) {
		this.dif = dif;
	}
	public String getDescPoliza() {
		return descPoliza;
	}
	public void setDescPoliza(String descPoliza) {
		this.descPoliza = descPoliza;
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
	public String getIntermediario() {
		return intermediario;
	}
	public void setIntermediario(String intermediario) {
		this.intermediario = intermediario;
	}
	public int getTipoCA() {
		return tipoCA;
	}
	public void setTipoCA(int tipoCA) {
		this.tipoCA = tipoCA;
	}
	
	public String getReglaCA() {
		return reglaCA;
	}
	public void setReglaCA(String reglaCA) {
		this.reglaCA = reglaCA;
	}
	public String getMayorI() {
		return mayorI;
	}
	
	public void setMayorI(String mayorI) {
		this.mayorI = mayorI;
	}
	
	public String getS1() {
		return s1;
	}
	
	public void setS1(String s1) {
		this.s1 = s1;
	}
	
	public String getS2() {
		return s2;
	}
	
	public void setS2(String s2) {
		this.s2 = s2;
	}
	
	public String getS3() {
		return s3;
	}
	
	public void setS3(String s3) {
		this.s3 = s3;
	}
	public String getS4() {
		return s4;
	}
	
	public void setS4(String s4) {
		this.s4 = s4;
	}
	public String getClasificacion() {
		return clasificacion;
	}
	
	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}
	public String getNombreClasificacion() {
		return nombreClasificacion;
	}
	
	public void setNombreClasificacion(String nombreClasificacion) {
		this.nombreClasificacion = nombreClasificacion;
	}
	
	public Integer getOrden() {
		return orden;
	}
	
	public void setOrden(Integer orden) {
		this.orden = orden;
	}
	
	public String getCuentaCovaf(){
		return mayor + n2 + n3 + n4 + n5 + n6;
	}
	
	public String getCuentaCovafSeparated(){
		return "mayor="+ mayor + ", n2=" + n2 + ", n3=" + n3 + ", n4=" + n4 + ", n5=" + n5 + ", n6=" + n6;
	}
	
	public String getCuentaCovafFormat(){
		return mayor + "-" + n2 + "-" + n3 + "-" + n4 + "-" + n5 + "-" + n6;
	}
	
	public String getCuentaInstituto(){
		return mayorI + s1 + s2 + s3 + s4;
	}
	
	public String getCuentaInstitutoUpToS3(){
		
		return mayorI + s1 + s2 + s3;
	}
public String getCuentaInstitutoUpToS3leng10(){
		String retorno  =  mayorI +String.format("%02d", Integer.parseInt(s1.trim()))+String.format("%02d", Integer.parseInt(s2.trim()))+String.format("%02d", Integer.parseInt(s3.trim()));  
		return retorno ;
	}
	
	public List<MapeoCovafNafin> getMapeoNafin() {
		return mapeoNafin;
	}
	public void setMapeoNafin(List<MapeoCovafNafin> mapeoNafin) {
		this.mapeoNafin = mapeoNafin;
	}
	public String getComentarios() {
		return comentarios;
	}
	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}
	public Double getMontoOriginal() {
		return montoOriginal;
	}
	public void setMontoOriginal(Double montoOriginal) {
		this.montoOriginal = montoOriginal;
	}
	public String getClasificacionCovaf() {
		return clasificacionCovaf;
	}
	public void setClasificacionCovaf(String clasificacionCovaf) {
		this.clasificacionCovaf = clasificacionCovaf;
	}
	
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getGrupoInstr() {
		return grupoInstr;
	}
	public void setGrupoInstr(String grupoInstr) {
		this.grupoInstr = grupoInstr;
	}
	public boolean isAplica() {
		return aplica;
	}
	public void setAplica(boolean aplica) {
		this.aplica = aplica;
	}
	public boolean isNivel3() {
		return nivel3;
	}
	public void setNivel3(boolean nivel3) {
		this.nivel3 = nivel3;
	}
	public boolean isNivel4() {
		return nivel4;
	}

	public void setNivel4(boolean nivel4) {
		this.nivel4 = nivel4;
	}

	public double getMonto() {
		try{
			if(cargo.doubleValue() != 0){
				return cargo.doubleValue();
			}else{
				return abono.doubleValue();
			}
		}catch(Exception e){
			return 0d;
		}
	}
	
	public void setMonto(double monto, int tipo) {
		if(tipo == 40){
			setCargo(monto);
		}else{
			setAbono(monto);
		}
	}
	
	public int compareTo(PolizaBean poliza){
		return this.orden - poliza.getOrden().intValue();
	}
	

}
