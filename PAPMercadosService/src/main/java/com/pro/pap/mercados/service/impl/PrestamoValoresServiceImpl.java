package com.pro.pap.mercados.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.PrestamoValoresRepository;
import com.pro.pap.mercados.entity.PortafolioContrapartes;
import com.pro.pap.mercados.entity.PrestamoValores;
import com.pro.pap.mercados.service.PortafolioContrapartesService;
import com.pro.pap.mercados.service.PrestamoValoresService;
import com.pro.pap.mercados.service.util.FormatUtil;

@Service
public class PrestamoValoresServiceImpl implements PrestamoValoresService {
	
	@Autowired
	PrestamoValoresRepository prestamoValoresRepository;
	
	@Autowired
	PortafolioContrapartesService portafolioContrapartesService;

	private final static Logger LOGGER = LoggerFactory.getLogger(PrestamoValoresServiceImpl.class);

	@Override
	public PrestamoValores findById(Long id) {
		return prestamoValoresRepository.findOne(id);
	}
	
	@Override
	public PrestamoValores findByIdCrims(Long idCrims) {
		return prestamoValoresRepository.findByIdCrims(idCrims);
	}

	@Override
	public PrestamoValores save(PrestamoValores prestamoValores) {
		return prestamoValoresRepository.save(prestamoValores);
	}
	
	@Override
	public void delete(PrestamoValores prestamoValores) {
		prestamoValoresRepository.delete(prestamoValores);
	}

	@Override
	public List<PrestamoValores> findByFechaOperacion(Date fechaOperacion) {
		List<String> status = new ArrayList<>();
		status.add("CONTRAPARTE");
		return prestamoValoresRepository.findByFechaOperacionAndStatusNotIn(fechaOperacion,status);
	}

	@Override
	public List<PrestamoValores> findByFechaOperacionAndStatus(Date fechaOperacion, String status) {
		return prestamoValoresRepository.findByFechaOperacion(fechaOperacion);
	}
	
	@Override
	public List<PrestamoValores> updateStatus(List<Long> ids, String status) {
		List<PrestamoValores> prestamos = prestamoValoresRepository.findByIdIn(ids);
		for(PrestamoValores prestamo : prestamos){
			prestamo.setStatus(status);
		}
		prestamos = prestamoValoresRepository.save(prestamos);
		return prestamos;
	}
	
	@Override
	public List<PrestamoValores> findAllEnvioCovafPrestamoValores(Date fechaOperacion) {
		List<String> status = new ArrayList<>();
		status.add("CONTRAPARTE");
		return prestamoValoresRepository.findByFechaOperacionAndStatusNotIn(fechaOperacion,status);
	}
	
	@Override
	public byte[] createCustodioFile(String idsStr) {
		
		String[] arrIdsStr = idsStr.split(",");
		List<Long> ids = new ArrayList<Long>();
		
		for(String str : arrIdsStr){
			if(str.length() > 0){
				ids.add(Long.parseLong(str));
			}
		}
		
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");

		List<PrestamoValores> prestamos = prestamoValoresRepository.findByIdIn(ids);
		PortafolioContrapartes portafolioContrapartes;
		String cad = "";
		for(PrestamoValores prestamo : prestamos){
			LOGGER.info("prestamo.getContraparte()=" + prestamo.getContraparte() + " prestamo.getClavePortafolio()=" + prestamo.getClavePortafolio());
			portafolioContrapartes = portafolioContrapartesService.findByIdCrimsAndCvePortafolio(prestamo.getContraparte(), prestamo.getClavePortafolio());
			
			//Seccion 1A
			cad += "{1A:F01:542:" + sdf.format(prestamo.getFechaOperacion()) + ":" + prestamo.getIdCrims() + "}";
			//Seccion 2A
			cad += "{2A:A::40032203::P:" + sdf.format(prestamo.getFechaOperacion()) + ":" + sdf.format(prestamo.getFechaLiquidacion()) + ":" + portafolioContrapartes.getIdCustodio() + "}"; // validar el contrato garantias/prestamo
			//Seccion 3A
			cad += "{3A:" + prestamo.getTipoValor() + ":" + prestamo.getEmisora() + ":" + prestamo.getSerie() + ":::" + prestamo.getTitulos().longValue() + ":" + FormatUtil.formatNumber(prestamo.getPrecio(), 4, 8, true) + "}";
			//Seccion 3PV
			cad += "{3PV:" + FormatUtil.formatNumber(prestamo.getTasa(), 3, 4, true) + ":" + getDifferenceDays(prestamo.getFechaLiquidacion(), prestamo.getFechaVencimiento()) + ":" + sdf.format(prestamo.getFechaVencimiento()) + ":" + FormatUtil.formatNumber(prestamo.getAforo(), 3, 4, true) + ":}";//validar tasa, referencias garantias
			//Seccion 5A
			cad += "{5A:GENERADO DESDE PAP}\r\n";
			
		}
		
		return cad.getBytes();
	}
	
	private Long getDifferenceDays(Date d1, Date d2) {
	    long diff = d2.getTime() - d1.getTime();
	    return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
	}
	
}
