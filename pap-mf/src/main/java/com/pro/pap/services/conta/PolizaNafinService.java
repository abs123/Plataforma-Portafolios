package com.pro.pap.services.conta;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.CellStyle;

import com.pro.pap.beans.BloquePoliza;
import com.pro.pap.beans.PolizaCovafNafinBean;
import com.pro.pap.mercados.entity.BitacoraNafin;
import com.pro.pap.mercados.entity.CifraControlNafin;


public interface PolizaNafinService {

	void loadProperties(Date requestDate) throws Exception;

	BitacoraNafin copyCifFileToLocal() throws Exception;

	List<BloquePoliza> loadExcelBloquesPolizas() throws Exception;

	CifraControlNafin getCifrasControlNafin(List<BloquePoliza> listaBloques, Date requestDate);

	Map<String, Object> mapeaPolizas(List<BloquePoliza> listaBloques) throws Exception;

	Map<String, Object> generaArchivoNafin(List<PolizaCovafNafinBean> exportPolizas, Date requestDate) throws Exception;
	
	String generaArchivoErrores(List<BloquePoliza> bloqErrors) throws Exception;

	String getServer();
	
	void setServer(String server);
	
	String getPort();
	
	void setPort(String port);
	
	String getUser();
	
	void setUser(String user);
	
	String getPass();
	
	void setPass(String pass);
	
	String getCifDir();
	
	void setCifDir(String cifDir);
	
	String getLocalDirPoliza();
	
	void setLocalDirPoliza(String localDirPoliza);
	
	String getLocalDirProceso();
	
	void setLocalDirProceso(String localDirProceso);
	
	String getFileName();
	
	void setFileName(String fileName);
	
	String getFileErrorName();
	
	void setFileErrorName(String fileErrorName);
	
	boolean isIgnorarDif();
	
	void setIgnorarDif(boolean ignorarDif);
	
	CellStyle getGlobalstyle();
	
	void setGlobalstyle(CellStyle globalstyle);
	
}
