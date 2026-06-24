package com.pro.base.dao;

 
import java.util.List;

import com.pro.base.entity.BitacoraActividad;
import com.pro.base.entity.CatalogoEventoBitacora;
import com.pro.base.entity.DetalleBitacoraAtividad;
import com.pro.base.entity.LogEventos;
 
 
public interface BitacoraActividadDAO {
	
	String[] findDatosUsuario(String claveUsuario);
	
	BitacoraActividad insertaBitacoraActividad(BitacoraActividad actividad);
	
	public  CatalogoEventoBitacora obtieneEvento(int idEvento);
	
	public LogEventos  obtieneLogActividad(String userName);
	
	public List<BitacoraActividad> obtenerBitacora (BitacoraActividad bitacoraActividades); 
	
	public Integer obtenerNumeroRegistros (BitacoraActividad bitacoraActividades); 
	
	public List<String> obtenerfiltro (BitacoraActividad bitacoraActividades, String filtro); 
	
	public DetalleBitacoraAtividad obtenerListaDetalleBitacoraActividades(Integer idBitacora);

	public CatalogoEventoBitacora obtieneEventoXAcronimo(String acronimo);

}
