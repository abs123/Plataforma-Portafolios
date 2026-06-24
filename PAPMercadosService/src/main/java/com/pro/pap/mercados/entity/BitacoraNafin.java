package com.pro.pap.mercados.entity;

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
@Table(name="bitacora_nafin")
public class BitacoraNafin {
	
	public BitacoraNafin(){}
	
	public BitacoraNafin(Date dateFile){
		this.dateFile = dateFile;
		getDateFileStr();
	}
	
	@Transient
	public final static int NONE = 0;
	@Transient
	public final static int GENERATED = 1;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	@Column(name = "dateFile", nullable = false)
	private Date dateFile;
	@Column(name = "status", nullable = false)
	private int status;
	@Column(name = "processed", nullable = true)
	private boolean processed;
	@Column(name = "dateProcessed", nullable = true)
	private Date dateProcessed;
	@Column(name = "fileProcessed", nullable = true)
	private String fileProcessed;
	@Column(name = "username", nullable = true)
	private String username;
	@Column(name = "fileMTime", nullable = true)
	private Integer fileMTime = 0;
	@Column(name = "checked", nullable = true)
	private boolean checked;
	@Column(name = "nafinfilename", nullable = true)
	private String nafinfilename;
	@Column(name = "foliofecha", nullable = true)
	private Integer folioFecha;
	@Column(name = "comentario", nullable = true)
	private String comentario;
	
	@Transient
	private String lastAvailable;
	@Transient
	private Integer lastAvailableMtime = 0;
	@Transient
	private String dateFileStr;
	@Transient
	private String dateProcessedStr;
	@Transient
	private boolean allowCifrasControl;
	@Transient
	private String statusStr;
	@Transient
	private String fileMTimeStr;
	@Transient
	private String lastAvailableMtimeStr;
	@Transient
	private boolean updatable;
	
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
	public String getFileProcessed() {
		return fileProcessed;
	}
	public void setFileProcessed(String fileProcessed) {
		this.fileProcessed = fileProcessed;
	}
	public String getLastAvailable() {
		return lastAvailable;
	}
	public void setLastAvailable(String lastAvailable) {
		this.lastAvailable = lastAvailable;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public boolean isAllowCifrasControl() {
		return allowCifrasControl;
	}
	public void setAllowCifrasControl(boolean allowCifrasControl) {
		this.allowCifrasControl = allowCifrasControl;
	}
	public String getStatusStr() {
		statusStr = mapStatus(status);
		return statusStr;
	}
	
	public String mapStatus(int status){
		switch(status){
			case NONE:
				return "Sin Carga";
			case GENERATED: 
				return "Generado";
			default:
				return "Desconocido";
		}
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

	public boolean isUpdatable() {
		return updatable;
	}

	public void setUpdatable(boolean updatable) {
		this.updatable = updatable;
	}

	public boolean isChecked() {
		return checked;
	}

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	public String getNafinfilename() {
		return nafinfilename;
	}

	public void setNafinfilename(String nafinfilename) {
		this.nafinfilename = nafinfilename;
	}

	public Integer getFolioFecha() {
		return folioFecha;
	}

	public void setFolioFecha(Integer folioFecha) {
		this.folioFecha = folioFecha;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
	
	
	
}

