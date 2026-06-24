package com.pro.pap.services.conta;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.beans.conta.SapConfirmacionDTO;
import com.pro.pap.beans.conta.SapConfirmacionLogDTO;
import com.pro.pap.client.registraPoliza.ZFI_REGISTRA_POLIZA_PROASSET;
import com.pro.pap.client.registraPoliza.ZFI_REGISTRA_POLIZA_PROASSETResponse;
import com.pro.pap.client.simulaPoliza.ZFI_SIMULA_POLIZA_PROASSResponse;
import com.pro.pap.repositories.conta.SapConfirmacionLogRepository;
import com.pro.pap.repositories.conta.SapConfirmacionRepository;
import com.sap.document.sap.rfc.functions6_0.ZFIREGISTRAPOLIZAPROASSET;
import com.sap.document.sap.rfc.functions6_0.ZFIREGISTRAPOLIZAPROASSETResponse;
import com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASS;
import com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASSResponse;
import com.sap.document.sap.rfc.functions6_0.ZFISIMULCAMPC;

import mx.org.infonavit.fanvit.sndsimulapoliza6_0.wsdl.DTSSimulaPoliza;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.Cabecera;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.RegistrarPoliza;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.RegistrarPolizaResponseE;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.SimulacionPeticion;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.SimularPolizaResponse;

@Service
public class SapConfirmacionService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(SapConfirmacionService.class);
	
	@Autowired
	SapConfirmacionRepository sapConfirmacionRepository;
	
	@Autowired
	SapConfirmacionLogRepository sapConfirmacionLogRepository;
	
	public List<SapConfirmacionDTO> getSapConfirmacion(String date){
		return sapConfirmacionRepository.findByBudat(date);
	}
	
	public SapConfirmacionLogDTO getMaxNumRef4Budat(Date date){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		return sapConfirmacionLogRepository.findFirstByBudatOrderByNumRefDesc(sdf.format(date));
	}
	
	@Transactional
	public void saveSapConfirmacion(List<SapConfirmacionDTO> sapConfirmaciones, String date) throws Exception{
		try{
			sapConfirmacionRepository.deleteByBudat(date);
			sapConfirmacionRepository.save(sapConfirmaciones);
			saveSapConfirmacionLog(sapConfirmaciones);
		}catch(Exception e){
			LOGGER.error("Error al guardar en sapConfirmacion.", e);
			throw e;
		}
	}
	
	@Transactional
	private void saveSapConfirmacionLog(List<SapConfirmacionDTO> sapConfirmaciones) throws Exception{
		try{
			for(SapConfirmacionDTO confirm : sapConfirmaciones){
				SapConfirmacionLogDTO confirmLog = new SapConfirmacionLogDTO();
				BeanUtils.copyProperties(confirm, confirmLog);
				sapConfirmacionLogRepository.save(confirmLog);
			}
		}catch(Exception e){
			LOGGER.error("Error al guardar en sapConfirmacionLog.", e);
		}
	}
	
	@Transactional
	public void saveSapConfirmacionLog(SapConfirmacionLogDTO sapConfirmacionLog) throws Exception{
		try{
			sapConfirmacionLogRepository.save(sapConfirmacionLog);
		}catch(Exception e){
			LOGGER.error("Error al guardar en sapConfirmacionLog.", e);
		}
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog(SimulacionPeticion simulacion, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			Cabecera cabecera = simulacion.getCabeceras()[0];
			sapConfirmacion.setBudat(cabecera.getBudat());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBukrs());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr(cabecera.getXblnr());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBlart());
			sapConfirmacion.setGjahr(cabecera.getMonat());
			sapConfirmacion.setMsgv1(msg);
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXblnr()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	 //******************** QUITAR METODO 
	public SapConfirmacionLogDTO saveSapConfirmacionLogNuevo(ZFISIMULAPOLIZAPROASS  simulacion, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			
			ZFISIMULAPOLIZAPROASS.TCABECERA tcabecera  = simulacion.getTCABECERA();
			List<ZFISIMULCAMPC> cabeceras = tcabecera.getItem();
			ZFISIMULCAMPC cabecera =  cabeceras.get(0);

			sapConfirmacion.setBudat(cabecera.getBUDAT());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBUKRS());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr(cabecera.getXBLNR());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBLART());
			sapConfirmacion.setGjahr(cabecera.getMONAT());
			sapConfirmacion.setMsgv1(msg);
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXBLNR()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLogNuevo6_0(DTSSimulaPoliza  simulacion, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			
			//com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASS.TCABECERA tcabecera  = simulacion.getTCABECERA();
			//DTSimulaPoliza.TCABECERA  tcabecera =  (TCABECERA) simulacion.getTCABECERA();
		//	List<DTSimulaPoliza> cabeceras = tcabecera.getClass().getConstructor(null);
			  // Obtener la lista de TCABECERA desde simulacion
			 
		 	DTSSimulaPoliza.TCabeceraWrapper cabeceraWrapper = simulacion.getTcabecera();
			DTSSimulaPoliza.TCABECERA cabecera = cabeceraWrapper.getItem().get(0); 

		//	com.sap.document.sap.rfc.functions6_0.ZFISIMULCAMPC cabecera =  cabeceras.get(0);
	      //  DTSSimulaPoliza  tcabecera = cabeceras.getItem(0);

			sapConfirmacion.setBudat(cabecera.getBudat());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBukr());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr(cabecera.getXblnr());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBl());
			sapConfirmacion.setGjahr(cabecera.getMo());
			sapConfirmacion.setMsgv1(msg);
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXblnr()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog(SimulacionPeticion simulacion, ZFI_SIMULA_POLIZA_PROASSResponse response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			Cabecera cabecera = simulacion.getCabeceras()[0];
			sapConfirmacion.setBudat(cabecera.getBudat());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBukrs());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getE_RETORNO());
			sapConfirmacion.setXblnr(cabecera.getXblnr());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBlart());
			sapConfirmacion.setGjahr(cabecera.getMonat());
			sapConfirmacion.setMsgv1(response.getE_RETORNO());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXblnr()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog(SimulacionPeticion simulacion, SimularPolizaResponse response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			Cabecera cabecera = simulacion.getCabeceras()[0];
			sapConfirmacion.setBudat(cabecera.getBudat());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBukrs());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.get_return().getCodigo());
			sapConfirmacion.setXblnr(cabecera.getXblnr());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBlart());
			sapConfirmacion.setGjahr(cabecera.getMonat());
			sapConfirmacion.setMsgv1(response.get_return().getCodigoDesc());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXblnr()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLogNuevo6_0(com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASS simulacion, com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASSResponse response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			
			com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASS.TCABECERA tcabecera  = simulacion.getTCABECERA();
			List<com.sap.document.sap.rfc.functions6_0.ZFISIMULCAMPC> cabeceras = tcabecera.getItem();
			com.sap.document.sap.rfc.functions6_0.ZFISIMULCAMPC cabecera =  cabeceras.get(0);
			
			sapConfirmacion.setBudat(cabecera.getBUDAT());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBUKRS());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getERETORNO());
			sapConfirmacion.setXblnr(cabecera.getXBLNR());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBLART());
			sapConfirmacion.setGjahr(cabecera.getMONAT());
			sapConfirmacion.setMsgv1(response.getEMENSAJE());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXBLNR()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	

	public SapConfirmacionLogDTO saveSapConfirmacionLogNuevo(ZFISIMULAPOLIZAPROASS simulacion, ZFISIMULAPOLIZAPROASSResponse response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			
			ZFISIMULAPOLIZAPROASS.TCABECERA tcabecera  = simulacion.getTCABECERA();
			List<ZFISIMULCAMPC> cabeceras = tcabecera.getItem();
			ZFISIMULCAMPC cabecera =  cabeceras.get(0);
			
			sapConfirmacion.setBudat(cabecera.getBUDAT());
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr(cabecera.getBUKRS());
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getERETORNO());
			sapConfirmacion.setXblnr(cabecera.getXBLNR());
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart(cabecera.getBLART());
			sapConfirmacion.setGjahr(cabecera.getMONAT());
			sapConfirmacion.setMsgv1(response.getEMENSAJE());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("");
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(extractNumRef(cabecera.getXBLNR()));
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog(ContaFile contaFile, String username, ZFI_REGISTRA_POLIZA_PROASSET registrarPoliza, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1("No. Cabeceras " + registrarPoliza.getI_TCABEC());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog(ContaFile contaFile, String username, RegistrarPoliza registrarPoliza, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1("No. Cabeceras " + registrarPoliza.getCabeceras());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLogNuevo(ContaFile contaFile, String username, ZFIREGISTRAPOLIZAPROASSET registrarPoliza, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1("No. Cabeceras " + registrarPoliza.getITCABEC().length());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLogNuevo6_0(ContaFile contaFile, String username, com.sap.document.sap.rfc.functions6_0.ZFIREGISTRAPOLIZAPROASSET registrarPoliza, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno("0");
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1("No. Cabeceras " + registrarPoliza.getITCABEC().length());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul("");
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog(ContaFile contaFile, String username, ZFI_REGISTRA_POLIZA_PROASSET registrarPoliza, ZFI_REGISTRA_POLIZA_PROASSETResponse response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getE_CODRET());
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1(response.getE_CODRET());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul(""); 
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public SapConfirmacionLogDTO saveSapConfirmacionLog6_0(ContaFile contaFile, String username, com.sap.document.sap.rfc.functions6_0.ZFIREGISTRAPOLIZAPROASSET registrarPoliza, com.sap.document.sap.rfc.functions6_0.ZFIREGISTRAPOLIZAPROASSETResponse response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getECODRET());
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1(response.getECODRET());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul(""); 
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	public SapConfirmacionLogDTO saveSapConfirmacionLog(ContaFile contaFile, String username, RegistrarPoliza registrarPoliza, RegistrarPolizaResponseE response, String msg){
		SapConfirmacionLogDTO sapConfirmacion = null;
		try{
			sapConfirmacion = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getRegistrarPolizaResponse().get_return().getCodigo());
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1(response.getRegistrarPolizaResponse().get_return().getCodigoDesc());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul(""); 
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
		return sapConfirmacion;
	}
	
	public void saveSapConfirmacionLogNuevo(ContaFile contaFile, String username, ZFIREGISTRAPOLIZAPROASSET registrarPoliza, ZFIREGISTRAPOLIZAPROASSETResponse response, String msg){
		try{
			SapConfirmacionLogDTO sapConfirmacion  = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(response.getECODRET());
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1(response.getEMSGV1());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul(""); 
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
	}
	

	public void saveSapConfirmacionLogNuevo6_0(ContaFile contaFile, String username, com.sap.document.sap.rfc.functions6_0.ZFIREGISTRAPOLIZAPROASSET registrarPoliza,  Map<String,String> respuestaSap, String msg){
		try{
			SapConfirmacionLogDTO sapConfirmacion  = new SapConfirmacionLogDTO();
			Date now = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			sapConfirmacion.setBudat(sdf.format(contaFile.getDateFile()));
			sapConfirmacion.setTipoConfirmacion("AU");
			sapConfirmacion.setFechaRegistro(now);
			sapConfirmacion.setBuksr("");
			sapConfirmacion.setMensaje(msg);
			sapConfirmacion.setRetorno(respuestaSap.get("codRet").toString());
			sapConfirmacion.setXblnr("");
			sapConfirmacion.setBelnr("");
			sapConfirmacion.setBlart("");
			sapConfirmacion.setGjahr("");
			sapConfirmacion.setMsgv1( respuestaSap.get("msgv1").toString());
			sapConfirmacion.setGjahrAnul("");
			sapConfirmacion.setMsgv1Anul("User: " + username);
			sapConfirmacion.setBelnrAnul(""); 
			sapConfirmacion.setNumRef(0);
			sapConfirmacionLogRepository.save(sapConfirmacion);
		}catch (Exception e){
			LOGGER.error("Error al guardar el log de comunicacion ws sap", e);
		}
	}
	
	private int extractNumRef(String xblnr){
		return Integer.parseInt(xblnr.substring(0, 3));
	}
	
	

}
