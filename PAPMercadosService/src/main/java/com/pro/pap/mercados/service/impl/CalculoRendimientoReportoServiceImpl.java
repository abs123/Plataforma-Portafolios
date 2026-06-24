package com.pro.pap.mercados.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.CalculoRendimientoReportoDAO;
import com.pro.pap.mercados.entity.CalculoRendimientoReporto;
import com.pro.pap.mercados.service.CalculoRendimientoReportoService;
import com.pro.pap.mercados.vo.CalculoRendimientoReportoVO;

@Service
public class CalculoRendimientoReportoServiceImpl implements CalculoRendimientoReportoService {
	
	@Autowired
	private CalculoRendimientoReportoDAO calucloRendimientoReporto;
	
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
	
	@Override
	public void truncate(java.util.Date fecha){
		calucloRendimientoReporto.truncate(formatter.format(fecha));
	}
	@Override
	public List<CalculoRendimientoReportoVO> getAll(java.util.Date fecha){
		
		List<CalculoRendimientoReporto> listCalculoRendimientoReporto = calucloRendimientoReporto.getAll(formatter.format(fecha));
		List<CalculoRendimientoReportoVO> result = null;
		
		if(listCalculoRendimientoReporto.size() > 0 ){
			result = new ArrayList<CalculoRendimientoReportoVO>();
			for (CalculoRendimientoReporto calculoRendimientoReporto : listCalculoRendimientoReporto) {
				 CalculoRendimientoReportoVO calculoRendimientoReportoVO = new CalculoRendimientoReportoVO();
				 
				 BeanUtils.copyProperties(calculoRendimientoReporto,calculoRendimientoReportoVO);
				 
				 result.add(calculoRendimientoReportoVO);
				 
			}
		}
		
		
		return result;

		
	}
	
	@Override
	public void guardar( CalculoRendimientoReportoVO  calculoRendimientoReportoVO){
		
		CalculoRendimientoReporto calculoRendimientoReporto = new CalculoRendimientoReporto();
		BeanUtils.copyProperties(calculoRendimientoReportoVO, calculoRendimientoReporto);
		
		calucloRendimientoReporto.guardar(calculoRendimientoReporto);
	}

}
