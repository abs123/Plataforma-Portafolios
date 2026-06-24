package com.pro.pap.services.conta;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.beans.conta.CifraControlDTO;
import com.pro.pap.beans.conta.CifraControlLogDTO;
import com.pro.pap.beans.conta.SummaryDetail;
import com.pro.pap.repositories.conta.CifraControlLogRepository;
import com.pro.pap.repositories.conta.CifraControlRepository;

@Service
public class CifraControlService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(CifraControlService.class);
	
	@Autowired
	CifraControlRepository cifraControlRepository;
	
	@Autowired
	CifraControlLogRepository cifraControlLogRepository;
	
	public List<CifraControlDTO> getCifrasControl(String date, String source, String claveSap){
		List<CifraControlDTO> cifras = cifraControlRepository.findByFechaContableAndSourceAndClaveSap(date, source, claveSap);
		return cifras;
	}
	
	public List<CifraControlDTO> getCifrasControl(Date date, String source, String claveSap){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		List<CifraControlDTO> cifras = cifraControlRepository.findByFechaContableAndSourceAndClaveSap(sdf.format(date), source, claveSap);
		return cifras;
	}
	
	@Transactional
	public void saveCifrasControl(List<CifraControlDTO> cifrasControl, Date date, String source, String claveSap) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		saveCifrasControl(cifrasControl, sdf.format(date), source, claveSap);
	}
	
	@Transactional
	public void saveCifrasControl(List<CifraControlDTO> cifrasControl, String date, String source, String claveSap) throws Exception{
		try{
			cifraControlRepository.deleteByFechaContableAndSourceAndClaveSap(date, source, claveSap);
			cifraControlRepository.save(cifrasControl);
			saveCifrasControlLog(cifrasControl);
		}catch(Exception e){
			LOGGER.error("Error al guardar en cifraControl.", e);
			throw e;
		}
	}
	
	@Transactional
	private void saveCifrasControlLog(List<CifraControlDTO> cifrasControl) throws Exception{
		try{
			for(CifraControlDTO cifra : cifrasControl){
				CifraControlLogDTO cifraLog = new CifraControlLogDTO();
				BeanUtils.copyProperties(cifra, cifraLog);
				cifraControlLogRepository.save(cifraLog);
			}
		}catch(Exception e){
			LOGGER.error("Error al guardar en cifraControlLog.", e);
		}
	}
	
	public List<SummaryDetail> getCargosAbonos(List<CifraControlDTO> listCifrasControl) {
		List<SummaryDetail> cargosAbonos = new ArrayList<SummaryDetail>();
		
		if(listCifrasControl.size() > 0){
			SummaryDetail cargos = new SummaryDetail("Total Cargos");
			SummaryDetail abonos = new SummaryDetail("Total Abonos");
			SummaryDetail diferencia = new SummaryDetail("Diferencia", null, 0d);
			
			for(CifraControlDTO cifra : listCifrasControl){
				cargos.addAmount(cifra.getCargo());
				cargos.addQty(cifra.getNumcargos());
				abonos.addAmount(cifra.getAbono());
				abonos.addQty(cifra.getNumabonos());
			}
			
			diferencia.setAmount(Math.abs(cargos.getAmount().doubleValue() - abonos.getAmount().doubleValue()));
			cargosAbonos.add(cargos);
			cargosAbonos.add(abonos);
			cargosAbonos.add(diferencia);
		}
		
		return cargosAbonos;
	}
	
}
