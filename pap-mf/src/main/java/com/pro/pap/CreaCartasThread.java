package com.pro.pap;

import java.util.List;

public class CreaCartasThread extends Thread {
	
	private List<String> lstIdPortafolioMovimiento ; 
	
	
	public List<String> getLstIdPortafolioMovimiento() {
		return lstIdPortafolioMovimiento;
	}
	public void setLstIdPortafolioMovimiento(List<String> lstIdPortafolioMovimiento) {
		this.lstIdPortafolioMovimiento = lstIdPortafolioMovimiento;
	}
	CreaCartasThread ( List<String> lstIdPortafolioMovimiento ) {
		this.setLstIdPortafolioMovimiento(lstIdPortafolioMovimiento);
				
	}
	public void run () {
		for(String id : this.getLstIdPortafolioMovimiento()) {
			CartasConfirmacion cc = new CartasConfirmacion();
			cc.setIdPortafolioMovimiento(Long.parseLong(id));
			cc.start();
		}
		
	}

}
