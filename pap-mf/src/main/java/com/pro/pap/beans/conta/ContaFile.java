package com.pro.pap.beans.conta;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="contaFiles")
public class ContaFile implements Serializable { 
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ContaFile(){}
	
	public ContaFile(Date dateFile){
		this.dateFile = dateFile;
	}
	
	@Transient
	public final static int NONE = 0;
	@Transient
	public final static int SENT = 1;
	@Transient
	public final static int CONFIRMED = 2;
	@Transient
	public final static int CANCELING = 3;
	@Transient
	public final static int CONFIRMED_CANCEL = 4;
	@Transient
	public final static int MANUAL_GEN = 5;
	@Transient
	public final static int MANUAL = 0;
	@Transient
	public final static int AUTOMATIC = 1;
	@Transient
	public final static int NOT_ASIGNED = -1;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	@Column(name = "dateFile", nullable = false)
	private Date dateFile;
	@Column(name = "status", nullable = false)
	private int status;
	@Column(name = "type", nullable = true)
	private int type;
	@Column(name = "processed", nullable = true)
	private boolean processed;
	@Column(name = "dateProcessed", nullable = true)
	private Date dateProcessed;
	@Column(name = "lastProcessed", nullable = true)
	private String lastProcessed;
	@Column(name = "username", nullable = true)
	private String user;
	@Column(name = "fileMTime", nullable = true)
	private Integer fileMTime = 0;
	@Column(name = "clave_portafolio", nullable = true)
	private String clavePortafolio;
	
	@Transient
	private String lastAvailable;
	@Transient
	private Integer lastAvailableMtime = 0;
	@Transient
	private String dateFileStr;
	@Transient
	private String dateProcessedStr;
	@Transient
	private boolean allowCancel;
	@Transient
	private boolean manual;
	@Transient
	private boolean allowLoad;
	@Transient
	private boolean allowCifrasControl;
	@Transient
	private boolean allowDocs;
	@Transient
	private String statusStr;
	@Transient
	private String typeStr;
	@Transient
	private boolean updatable;
	@Transient
	private boolean inconsistent;
	@Transient
	private boolean allowManual;
	@Transient
	private String fileMTimeStr;
	@Transient
	private String lastAvailableMtimeStr;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getDateFile() {
		return dateFile;
	}
	public void setDateFile(Date dateFile) {
		this.dateFile = dateFile;
	}
	public String getDateFileStr() {
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			dateFileStr = sdf.format(dateFile);
			return dateFileStr;
		}catch(Exception e){
			return "";
		}
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public boolean isProcessed() {
		return processed;
	}
	public void setProcessed(boolean processed) {
		this.processed = processed;
	}
	public Date getDateProcessed() {
		return dateProcessed;
	}
	public void setDateProcessed(Date dateProcessed) {
		this.dateProcessed = dateProcessed;
	}
	public String getDateProcessedStr() {
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			dateProcessedStr = sdf.format(dateProcessed);
			return dateProcessedStr;
		}catch(Exception e){
			return "";
		}
	}
	public String getLastProcessed() {
		return lastProcessed;
	}
	public void setLastProcessed(String lastProcessed) {
		this.lastProcessed = lastProcessed;
	}
	public String getLastAvailable() {
		return lastAvailable;
	}
	public void setLastAvailable(String lastAvailable) {
		this.lastAvailable = lastAvailable;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public boolean isAllowCancel() {
		return allowCancel;
	}
	public void setAllowCancel(boolean allowCancel) {
		this.allowCancel = allowCancel;
	}
	public boolean isManual() {
		return manual;
	}
	public void setManual(boolean manual) {
		this.manual = manual;
	}
	public boolean isAllowLoad() {
		return allowLoad;
	}
	public void setAllowLoad(boolean allowLoad) {
		this.allowLoad = allowLoad;
	}
	public boolean isAllowCifrasControl() {
		return allowCifrasControl;
	}
	public void setAllowCifrasControl(boolean allowCifrasControl) {
		this.allowCifrasControl = allowCifrasControl;
	}
	public boolean isAllowDocs() {
		return allowDocs;
	}
	public void setAllowDocs(boolean allowDocs) {
		this.allowDocs = allowDocs;
	}
	public String getStatusStr() {
		statusStr = mapStatus(status);
		return statusStr;
	}
	public String getTypeStr() {
		typeStr = mapType(type);
		return typeStr;
	}
	
	public String mapStatus(int status){
		switch(status){
			case NONE:
				return "Sin Carga";
			case SENT: 
				return "Enviado a SAP";
			case CONFIRMED:
				return "Confirmado por SAP";
			case CANCELING:
				return "Anulando";
			case CONFIRMED_CANCEL:
				return "Anulación Confirmada";
			case MANUAL_GEN:
				return "Archivo Generado";
			default:
				return "";
		}
	}
	
	public String mapType(int type){
		switch(type){
			case MANUAL:
				return "Manual";
			case AUTOMATIC: 
				return "Automática";
			default:
				return "";
		}
	}

	public boolean isUpdatable() {
		return updatable;
	}

	public void setUpdatable(boolean updatable) {
		this.updatable = updatable;
	}

	public boolean isInconsistent() {
		return inconsistent;
	}

	public void setInconsistent(boolean inconsistent) {
		this.inconsistent = inconsistent;
	}

	public boolean isAllowManual() {
		return allowManual;
	}

	public void setAllowManual(boolean allowManual) {
		this.allowManual = allowManual;
	}

	public Integer getFileMTime() {
		return fileMTime;
	}

	public void setFileMTime(Integer fileMTime) {
		this.fileMTime = fileMTime;
	}

	public Integer getLastAvailableMtime() {
		return lastAvailableMtime;
	}

	public void setLastAvailableMtime(Integer lastAvailableMtime) {
		this.lastAvailableMtime = lastAvailableMtime;
	}

	public String getFileMTimeStr() {
		try{
			if(fileMTime.longValue()==0){
				fileMTimeStr = "";
				return fileMTimeStr;
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				long millis = fileMTime.longValue() * 1000L;
				fileMTimeStr = sdf.format(new Date(millis));
				return fileMTimeStr;
			}
		}catch(Exception e){
			return "";
		}
	}

	public String getLastAvailableMtimeStr() {
		try{
			if(lastAvailableMtime.longValue()==0){
				lastAvailableMtimeStr = "";
				return lastAvailableMtimeStr;
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				long millis = lastAvailableMtime.longValue() * 1000L;
				lastAvailableMtimeStr = sdf.format(new Date(millis));
				return lastAvailableMtimeStr;
			}
		}catch(Exception e){
			return "";
		}
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

}

