package com.pro.pap.mercados.vo;

public class FilesToCopyVO {

	private Integer id;
	
	private String srcFile;
	
	private String srcPath;
	
	private String destFile;
	
	private String scanPattern;
	
	private String clave;
	
	private FileToCopyCredentialsVO credentials;
	
	
	public FilesToCopyVO() {
		// TODO Auto-generated constructor stub
	}


	public FilesToCopyVO(Integer id, String srcFile, String srcPath, String destFile,String scanPattern) {
		//super();
		this.id = id;
		this.srcFile = srcFile;
		this.srcPath = srcPath;		
		this.destFile = destFile;
		this.scanPattern = scanPattern;
	}


	public FilesToCopyVO(Integer id, String srcFile, String srcPath, String destFile,
			FileToCopyCredentialsVO credentials) {
		super();
		this.id = id;
		this.srcFile = srcFile;
		this.srcPath = srcPath;
		this.destFile = destFile;
		this.credentials = credentials;
	}


	public FilesToCopyVO(String clave, String srcFile, String srcPath, String destFile, String scanPattern) {
		super();
		this.clave = clave;
		this.srcFile = srcFile;
		this.srcPath = srcPath;
		this.destFile = destFile;
		this.scanPattern = scanPattern;
	}

//	public FilesToCopyVO(String clave, String srcFile, String srcPath, String destFile,
//			FileToCopyCredentialsVO credentials) {
//		super();
//		this.id = id;
//		this.srcFile = srcFile;
//		this.srcPath = srcPath;
//		this.destFile = destFile;
//		this.credentials = credentials;
//	}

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

	public String getscanPattern() {
		return scanPattern;
	}


	public void setscanPattern(String scanPattern) {
		this.scanPattern = scanPattern;
	}
	
	public String getClave() {
		return clave;
	}
	
	public void setClave(String clave) {
		this.clave = clave;
	}

	public FileToCopyCredentialsVO getCredentials() {
		return credentials;
	}


	public void setCredentials(FileToCopyCredentialsVO credentials) {
		this.credentials = credentials;
	}	
}
