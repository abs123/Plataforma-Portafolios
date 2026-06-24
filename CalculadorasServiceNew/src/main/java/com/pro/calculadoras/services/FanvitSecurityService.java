package com.pro.calculadoras.services;

import java.io.FileNotFoundException;
import java.sql.SQLException;

import com.pro.base.vo.ArchivoVO;

public interface FanvitSecurityService {

	void procesarFANVIT_SECURITY(ArchivoVO archivoVO, String nombreArchivo, String fecha, Integer claveArchivo,
			ArchivoService archivoService) throws SQLException, FileNotFoundException;

}
