package com.pro.pap.mercados.service.impl;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.GarantiaPrestamoValoresRepository;
import com.pro.pap.mercados.dao.PapParametrosSistemaDAO;
import com.pro.pap.mercados.dao.PrestamoValoresRepository;
import com.pro.pap.mercados.entity.GarantiaPrestamoValores;
import com.pro.pap.mercados.entity.PrestamoValores;
import com.pro.pap.mercados.service.GarantiaPrestamoValoresService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;

@Service
public class GarantiaPrestamoValoresServiceImpl implements GarantiaPrestamoValoresService {

	@Autowired
	GarantiaPrestamoValoresRepository garantiaPrestamoValoresRepository;
	
	@Autowired
	PrestamoValoresRepository prestamoValoresRepository;

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;
	
	@Override
	public GarantiaPrestamoValores findById(Long id) {
		return garantiaPrestamoValoresRepository.findOne(id);
	}

	@Override
	public List<GarantiaPrestamoValores> save(List<GarantiaPrestamoValores> garantias) {
		return garantiaPrestamoValoresRepository.save(garantias);
	}

	@Override
	public List<GarantiaPrestamoValores> findAllVigentes() {
		return garantiaPrestamoValoresRepository.findByVigente(true);
	}

	@Override
	public List<GarantiaPrestamoValores> findAll() {
		return garantiaPrestamoValoresRepository.findAll();
	}

	@Override
	@Transactional
	public void deleteAllTemp() {
		garantiaPrestamoValoresRepository.deleteByStatus("TEMPORAL");
	}

	@Override
	public List<GarantiaPrestamoValores> findAllVigentesAndStatus(boolean vigente, String status) {
		return garantiaPrestamoValoresRepository.findByVigenteAndStatus(vigente, status);
	}

	@Override
	public List<GarantiaPrestamoValores> findAllByStatus(String status) {
		return garantiaPrestamoValoresRepository.findByStatus(status);
	}

	@Override
	public List<PrestamoValores> findGrarantiasWithPrestamoParent(String status) {
		List<Long> listIdCrims = findDistinctIdCrimsPrestamoValoresByStatus(status);
		List<PrestamoValores> prestamos = prestamoValoresRepository.findByIdCrimsIn(listIdCrims);
		for(PrestamoValores prestamo : prestamos){
			prestamo.setGarantiasPrestamoValores(garantiaPrestamoValoresRepository.findByStatusAndIdCrimsPrestamoValores(status, prestamo.getIdCrims()));
		}
		return prestamos;
	}
	
	private List<Long> findDistinctIdCrimsPrestamoValoresByStatus(String status) {
		List<Object> listIdCrims = garantiaPrestamoValoresRepository.findDistinctIdCrimsPrestamoValoresByStatus(status);
		List<Long> list = new ArrayList<Long>();
		for(Object obj : listIdCrims){
			if(obj instanceof BigInteger){
				list.add(((BigInteger) obj).longValue());
			}
		}
		return list;
	}

	@Override
	@Transactional
	public void confirmGarantias() {
		List<GarantiaPrestamoValores> garantiasArchivo = garantiaPrestamoValoresRepository.findByStatus("TEMPORAL");
		List<GarantiaPrestamoValores> garantiasParaVencer = garantiaPrestamoValoresRepository.findByVigente(true);
		Date fechaSistema = papParametrosSistemaService.getFechaSistema();
		List<GarantiaPrestamoValores> garantiasUpdate = new ArrayList<GarantiaPrestamoValores>();
		boolean found;
		
		for(GarantiaPrestamoValores ga : garantiasArchivo){
			found = false;
			
			for(int x=0; x < garantiasParaVencer.size(); x++){
				GarantiaPrestamoValores gv = garantiasParaVencer.get(x);
				if(ga.matches(gv)){
					garantiasParaVencer.remove(x);
					found = true;
					break;
				}
			}
			
			if(!found){
				ga.setFechaAlta(fechaSistema);
				ga.setVigente(true);
				ga.setStatus("CONFIRMADA");
				garantiasUpdate.add(ga);
			}
			
		}
		
		for(GarantiaPrestamoValores g : garantiasParaVencer){
			g.setFechaBaja(fechaSistema);
			g.setVigente(false);
			g.setStatus("CANCELADA");
			garantiasUpdate.add(g);
		}
		
		garantiaPrestamoValoresRepository.save(garantiasUpdate);
		garantiaPrestamoValoresRepository.deleteByStatus("TEMPORAL");
		
	}

	@Override
	public List<GarantiaPrestamoValores> findAllEnvioCovafGarantiaPrestamoValores(Date fechaOperacion) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS" );
		Date fechaIni = sdf2.parse(sdf.format(fechaOperacion) + " 00:00:00.000");
		Date fechaFin = sdf2.parse(sdf.format(fechaOperacion) + " 23:59:59.999");
		List<GarantiaPrestamoValores> garantias = garantiaPrestamoValoresRepository.findByVigenteAndStatusAndFechaAltaBetween(true, "CONFIRMADA", fechaIni, fechaFin);
		garantias.addAll(garantiaPrestamoValoresRepository.findByVigenteAndFechaBajaBetween(false, fechaIni, fechaFin));
		return garantias;
	}

}
