package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="FileToCopyCredentials")
public class FileToCopyCredentials {

	@Id
	@Column(name = "idSftp")
	private String IdSftp;
	
	@Column(name = "host", nullable = false)
	private String host;
	
	@Column(name = "port", nullable = false)
	private String port;
	
	@Column(name = "username", nullable = true)
	private String username;
	
	@Column(name = "password", nullable = false)
	private String password;	
	
	public FileToCopyCredentials() {
		// TODO Auto-generated constructor stub
		
	}
	
	public FileToCopyCredentials(String idSftp, String host, String port, String username, String password) {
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
