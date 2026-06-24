package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.MejorEjecucionDAO;
import com.pro.pap.mercados.entity.MejorEjecucion;
import com.pro.pap.mercados.entity.MejorEjecucionPK;
import com.pro.calculadoras.service.MejorEjecucionService;
import com.pro.pap.mercados.vo.MejorEjecucionPKVO;
import com.pro.pap.mercados.vo.MejorEjecucionVO;

@Service
public class MejorEjecucionServiceImpl implements MejorEjecucionService {
	private static final Logger LOGGER = LoggerFactory.getLogger(MejorEjecucionServiceImpl.class);
	@Autowired
	private MejorEjecucionDAO mejorEjecucionDAO;

	@Override
	public MejorEjecucionVO guardar(MejorEjecucionVO mejorEjecucionVO) {

		MejorEjecucion mejorEjecucion = voToEntity(mejorEjecucionVO);

		try {

			mejorEjecucionDAO.guardar(mejorEjecucion);

			return mejorEjecucionVO;

		} catch (Exception e) {

			LOGGER.error(e.toString());

			return null;
		}

	}
	
	
	@Override
	public boolean borrarPorFecha(MejorEjecucionVO mejorEjecucionVO){
		
		MejorEjecucion mejorEjecucion = voToEntity(mejorEjecucionVO);
		
		return mejorEjecucionDAO.borrarPorFecha(mejorEjecucion);
		
		
		

	}
	
	
	@Override
	public MejorEjecucionVO getByIdPortafolioMovimiento(Integer idPortafolioMovimiento){
		MejorEjecucion mejor = mejorEjecucionDAO.getByIdPortafolioMovimiento(idPortafolioMovimiento);
		MejorEjecucionVO mejorEjecucionVO = entityToVO(mejor);
		return mejorEjecucionVO;
		
	}

	@Override
	public List<MejorEjecucionVO> getByFechaOperacion(MejorEjecucionVO mejorEjecucionVO) {

		MejorEjecucion mejorEjecucion = voToEntity(mejorEjecucionVO);

		List<MejorEjecucion> mejorEjecucionList = mejorEjecucionDAO.getByFechaOperacion(mejorEjecucion);
		List<MejorEjecucionVO> mejorEjecucionVOList = null;

		if (mejorEjecucionList.size() > 0) {
			mejorEjecucionVOList = new ArrayList<MejorEjecucionVO>();

			for (MejorEjecucion mejorEjecucionObj : mejorEjecucionList) {

				MejorEjecucionVO mejorEjecucionVo = entityToVO(mejorEjecucionObj);
				mejorEjecucionVOList.add(mejorEjecucionVo);

			}
		}

		return mejorEjecucionVOList;

	}

	// utilidad
	public MejorEjecucionVO entityToVO(MejorEjecucion mejorEjecucion) {

		MejorEjecucionPKVO mejorEjecucionPKVO = new MejorEjecucionPKVO();
		MejorEjecucionVO mejorEjecucionVO = new MejorEjecucionVO();

		mejorEjecucionPKVO.setFechaOperacion(mejorEjecucion.getMejorEjecucionPK().getFechaOperacion());
		mejorEjecucionPKVO.setIdPortaFolioMovimiento(mejorEjecucion.getMejorEjecucionPK().getIdPortafolioMovimiento());
		mejorEjecucionPKVO.setiDcrims(mejorEjecucion.getMejorEjecucionPK().getiDcrims());
		mejorEjecucionVO.setDesviacion(mejorEjecucion.getDesviacion());
		mejorEjecucionVO.setEmisora(mejorEjecucion.getEmisora());

		mejorEjecucionVO.setMejorEjecucionPK(mejorEjecucionPKVO);
		mejorEjecucionVO.setObservacion(mejorEjecucion.getObservacion());
		mejorEjecucionVO.setPrecioActual(mejorEjecucion.getPrecioActual());
		mejorEjecucionVO.setPrecioAnterior(mejorEjecucion.getPrecioAnterior());
		mejorEjecucionVO.setPrecioMaximo(mejorEjecucion.getPrecioMaximo());
		mejorEjecucionVO.setPrecioMinimo(mejorEjecucion.getPrecioMinimo());
		mejorEjecucionVO.setRango(mejorEjecucion.getRango());
		mejorEjecucionVO.setSerie(mejorEjecucion.getSerie());
		mejorEjecucionVO.setTipoMovimeinto(mejorEjecucion.getTipoMovimeinto());
		mejorEjecucionVO.setTipoValor(mejorEjecucion.getTipoValor());
		mejorEjecucionVO.setPrecioPromedio(mejorEjecucion.getPrecioPromedio());
		return mejorEjecucionVO;

	}

	// utilidad
	public MejorEjecucion voToEntity(MejorEjecucionVO mejorEjecucionVO) {

		MejorEjecucionPK mejorEjecucionPK = new MejorEjecucionPK();
		MejorEjecucion mejorEjecucion = new MejorEjecucion();

		mejorEjecucionPK.setFechaOperacion(mejorEjecucionVO.getMejorEjecucionPK().getFechaOperacion());
		mejorEjecucionPK.setIdPortafolioMovimiento(mejorEjecucionVO.getMejorEjecucionPK().getIdPortaFolioMovimiento());
		mejorEjecucionPK.setiDcrims(mejorEjecucionVO.getMejorEjecucionPK().getiDcrims());
		
		mejorEjecucion.setDesviacion(mejorEjecucionVO.getDesviacion());

		
		mejorEjecucion.setMejorEjecucionPK(mejorEjecucionPK);
		mejorEjecucion.setObservacion(mejorEjecucionVO.getObservacion());
		mejorEjecucion.setPrecioActual(mejorEjecucionVO.getPrecioActual());
		mejorEjecucion.setPrecioAnterior(mejorEjecucionVO.getPrecioAnterior());
		mejorEjecucion.setPrecioMaximo(mejorEjecucionVO.getPrecioMaximo());
		mejorEjecucion.setPrecioMinimo(mejorEjecucionVO.getPrecioMinimo());
		mejorEjecucion.setRango(mejorEjecucionVO.getRango());
		mejorEjecucion.setSerie(mejorEjecucionVO.getSerie());
		mejorEjecucion.setTipoMovimeinto(mejorEjecucionVO.getTipoMovimeinto());
		mejorEjecucion.setTipoValor(mejorEjecucionVO.getTipoValor());
		mejorEjecucion.setPrecioPromedio(mejorEjecucionVO.getPrecioPromedio());
		mejorEjecucion.setEmisora(mejorEjecucionVO.getEmisora());
		return mejorEjecucion;

	}

}
