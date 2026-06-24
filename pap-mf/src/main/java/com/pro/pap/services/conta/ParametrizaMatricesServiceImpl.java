package com.pro.pap.services.conta;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.MatrizTipoValorDAO;
import com.pro.calculadoras.dao.MatrizTipoValorJPA;
import com.pro.calculadoras.model.MatrizTipoValor;
import com.pro.calculadoras.vo.MatrizTipoValorVO;
import com.pro.pap.mercados.service.ParametrizaMatricesService;

@Service
public class ParametrizaMatricesServiceImpl implements ParametrizaMatricesService {

	@Autowired
	MatrizTipoValorDAO mtrizTipoValorDAO;
	
	@Autowired 
	MatrizTipoValorJPA mtrizTipoValorJPA;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ParametrizaMatricesServiceImpl.class);


	
	@Override
	public List<MatrizTipoValorVO> getmatrices() {
		List<MatrizTipoValorVO> listaMAtrizVO = new ArrayList<MatrizTipoValorVO>();
		List<MatrizTipoValor> lista = mtrizTipoValorDAO.getMatrizTipoValor();
		if(lista != null && lista.size() > 0){
			for(MatrizTipoValor lsitaMatriz: lista){
				MatrizTipoValorVO porta = new MatrizTipoValorVO(); 
				BeanUtils.copyProperties(lsitaMatriz, porta);
				
				listaMAtrizVO.add(porta);
			}
		}
 
		return listaMAtrizVO;
	}
 
	@Override
	public void updatematrices(MatrizTipoValorVO matrizTipoValorVO) {
		LOGGER.info("entro a guardar:  " + matrizTipoValorVO.toString());
		if (matrizTipoValorVO != null) {
			MatrizTipoValor matrizTipoValor = new MatrizTipoValor() ;
			BeanUtils.copyProperties(matrizTipoValorVO, matrizTipoValor);
			mtrizTipoValorJPA.save(matrizTipoValor);
			
		}
	}
	
	
	@Override
	public void guardarMatriz(MatrizTipoValorVO matrizTipoValorVO) {
		LOGGER.info("entro a guardar");
		if (matrizTipoValorVO != null) {
			MatrizTipoValor matrizTipoValor = new MatrizTipoValor() ;
			BeanUtils.copyProperties(matrizTipoValorVO, matrizTipoValor);
			mtrizTipoValorJPA.save(matrizTipoValor);
			
		}
	}

	

}
