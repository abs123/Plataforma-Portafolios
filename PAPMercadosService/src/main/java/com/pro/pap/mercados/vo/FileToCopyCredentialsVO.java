/**
 * 
 */
package com.pro.pap.mercados.vo;

public class FileToCopyCredentialsVO {

	private String IdSftp;
	
	private String host;
	
	private String port;
	
	private String username;
	
	private String password;
	
		
	public FileToCopyCredentialsVO() {
		// TODO Auto-generated constructor stub
	}

	
	public FileToCopyCredentialsVO(String idSftp, String host, String port, String username, String password) {
//		super();
		IdSftp = idSftp;
		this.host = host;
		this.port = port;
		this.username = username;
		this.password = password;
	
	}


	public String getIdSftp() {
		return IdSftp;
	}

	public void setIdSftp(String idSftp) {
		IdSftp = idSftp;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}	

}
