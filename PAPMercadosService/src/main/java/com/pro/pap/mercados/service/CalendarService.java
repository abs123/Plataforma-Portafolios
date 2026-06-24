package com.pro.pap.mercados.service;


import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.Inhabil;

public interface CalendarService {
	
	public List<Inhabil> getAllDiasInhabilesEntreSemana() throws Exception;
	
	public List<Inhabil> getDiasInhabiles(Date fecha) throws Exception;
	
	public String getAllDiasInhabilesEntreSemanaAsJson() throws Exception;
	
	public String getAllDiasJson(Date fecha) throws Exception;
	
	public boolean deleteDiaInhabil(Inhabil inhabil) throws Exception;
	
	public boolean insertDiaInhabil(Inhabil inhabil) throws Exception;
	
	public List<Inhabil> getAllDiasInhabilesEntreSemanaEntreFechas(Date fechaMenor, Date fechaMayor ) throws Exception;

	Date getFechaHabilAnterior(Date fecha);

	boolean isHabil(Date fecha);

	boolean isInhabil(Date fecha) throws Exception;

	public void eliminarDiaInhabil(String fecha) throws Exception;

	
}
