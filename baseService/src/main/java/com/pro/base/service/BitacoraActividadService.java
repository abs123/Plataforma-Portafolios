package com.pro.base.service;

import java.util.List;
import java.util.Map;

import com.pro.base.dto.BitacoraActividadVO;
import com.pro.base.entity.BitacoraActividad;
import com.pro.base.entity.CatalogoEventoBitacora;
import com.pro.base.entity.LogEventos;

 
 

public interface BitacoraActividadService {
	  
	public void insertaBitacoraActividadAntes(Integer idEvento, String url, String user, int idRol, String tabla, String sql);
    
	public BitacoraActividadVO insertaBitacoraActividadDespues(Integer idEvento, String tabla, String sql); 
	
	public void obtieneUsuarioRecuperaContrasenia(Integer idEvento,String userName,String url,String evento);
	
	public CatalogoEventoBitacora obtieneEvento(int idEvento);
    
	public LogEventos obtieneLogActividad(String userName);
    
	//public BitacoraActividad obtieneIdBitacora(Integer idEvento);
    
	public BitacoraActividad obtieneIdBitacoraFueraTransaccion(Integer idEvento,String tabla,String tipoOperacion);
    
    public List<BitacoraActividadVO> obtenerBitacora (BitacoraActividadVO bitacoraActividadVO); 

    public Integer obtenerNumeroRegistros (BitacoraActividadVO bitacoraActividadVO); 

    public Map<String, List<String>> obtenerfiltro (BitacoraActividadVO bitacoraActividadVO, String[] fields);

    public BitacoraActividadVO obtenerListaDetalleBitacoraActividades(Integer idBitacora);

	public BitacoraActividadVO insertaBitacoraActividadDespuesSeguridad(Integer idEvento, String tabla, String sql, String urlPagina);

	public String getEntityState(Object entity); 

}
