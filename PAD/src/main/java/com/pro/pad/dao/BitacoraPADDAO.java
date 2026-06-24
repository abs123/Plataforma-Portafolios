/**
 * 
 */
package com.pro.pad.dao;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import com.pro.pad.entity.BitacoraPAD;

/**
 * @author IEMARB01
 *
 */
public interface BitacoraPADDAO {

	public List<BitacoraPAD> obtenerBitacora(Date fecha);
	
	public String obtenerQueryTotalRegistros(BigInteger idBitacora,String tabla);
	
	public Integer obtenerTotalDeRegistros(String genericQuery) ;

	public void guardarBitacora(BigInteger idArchivo, Integer estatusExito, Integer idUsuarioModificacion, Date fecha,Integer tamanio,Date fechaModificacion);
	
	public BitacoraPAD  obtenerEstatusCarga(BigInteger idArchivo,Date fecha);
	
	public Integer obtenertamanioArchivoBitacora(BigInteger idArchivo,Integer idEstatus,Date fecha);
}
