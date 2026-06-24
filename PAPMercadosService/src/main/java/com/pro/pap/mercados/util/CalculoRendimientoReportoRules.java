package com.pro.pap.mercados.util;

import java.util.List;

import com.pro.calculadoras.vo.Cartera24HVO;
import com.pro.calculadoras.vo.DerechosAplicadosVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public class CalculoRendimientoReportoRules {
	
	private List<Cartera24HVO> registrosCarteraT;
	private List<Cartera24HVO> registrosCarteraTmenos1;
	private List<DerechosAplicadosVO> derechosAplicadosVO;
	private List<PortafolioMovimientoVO> portafolioMovimientoVO;
	
	private Double valorRazonableTmenos1 = 0.0;
	private Double CRT1 = 0.0;
	private Double valorRazonableT1 =0.0;
	private Double vencimientoT1  = 0.0;
	private Double numerador  = 0.0;
	private Double denominador = 0.0;
	private Double rendimiento = 0.0;

	
	
	public CalculoRendimientoReportoRules(List<Cartera24HVO> registrosCarteraT,
			List<Cartera24HVO> registrosCarteraTmenos1, List<DerechosAplicadosVO> derechosAplicadosVO,
			List<PortafolioMovimientoVO> portafolioMovimientoVO) {
		super();
		this.registrosCarteraT = registrosCarteraT;
		this.registrosCarteraTmenos1 = registrosCarteraTmenos1;
		this.derechosAplicadosVO = derechosAplicadosVO;
		this.portafolioMovimientoVO = portafolioMovimientoVO;
		
		this.calcularValorRazonableTmenos1();
		this.calcularCRT1();
		this.calcularValorRazonableT();
		this.calcularVencimientoT1();
		this.calcularNumerador();
		this.calcularDenominador();
		this.calcularRendimiento();
		
	}
	
	
	public Double calcularValorRazonableTmenos1(){
		
		 valorRazonableTmenos1 = 0.0;
		 
		for(Cartera24HVO arg0 : registrosCarteraTmenos1){
			if(arg0.getTipoInver().contentEquals("R")){
				this.valorRazonableTmenos1 += arg0.getValorRazonable();
			}
		}
		
		
		return this.valorRazonableTmenos1;
	}
	
	public Double calcularCRT1(){
		CRT1 = 0.0;
		
		for(PortafolioMovimientoVO agr0:portafolioMovimientoVO){
			if(agr0.getTipoMovimiento().contentEquals("CR") ){
				this.CRT1 += agr0.getMontoSucio();
			}
		}
		
		return this.CRT1;
	}
	
	public Double calcularValorRazonableT(){
		valorRazonableT1 =0.0;
		for(Cartera24HVO arg0 : registrosCarteraT){
			if(arg0.getTipoInver().contentEquals("R")){
				this.valorRazonableT1 += arg0.getValorRazonable();
			}
		}
		return this.valorRazonableT1;
	}
	
	
	
	public Double calcularVencimientoT1(){
		 vencimientoT1  = 0.0;
		for(DerechosAplicadosVO arg0 : derechosAplicadosVO){
			 if(arg0.getDerecho().contentEquals("VENCIMIENTO")){
				 this.vencimientoT1 += arg0.getImporteBruto();
			 }
		}
		
		return this.vencimientoT1;
	}
	
	
	public Double calcularNumerador(){
		numerador  = 0.0;
		  this.numerador  = calcularValorRazonableT() + calcularVencimientoT1();
		  
		  return this.numerador;
	}
	
	
	public Double calcularDenominador(){
		this.denominador = 0.0;
		this.denominador  = this.calcularValorRazonableTmenos1() + this.calcularCRT1();
		
		return this.denominador;
	}
	
	
	public Double calcularRendimiento(){
		this.rendimiento = 0.0;
		this.rendimiento  = (this.calcularNumerador()/this.calcularDenominador()-1);
		return this.rendimiento;
	}
	
	
	
	

	
}
