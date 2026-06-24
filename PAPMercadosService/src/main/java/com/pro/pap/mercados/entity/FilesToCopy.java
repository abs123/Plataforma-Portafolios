/**
 * 
 */
package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name="FilesToCopy")
public class FilesToCopy {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Integer id;
	
	@Column(name = "srcFile" )
	private String srcFile;
	
	@Column(name = "srcPath" )
	private String srcPath;
	
	@JoinColumn(name = "srcIdSftp", nullable = false)
	@ManyToOne(fetch=FetchType.EAGER)
	private FileToCopyCredentials credentials;
	
	@Column(name = "destFile" )
	private String destFile;
	
	@Column(name = "idProcess", nullable = false)
	private String idProcess;
	
	@Column(name = "scanPattern", nullable = true)
	private String scanPattern;
	
	@Column(name = "clave", nullable = true)
	private String clave;
	
	public FilesToCopy() {
		// TODO Auto-generated constructor stub
	}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getSrcFile() {
		return srcFile;
	}


	public void setSrcFile(String srcFile) {
		this.srcFile = srcFile;
	}


	public String getSrcPath() {
		return srcPath;
	}


	public void setSrcPath(String srcPath) {
		this.srcPath = srcPath;
	}


	public String getDestFile() {
		return destFile;
	}


	public void setDestFile(String destFile) {
		this.destFile = destFile;
	}

	public FileToCopyCredentials getCredentials() {
		return credentials;
	}


	public void setCredentials(FileToCopyCredentials credentials) {
		this.credentials = credentials;
	}

	
	public String getIdProcess() {
		return idProcess;
	}


	public void setIdProcess(String idProcess) {
		this.idProcess = idProcess;
	}

	public String getScanPattern() {
		return scanPattern;
	}

	public void setScanPattern(String scanPattern) {
		this.scanPattern = scanPattern;
	}
	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("FilesToCopy [srcFile=");
		builder.append(srcFile);
		builder.append(", srcPath=");
		builder.append(srcPath);
		builder.append(", destFile=");
		builder.append(destFile);
		builder.append(", credentials=");
		builder.append(credentials);		
		builder.append("]");
		return builder.toString();
	}
	
}
