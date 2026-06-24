package com.pro.pap.mercados.service.util;

import java.util.Comparator;

import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public class ConciliacionComparator implements Comparator<ConciliacionCarteraVO> {

	@Override
	public int compare(ConciliacionCarteraVO paramT1, ConciliacionCarteraVO paramT2) {

		if(paramT1.toString().compareTo(paramT2.toString())==0){
			if(paramT1.getTitulos() == null)
				paramT1.setTitulos(0d) ;
			if(paramT2.getTitulos() == null)
				paramT2.setTitulos(0d) ;
			return paramT2.getTitulos().compareTo(paramT1.getTitulos());
		}
		return paramT1.toStringCompare().compareTo(paramT2.toStringCompare());
	}

}
