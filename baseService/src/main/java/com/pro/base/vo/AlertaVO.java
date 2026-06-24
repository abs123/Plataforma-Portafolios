package com.pro.base.vo;

public class AlertaVO {

	private String message ;
	private Integer type ;
	private Integer idArchivoVO;
	private boolean esSubproceso; 
	
	public boolean getEsSubproceso() {
		return esSubproceso;
	}
	public void setEsSubproceso(boolean esSubproceso) {
		this.esSubproceso = esSubproceso;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Integer getType() {
		return type;
	}
	public void setType(Integer type) {
		this.type = type;
	}
	public Integer getIdArchivoVO() {
		return idArchivoVO;
	}
	public void setIdArchivoVO(Integer idArchivoVO) {
		this.idArchivoVO = idArchivoVO;
	}
	@Override
	public String toString() {
		return "AlertaVO [message=" + message + ", type=" + type + ", idArchivoVO=" + idArchivoVO + ", esSubproceso="
				+ esSubproceso + "]";
	}
	
	public AlertaVO() {
		super();
	}
	
	
	


	
}
