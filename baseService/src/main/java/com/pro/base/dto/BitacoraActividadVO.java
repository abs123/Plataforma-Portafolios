package com.pro.base.dto;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

public class BitacoraActividadVO implements Serializable {
	private static final long serialVersionUID = 0L;
	        	
	private BigInteger idBitacora;

	private Integer idPagina;

	private Integer idUsuario;

	private Integer idEvento;

    private String direccionIp;

	private String moduloAcceso;

	private Date fechaTransaccion;

	private String tabla;

	private String query;

	private String parametros;

    private Integer estatusUsuarioInt;

	private String descripcionRole;

	private String usuarioUsername;

	private String usuarioNombres;
	
	private String usuarioCorreo;

	private String codigoEvento;

	private String nombreEvento;

	private String descripcionEvento;
	
	private String fechaInicio; 
	
	private String fechaFin;
	
	private Integer pagina;
	
	private Integer numeroRegistros; 
	
	private BitacoraActividadDetalleVO detalleBitacoraAtividadVO; 
	
	private String estatusUsuarioStr;

    private String codigoTransaccion;

    private String nombreRol;
	
    private String urlPantalla;

    private String nombreModulo;
    
    private Integer intentosFallidos;
    
    private String claveAplicativo;

	public BigInteger getIdBitacora() {
		return idBitacora;
	}

	public void setIdBitacora(BigInteger idBitacora) {
		this.idBitacora = idBitacora;
	}

	public Integer getIdPagina() {
		return idPagina;
	}

	public void setIdPagina(Integer idPagina) {
		this.idPagina = idPagina;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public String getModuloAcceso() {
		return moduloAcceso;
	}

	public void setModuloAcceso(String moduloAcceso) {
		this.moduloAcceso = moduloAcceso;
	}

	public Date getFechaTransaccion() {
		return fechaTransaccion;
	}

	public void setFechaTransaccion(Date fechaTransaccion) {
		this.fechaTransaccion = fechaTransaccion;
	}

	public String getTabla() {
		return tabla;
	}

	public void setTabla(String tabla) {
		this.tabla = tabla;
	}

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public String getParametros() {
		return parametros;
	}

	public void setParametros(String parametros) {
		this.parametros = parametros;
	}

	public Integer getEstatusUsuarioInt() {
		return estatusUsuarioInt;
	}

	public void setEstatusUsuarioInt(Integer estatusUsuarioInt) {
		this.estatusUsuarioInt = estatusUsuarioInt;
	}

	public String getDescripcionRole() {
		return descripcionRole;
	}

	public void setDescripcionRole(String descripcionRole) {
		this.descripcionRole = descripcionRole;
	}

	public String getUsuarioUsername() {
		return usuarioUsername;
	}

	public void setUsuarioUsername(String usuarioUsername) {
		this.usuarioUsername = usuarioUsername;
	}

	public String getUsuarioNombres() {
		return usuarioNombres;
	}

	public void setUsuarioNombres(String usuarioNombres) {
		this.usuarioNombres = usuarioNombres;
	}

	public String getUsuarioCorreo() {
		return usuarioCorreo;
	}

	public void setUsuarioCorreo(String usuarioCorreo) {
		this.usuarioCorreo = usuarioCorreo;
	}

	public String getCodigoEvento() {
		return codigoEvento;
	}

	public void setCodigoEvento(String codigoEvento) {
		this.codigoEvento = codigoEvento;
	}

	public String getNombreEvento() {
		return nombreEvento;
	}

	public void setNombreEvento(String nombreEvento) {
		this.nombreEvento = nombreEvento;
	}

	public String getDescripcionEvento() {
		return descripcionEvento;
	}

	public void setDescripcionEvento(String descripcionEvento) {
		this.descripcionEvento = descripcionEvento;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Integer getPagina() {
		return pagina;
	}

	public void setPagina(Integer pagina) {
		this.pagina = pagina;
	}

	public Integer getNumeroRegistros() {
		return numeroRegistros;
	}

	public void setNumeroRegistros(Integer numeroRegistros) {
		this.numeroRegistros = numeroRegistros;
	}

	public BitacoraActividadDetalleVO getDetalleBitacoraAtividadVO() {
		return detalleBitacoraAtividadVO;
	}

	public void setDetalleBitacoraAtividadVO(BitacoraActividadDetalleVO detalleBitacoraAtividadVO) {
		this.detalleBitacoraAtividadVO = detalleBitacoraAtividadVO;
	}

	public String getEstatusUsuarioStr() {
		return estatusUsuarioStr;
	}

	public void setEstatusUsuarioStr(String estatusUsuarioStr) {
		this.estatusUsuarioStr = estatusUsuarioStr;
	}

	public String getCodigoTransaccion() {
		return codigoTransaccion;
	}

	public void setCodigoTransaccion(String codigoTransaccion) {
		this.codigoTransaccion = codigoTransaccion;
	}

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

	public String getUrlPantalla() {
		return urlPantalla;
	}

	public void setUrlPantalla(String urlPantalla) {
		this.urlPantalla = urlPantalla;
	}

	public String getNombreModulo() {
		return nombreModulo;
	}

	public void setNombreModulo(String nombreModulo) {
		this.nombreModulo = nombreModulo;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIntentosFallidos() {
		return intentosFallidos;
	}

	public void setIntentosFallidos(Integer intentosFallidos) {
		this.intentosFallidos = intentosFallidos;
	}

	public String getClaveAplicativo() {
		return claveAplicativo;
	}

	public void setClaveAplicativo(String claveAplicativo) {
		this.claveAplicativo = claveAplicativo;
	}

	@Override
	public String toString() {
		return "BitacoraActividadVO [idBitacora=" + idBitacora + ", idPagina=" + idPagina + ", idUsuario=" + idUsuario
				+ ", idEvento=" + idEvento + ", direccionIp=" + direccionIp + ", moduloAcceso=" + moduloAcceso
				+ ", fechaTransaccion=" + fechaTransaccion + ", tabla=" + tabla + ", query=" + query + ", parametros="
				+ parametros + ", estatusUsuarioInt=" + estatusUsuarioInt + ", descripcionRole=" + descripcionRole
				+ ", usuarioUsername=" + usuarioUsername + ", usuarioNombres=" + usuarioNombres + ", usuarioCorreo="
				+ usuarioCorreo + ", codigoEvento=" + codigoEvento + ", nombreEvento=" + nombreEvento
				+ ", descripcionEvento=" + descripcionEvento + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin
				+ ", pagina=" + pagina + ", numeroRegistros=" + numeroRegistros
				+ ", detalleBitacoraAtividadVO=" + detalleBitacoraAtividadVO + ", estatusUsuarioStr="
				+ estatusUsuarioStr + ", codigoTransaccion=" + codigoTransaccion + ", nombreRol=" + nombreRol
				+ ", urlPantalla=" + urlPantalla + ", nombreModulo=" + nombreModulo + ", intentosFallidos="
				+ intentosFallidos + ", claveAplicativo=" + claveAplicativo + "]";
	}

	
}
