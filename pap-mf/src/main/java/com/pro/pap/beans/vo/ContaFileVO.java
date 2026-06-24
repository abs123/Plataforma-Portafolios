package com.pro.pap.beans.vo;

import java.util.Date;

public class ContaFileVO {

	
	public final static int NONE = 0;
	
	public final static int SENT = 1;
	
	public final static int CONFIRMED = 2;
	
	public final static int CANCELING = 3;
	
	public final static int CONFIRMED_CANCEL = 4;
	
	public final static int MANUAL_GEN = 5;
	
	public final static int MANUAL = 0;
	
	public final static int AUTOMATIC = 1;
	
	public final static int NOT_ASIGNED = -1;
	
	private Long id;

	private Date dateFile;

	private int status;

	private int type;

	private boolean processed;

	private Date dateProcessed;

	private String lastProcessed;

	private String user;
	
	private Integer fileMTime = 0;

	private String clavePortafolio;
	
	private String lastAvailable;
	
	private Integer lastAvailableMtime = 0;
	
	private String dateFileStr;
	
	private String dateProcessedStr;
	
	private boolean allowCancel;
	
	private boolean manual;
	
	private boolean allowLoad;
	
	private boolean allowCifrasControl;
	
	private boolean allowDocs;
	
	private String statusStr;
	
	private String typeStr;
	
	private boolean updatable;
	
	private boolean inconsistent;
	
	private boolean allowManual;
	
	private String fileMTimeStr;
	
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

	public String getLastProcessed() {
		return lastProcessed;
	}

	public void setLastProcessed(String lastProcessed) {
		this.lastProcessed = lastProcessed;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public Integer getFileMTime() {
		return fileMTime;
	}

	public void setFileMTime(Integer fileMTime) {
		this.fileMTime = fileMTime;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	public String getLastAvailable() {
		return lastAvailable;
	}

	public void setLastAvailable(String lastAvailable) {
		this.lastAvailable = lastAvailable;
	}

	public Integer getLastAvailableMtime() {
		return lastAvailableMtime;
	}

	public void setLastAvailableMtime(Integer lastAvailableMtime) {
		this.lastAvailableMtime = lastAvailableMtime;
	}

	public String getDateFileStr() {
		return dateFileStr;
	}

	public void setDateFileStr(String dateFileStr) {
		this.dateFileStr = dateFileStr;
	}

	public String getDateProcessedStr() {
		return dateProcessedStr;
	}

	public void setDateProcessedStr(String dateProcessedStr) {
		this.dateProcessedStr = dateProcessedStr;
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
		return statusStr;
	}

	public void setStatusStr(String statusStr) {
		this.statusStr = statusStr;
	}

	public String getTypeStr() {
		return typeStr;
	}

	public void setTypeStr(String typeStr) {
		this.typeStr = typeStr;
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

	public String getFileMTimeStr() {
		return fileMTimeStr;
	}

	public void setFileMTimeStr(String fileMTimeStr) {
		this.fileMTimeStr = fileMTimeStr;
	}

	public String getLastAvailableMtimeStr() {
		return lastAvailableMtimeStr;
	}

	public void setLastAvailableMtimeStr(String lastAvailableMtimeStr) {
		this.lastAvailableMtimeStr = lastAvailableMtimeStr;
	}
	
	
	
}
