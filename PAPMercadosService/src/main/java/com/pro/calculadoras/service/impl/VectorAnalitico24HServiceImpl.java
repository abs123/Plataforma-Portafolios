package com.pro.calculadoras.service.impl;
 
import java.util.ArrayList; 
import java.util.List; 

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.VectorAnalitico24HDao;
import com.pro.calculadoras.entity.VectorAnalitico24H; 
import com.pro.calculadoras.service.VectorAnalitico24HService; 
import com.pro.calculadoras.vo.VectorAnalitico24HVO; 
  

@Service
public class VectorAnalitico24HServiceImpl implements VectorAnalitico24HService {
	
	private static final Logger logger = LoggerFactory.getLogger(VectorAnalitico24HServiceImpl.class);
 	
	@Autowired
	VectorAnalitico24HDao vectorAnalitico24HDao;
  
	
	@Override
	public List<VectorAnalitico24HVO> getListVectorAnalitico(String tasa, String moneda, String fechaini, String fechafin, String calificacion){
		 
		List<VectorAnalitico24HVO> list24VO = new ArrayList<VectorAnalitico24HVO>();
		List<VectorAnalitico24H> list = vectorAnalitico24HDao.findListVectorAnalitico(tasa,moneda,fechaini,fechafin,calificacion);
		  

			for (VectorAnalitico24H vector24H : list) {
				VectorAnalitico24HVO vectorVO = new VectorAnalitico24HVO();
				vectorVO.setSobretasaProm(vector24H.getSobretasaProm());
				vectorVO.setFechaArchivo(vector24H.getFechaArchivo());
				vectorVO.setSobretasaMax(vector24H.getSobretasaMax());
				vectorVO.setSobretasaMin(vector24H.getSobretasaMin());


				list24VO.add(vectorVO);
			}

		return list24VO;
	}
	

}
