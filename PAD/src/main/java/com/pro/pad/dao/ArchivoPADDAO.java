/**
 * 
 */
package com.pro.pad.dao;


import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import com.pro.pad.entity.ArchivoPAD;

public interface ArchivoPADDAO {
	
	public void guardar (ArchivoPAD archivoPAD);
	
	public List<ArchivoPAD> buscarDuplicidadArchivoDAP( ArchivoPAD archivoPAD);
	
	public List<ArchivoPAD> obtenerArchivosPAD();
	
	public List<ArchivoPAD> obtenerArchivosPADXFuenteDatos(BigInteger  id_fuente_datos);
	
	
	public List<ArchivoPAD> obtenerArchivosPADScheduller(Integer estatusArchivo,Date fecha);
	
	public Boolean eliminarXId(Integer activo, BigInteger idArchivo) ;
	
	public ArchivoPAD obtenerArchivoPADActivoPorAcronimo(String acronimo);
	
}
