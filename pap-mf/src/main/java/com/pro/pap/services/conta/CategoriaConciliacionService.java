package com.pro.pap.services.conta;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.vo.CategoriaConciliacion;
import com.pro.pap.mercados.vo.Conciliacion;
import com.pro.pap.repositories.conta.CategoriaConciliacionRepository;

@Service
public class CategoriaConciliacionService{
	
	@Autowired
	private CategoriaConciliacionRepository categoriaConciliacionRepository;
	
	public List<CategoriaConciliacion> getAllCategoriaConciliacion(){
		return categoriaConciliacionRepository.findAll();
	}
	
	public CategoriaConciliacion findCategory4Conciliacion(Conciliacion conciliacion, List<CategoriaConciliacion> listCategories){
		CategoriaConciliacion catRet = new CategoriaConciliacion();
		catRet.setCategoria("OTROS");
		catRet.setGrupoOrden(99);
		catRet.setMayorF(conciliacion.getMayorInfo());
		catRet.setReglaOper("++");
		for(CategoriaConciliacion cat : listCategories){
			if(conciliacion.getMayorInfo().equals(cat.getMayorF())){
				catRet = cat;
				break;
			}
		}
		return catRet;
	}
	
}
