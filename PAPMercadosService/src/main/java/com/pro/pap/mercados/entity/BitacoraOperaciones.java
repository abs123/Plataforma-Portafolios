//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.pro.pap.mercados.entity;

import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "bitacora_mejor_ejecucion")
public class BitacoraOperaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column(name = "id_bitacora",nullable = false)
    BigInteger id_bitacora;
    
    
    
    @Column(name = "id_estatus",nullable = true)
    private Byte idEstatus;
    
    //Se agregan estas columnas
    
    @Column(name = "fecha_evento",nullable = true)
    private Date fechaEvento;
    
    
    @Column(name = "usuario",nullable = true)
    private String usuario;
    
    @Column (name = "id_orden_crims",nullable = true)
	private Long idOrdenCrims;
    
    @Column (name = "id_evento",nullable = true)
	private Integer idEvento;
    
    @Transient
    private String usuarioCrims ;
    
    @Transient
    private String tipoMovimiento ;
    
    @Transient
    private Double precioSucio ;
    
    @Transient
    private Double tasas ;
    
    
    @Transient
    private Double titulos ;
    
    @Transient
    private String contraparte ;
    
    @Transient
    private String tipoMercado ;
    
    @Transient
    private String tipoPostura ;
    
    
    @Transient
    private String tipoEjecucion ;
    
    @Transient
    private Date fechaOperacion ;
   
    @Transient
    private String horaConcertacion ;
    
    @Transient
    private String medioConcertacion ;
    
    @Transient
    private String extensionConfirmacion ;
    
    @Transient
    private Double monto ;

    @Transient
    private String monedaInstrumento ;
    
    @Transient
    private String cvePortafolio ;
    
    @Transient
    private Double montoSucio ;
    
    
    @Transient
    private String tipoValor ;
    
    
    @Transient
    private Double precioLimpio ;
    
    
    @Transient
    private Date fechaLiquidacion;

    @Transient
    private String nombreArchivo;
    
   
    @Transient
    private String observacionesGenerales;
    
    @Transient
    private String tiempo;
    
    @Transient
    private String correo;
    
    @Transient
    private Long idCRIMS;
    
    @Transient
	private String estatus;
    
    @Transient
	private String tiempoOrden;
    
    @Transient
	private Boolean cheked;
    
    @Transient
    private String monedaOperacion ;
    
    @Transient
    private String emisora ;
    
    @Transient
    private String serie ;
    
    @Transient
    private String descripcionEvento;
    
    @Transient
    private Boolean existeProrroga;
    
    @Transient
    private Boolean mostrarBotonArchivos;

    @Transient
    private Boolean mostrarBotonComentarios;

    @Transient
    private Boolean mostrarBotonLogs;
    
    public BitacoraOperaciones() {
    }

	public BigInteger getId_bitacora() {
		return id_bitacora;
	}

	public void setId_bitacora(BigInteger id_bitacora) {
		this.id_bitacora = id_bitacora;
	}

	

	public Byte getIdEstatus() {
		return idEstatus;
	}

	public void setIdEstatus(Byte idEstatus) {
		this.idEstatus = idEstatus;
	}

	public Date getFechaEvento() {
		return fechaEvento;
	}

	public void setFechaEvento(Date fechaEvento) {
		this.fechaEvento = fechaEvento;
	}

	public String getDescripcionEvento() {
		return descripcionEvento;
	}

	public void setDescripcionEvento(String descripcionEvento) {
		this.descripcionEvento = descripcionEvento;
	}

	

	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}

	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}

	public String getUsuarioCrims() {
		return usuarioCrims;
	}

	public void setUsuarioCrims(String usuarioCrims) {
		this.usuarioCrims = usuarioCrims;
	}

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}

	public Double getPrecioSucio() {
		return precioSucio;
	}

	public void setPrecioSucio(Double precioSucio) {
		this.precioSucio = precioSucio;
	}

	public Double getTasas() {
		return tasas;
	}

	public void setTasas(Double tasas) {
		this.tasas = tasas;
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

	public String getTipoMercado() {
		return tipoMercado;
	}

	public void setTipoMercado(String tipoMercado) {
		this.tipoMercado = tipoMercado;
	}

	public String getTipoPostura() {
		return tipoPostura;
	}

	public void setTipoPostura(String tipoPostura) {
		this.tipoPostura = tipoPostura;
	}

	public String getTipoEjecucion() {
		return tipoEjecucion;
	}

	public void setTipoEjecucion(String tipoEjecucion) {
		this.tipoEjecucion = tipoEjecucion;
	}

	public Date getFechaOperacion() {
		return fechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	public String getHoraConcertacion() {
		return horaConcertacion;
	}

	public void setHoraConcertacion(String horaConcertacion) {
		this.horaConcertacion = horaConcertacion;
	}

	public String getMedioConcertacion() {
		return medioConcertacion;
	}

	public void setMedioConcertacion(String medioConcertacion) {
		this.medioConcertacion = medioConcertacion;
	}

	public String getExtensionConfirmacion() {
		return extensionConfirmacion;
	}

	public void setExtensionConfirmacion(String extensionConfirmacion) {
		this.extensionConfirmacion = extensionConfirmacion;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getMonedaInstrumento() {
		return monedaInstrumento;
	}

	public void setMonedaInstrumento(String monedaInstrumento) {
		this.monedaInstrumento = monedaInstrumento;
	}

	public String getCvePortafolio() {
		return cvePortafolio;
	}

	public void setCvePortafolio(String cvePortafolio) {
		this.cvePortafolio = cvePortafolio;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}

	public String getObservacionesGenerales() {
		return observacionesGenerales;
	}

	public void setObservacionesGenerales(String observacionesGenerales) {
		this.observacionesGenerales = observacionesGenerales;
	}

	public String getTiempo() {
		return tiempo;
	}

	public void setTiempo(String tiempo) {
		this.tiempo = tiempo;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public Long getIdCRIMS() {
		return idCRIMS;
	}

	public void setIdCRIMS(Long idCRIMS) {
		this.idCRIMS = idCRIMS;
	}

	public Double getMontoSucio() {
		return montoSucio;
	}

	public void setMontoSucio(Double montoSucio) {
		this.montoSucio = montoSucio;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public Double getPrecioLimpio() {
		return precioLimpio;
	}

	public void setPrecioLimpio(Double precioLimpio) {
		this.precioLimpio = precioLimpio;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getTiempoOrden() {
		return tiempoOrden;
	}

	public void setTiempoOrden(String integer) {
		this.tiempoOrden = integer;
	}

	public Boolean getCheked() {
		return cheked;
	}

	public void setCheked(Boolean cheked) {
		this.cheked = cheked;
	}

	public String getMonedaOperacion() {
		return monedaOperacion;
	}

	public void setMonedaOperacion(String monedaOperacion) {
		this.monedaOperacion = monedaOperacion;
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

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public Boolean getExisteProrroga() {
		return existeProrroga;
	}

	public void setExisteProrroga(Boolean existeProrroga) {
		this.existeProrroga = existeProrroga;
	}

	public Boolean getMostrarBotonArchivos() {
		return mostrarBotonArchivos;
	}

	public void setMostrarBotonArchivos(Boolean mostrarBotonArchivos) {
		this.mostrarBotonArchivos = mostrarBotonArchivos;
	}

	public Boolean getMostrarBotonComentarios() {
		return mostrarBotonComentarios;
	}

	public void setMostrarBotonComentarios(Boolean mostrarBotonComentarios) {
		this.mostrarBotonComentarios = mostrarBotonComentarios;
	}

	public Boolean getMostrarBotonLogs() {
		return mostrarBotonLogs;
	}

	public void setMostrarBotonLogs(Boolean mostrarBotonLogs) {
		this.mostrarBotonLogs = mostrarBotonLogs;
	}

	@Override
	public String toString() {
		return "BitacoraOperaciones [id_bitacora=" + id_bitacora + ", idEstatus=" + idEstatus + ", fechaEvento="
				+ fechaEvento + ", usuario=" + usuario + ", idOrdenCrims=" + idOrdenCrims + ", idEvento=" + idEvento
				+ ", usuarioCrims=" + usuarioCrims + ", tipoMovimiento=" + tipoMovimiento + ", precioSucio="
				+ precioSucio + ", tasas=" + tasas + ", titulos=" + titulos + ", contraparte=" + contraparte
				+ ", tipoMercado=" + tipoMercado + ", tipoPostura=" + tipoPostura + ", tipoEjecucion=" + tipoEjecucion
				+ ", fechaOperacion=" + fechaOperacion + ", horaConcertacion=" + horaConcertacion
				+ ", medioConcertacion=" + medioConcertacion + ", extensionConfirmacion=" + extensionConfirmacion
				+ ", monto=" + monto + ", monedaInstrumento=" + monedaInstrumento + ", cvePortafolio=" + cvePortafolio
				+ ", montoSucio=" + montoSucio + ", tipoValor=" + tipoValor + ", precioLimpio=" + precioLimpio
				+ ", fechaLiquidacion=" + fechaLiquidacion + ", nombreArchivo=" + nombreArchivo
				+ ", observacionesGenerales=" + observacionesGenerales + ", tiempo=" + tiempo + ", correo=" + correo
				+ ", idCRIMS=" + idCRIMS + ", estatus=" + estatus + ", tiempoOrden=" + tiempoOrden + ", cheked="
				+ cheked + ", monedaOperacion=" + monedaOperacion + ", emisora=" + emisora + ", serie=" + serie
				+ ", descripcionEvento=" + descripcionEvento + ", existeProrroga=" + existeProrroga
				+ ", mostrarBotonArchivos=" + mostrarBotonArchivos + ", mostrarBotonComentarios="
				+ mostrarBotonComentarios + ", mostrarBotonLogs=" + mostrarBotonLogs + "]";
	}
}
