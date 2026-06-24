package com.pro.pap.mercados.service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.SftpException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.pro.pap.mercados.dao.AgendaSemanalDAO;
import com.pro.pap.mercados.entity.AgendaSemanal;
import com.pro.pap.mercados.entity.AgendaSemanalPK;
import com.pro.pap.mercados.service.AgendaSemanalService;
import com.pro.pap.mercados.service.BasicSftpService;
import com.pro.pap.mercados.service.FilesToCopyService;
import com.pro.pap.mercados.service.ImprimirExcelService;
import com.pro.pap.mercados.vo.AgendaSemanalMapper;
import com.pro.pap.mercados.vo.AgendasemanalVO;
import com.pro.pap.mercados.vo.FilesToCopyVO;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 


@Service
@Scope("prototype")
public class AgendaSemanalServiceImpl implements AgendaSemanalService {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(AgendaSemanalServiceImpl.class);

	@Autowired
	private AgendaSemanalDAO agendaSemanalDAO;
	@Autowired
	private FilesToCopyService filesToCopyService;
	@Autowired
	private BasicSftpService basicSftpService;
	@Autowired
	private ImprimirExcelService imprimirExcelService;
	
	private static final ObjectMapper JSON_MAPPER = new ObjectMapper();

	
	private Date fechaProcesando;
	
	
	@Override
	public List<AgendasemanalVO> getAgendaSemanalPorFecha(Date fechaABuscar){
		List<AgendasemanalVO> listAgenda  = null;
		List<AgendaSemanal>   listAgendaSem = agendaSemanalDAO.buscarPorFecha(fechaABuscar);
		if(listAgendaSem !=null){
			listAgenda = new ArrayList<AgendasemanalVO>();
			for (AgendaSemanal agendaSemanal : listAgendaSem) {
				 AgendasemanalVO agendasemanalVO = new AgendasemanalVO();
				 agendasemanalVO.setFechaCarga(agendaSemanal.getAgendaSemanalPK().getFechaCarga());
				 agendasemanalVO.setFecha(agendaSemanal.getAgendaSemanalPK().getFecha());
				 agendasemanalVO.setC(agendaSemanal.getAgendaSemanalPK().getC());
				 agendasemanalVO.setEvento(agendaSemanal.getAgendaSemanalPK().getEvento());
				 agendasemanalVO.setPer(agendaSemanal.getPer());
				 agendasemanalVO.setEsp(agendaSemanal.getEsp());
				 agendasemanalVO.setAnt(agendaSemanal.getAnt());
				 agendasemanalVO.setAct(agendaSemanal.getAct());
				 listAgenda.add(agendasemanalVO);
			}
		}
		
		return listAgenda;
	}
 
	@Override
	public void escaneraArchivos(){
		
		FilesToCopyVO fileToCopy  =filesToCopyService.buscarPorClave("AGENDA_SEMANAL");
		
		LOGGER.info("procesando agenda semanal :" + this.getFechaProcesando());
		
		try {
			
			
		  	basicSftpService.getSftpChannel(fileToCopy.getCredentials());
		  	@SuppressWarnings("unchecked")
		  	Vector<LsEntry> archivos  =	basicSftpService.listarDatosDeFolder(fileToCopy.getSrcPath());
		  	
		  	
		  	 
		  	
		  	for (LsEntry lsEntry : archivos) {
		  		//LOGGER.info(" Calculando para fecha: "+this.getFechaProcesando().toString()+"archivo : "+lsEntry.getFilename()+" : " +buscarCoincidencia(lsEntry.getFilename(),this.getFechaProcesando()));
		  		
		  		if(buscarCoincidencia(lsEntry.getFilename(),this.getFechaProcesando())){
		  			try {
		  				
		  				 InputStream excelFile = (InputStream) basicSftpService.getFileFromSftp(fileToCopy.getSrcPath(), lsEntry.getFilename());
		  				 this.procesar(excelFile);
		  			
		  				 
					} catch (SftpException e) {
						// TODO Auto-generated catch block
						LOGGER.error(" Agenda semanal Error: " + e.getMessage());
					}
		  		}
			}
		  	
			
			
		} catch (JSchException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public void procesar(InputStream excelFile){
		  try {
			  imprimirExcelService.formatearFechas(true,"dd/MM/yyyy");
			String json = imprimirExcelService.ExcelToDocument(excelFile, imprimirExcelService.JSON).toString();
			
			LOGGER.info("Agenda semanal: "+json);
			
			AgendaSemanalMapper AgendaSemanalMapper = (AgendaSemanalMapper) JSON_MAPPER.readValue(json,AgendaSemanalMapper.class);
			
			Iterator<AgendasemanalVO> agendaITerable =  AgendaSemanalMapper.getAgendaSemanalVO().iterator();
			int cont = 0;
			while(agendaITerable.hasNext()){
				AgendasemanalVO agenda = agendaITerable.next();
				
				if(cont == 0 || agenda.toString().contentEquals("")){
					agendaITerable.remove();
				}else{
					
					AgendaSemanalPK agendaSemanalEPK  = new AgendaSemanalPK();
					AgendaSemanal agendaSemanalE  = new AgendaSemanal();
					
					agendaSemanalEPK.setFechaCarga(this.getFechaProcesando());
					agendaSemanalEPK.setFecha(agenda.getFecha());
					agendaSemanalEPK.setC(agenda.getC());
					agendaSemanalEPK.setEvento(agenda.getEvento());
					
					agendaSemanalE.setAgendaSemanalPK(agendaSemanalEPK);
					
					agendaSemanalE.setPer(agenda.getPer());
					agendaSemanalE.setEsp(agenda.getEsp());
					agendaSemanalE.setAnt(agenda.getAnt());
					agendaSemanalE.setAct(agenda.getAct());
					
					agendaSemanalDAO.guardar(agendaSemanalE);
					
					
				}
				cont++;
			}
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public boolean buscarCoincidencia(String nombreArchivo,Date fechaAProc){
		boolean encontrado = false;
		
        DateTime fecha = new DateTime( fechaAProc);
		
		
		String fechaFormateada1 = fecha.toString("ddMMyyyy");
		String fechaFormateada2 = fecha.toString("yyyyMMdd");
		Pattern patronEstandar = Pattern.compile("^("+fechaFormateada1+")+?.*(MX|US)+?.*(xls|xlsx)$", Pattern.CASE_INSENSITIVE);
		
		encontrado = patronEstandar.matcher(nombreArchivo).matches();
		
		if(encontrado!=true){
			patronEstandar =  Pattern.compile("^("+fechaFormateada2+")+?.*(MX|US)+?.*(xls|xlsx)$", Pattern.CASE_INSENSITIVE);
			encontrado = patronEstandar.matcher(nombreArchivo).matches();
		}
		
		
		return encontrado;
	}
	
	


	public Date getFechaProcesando() {
		return fechaProcesando;
	}


	@Override
	public void setFechaProcesando(Date fechaProcesando) {
		this.fechaProcesando = fechaProcesando;
	}



	@Override
	public void run() {
		 
		this.escaneraArchivos();
		
	}
	
	
	
	
	
}
