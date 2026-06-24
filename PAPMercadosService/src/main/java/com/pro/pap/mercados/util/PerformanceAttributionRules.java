package com.pro.pap.mercados.util;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.Predicate;
import com.pro.calculadoras.vo.Cartera24HVO;
import com.pro.calculadoras.vo.DerechosAplicadosVO;
import com.pro.pap.mercados.service.util.DerechosRulesPerformanceAttribution;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public class PerformanceAttributionRules extends  DerechosRulesPerformanceAttribution {

	private List<Cartera24HVO> registrosCarteraT;
	private List<Cartera24HVO> registrosCarteraTmenos1;
	private List<DerechosAplicadosVO> derechosAplicadosVO;
	private List<PortafolioMovimientoVO> portafolioMovimientoVO;

	private Double _valorMercadoT1;
	private Double _valorMercadoCompra;
	private Double _valorMercadoDerechosCompra;
	private Double _valorMercadoInicial;
	private Double _valorMercadoVenta;
	private Double _valorMercadoDerechosVenta;
	private Double _valorMercadoFinal;

	private Double _rendimiento;
	private Double _valorIndice;

	private Cartera24HVO instrumento;

	
    

	public PerformanceAttributionRules() {
		super();
	}

	public PerformanceAttributionRules(List<Cartera24HVO> registrosCarteraT, List<Cartera24HVO> registrosCarteraTmenos1,
			List<DerechosAplicadosVO> derechosAplicadosVO, List<PortafolioMovimientoVO> portafolioMovimientoVO,
			Cartera24HVO instrumento) {

		this.registrosCarteraT = registrosCarteraT;
		this.registrosCarteraTmenos1 = registrosCarteraTmenos1;
		this.derechosAplicadosVO = derechosAplicadosVO;
		this.portafolioMovimientoVO = portafolioMovimientoVO;
		this.instrumento = instrumento;

		valorMercadoT1();
		valorMercadoCompra();
		valorMercadoDerechosCompra();
		valorMercadoVenta();
		valorMercadoDerechosVenta();
		valorMercadoFinal();
		flujoDerechos();
		numerador();
		denominador();
		if(instrumento.getTipoInver().contentEquals("D")){
			this.aplicarReglaDerechosD(derechosAplicadosVO, instrumento);
			//this.aplicarReglaDerechosR(derechosAplicadosVO, instrumento);
		}

		rendimiento();
		valorIndice();
		
		

	}

	public Double valorMercadoT1() {

		if (instrumento.getTipoInver().contentEquals("D")) {

			Cartera24HVO res = CollectionUtils.find(this.registrosCarteraTmenos1, new Predicate<Cartera24HVO>() {
				@Override
				public boolean evaluate(Cartera24HVO o) {
					return ((Cartera24HVO) o).getTipoInver().contentEquals(instrumento.getTipoInver())
							&& ((Cartera24HVO) o).getInstrumento().contentEquals(instrumento.getInstrumento());

				}
			});

			this._valorMercadoT1 = res.getValorRazonable() != null ? res.getValorRazonable() : 0.0;

		} else {
			this._valorMercadoT1 = null;
		}

		return _valorMercadoT1;

	}

	public Double valorMercadoCompra() {

		List<PortafolioMovimientoVO> listPortafolioMov = new ArrayList<PortafolioMovimientoVO>();

		/*
		 * Si el tipo movimiento es D buscamos en la tabla movimientos el
		 * instrumento y sumamos el precio sucio las veces que aparesca el
		 * instrumento en la tabla.
		 * 
		 */
		if (instrumento.getTipoInver().contentEquals("D")) {

			for (PortafolioMovimientoVO arg0 : this.portafolioMovimientoVO) {
				if (instrumento.getInstrumento().contentEquals(arg0.getInstrumento())
						&& arg0.getTipoMovimiento().contentEquals("CD")) {

					listPortafolioMov.add(arg0);

				}
			}

			for (PortafolioMovimientoVO portafolioMovimientoVO : listPortafolioMov) {
				this._valorMercadoCompra += portafolioMovimientoVO.getPrecioSucio();
			}

		} // fin tipo movimiento D

		return this._valorMercadoCompra != null ? this._valorMercadoCompra : 0.0;
	}

	public Double valorMercadoDerechosCompra() {
		 this._valorMercadoCompra = 0.0;
		if(instrumento.getTipoInver().contentEquals("D")){
			
			for (DerechosAplicadosVO arg0 : this.derechosAplicadosVO) {
				String emisora_serie = instrumento.getEmisora() + "-" + instrumento.getSerie();
				if (emisora_serie.contentEquals(arg0.getEmisoraSerie())
						&& arg0.getFondo().contentEquals(instrumento.getFondo()) && arg0.getDerecho().contentEquals("DIV. ACC. COR. CUPON")) {
					   
					 this._valorMercadoCompra += (arg0.getAcciones() * arg0.getImporteBruto());
                         
				}
			}
		}


		return this._valorMercadoCompra!=null?this._valorMercadoCompra:0.0;
	}

	public Double valorMercadoInicial() {
		this._valorMercadoInicial = (this._valorMercadoT1 != null ? this._valorMercadoT1 : 0.0)
				+ (this._valorMercadoCompra != null ? this._valorMercadoCompra : 0.0)
				+ (this._valorMercadoDerechosCompra != null ? this._valorMercadoDerechosCompra : 0.0);

		return this._valorMercadoInicial;

	}

	public Double valorMercadoVenta() {
		this._valorMercadoVenta = 0.0;
		final List<PortafolioMovimientoVO> listPortafolioMov = new ArrayList<PortafolioMovimientoVO>();

		/*
		 * Si el tipo movimiento es D buscamos en la tabla movimientos el
		 * instrumento y sumamos el precio sucio las veces que aparesca el
		 * instrumento en la tabla.
		 * 
		 */
		if (instrumento.getTipoInver().contentEquals("D")) {
			for (PortafolioMovimientoVO arg0 : this.portafolioMovimientoVO) {
				if (instrumento.getInstrumento().contentEquals(arg0.getInstrumento())
						&& arg0.getTipoMovimiento().contentEquals("VD")) {

					listPortafolioMov.add(arg0);

				}
			}

			for (PortafolioMovimientoVO portafolioMovimientoVO : listPortafolioMov) {
				this._valorMercadoVenta += portafolioMovimientoVO.getPrecioSucio();
			}

		} // fin tipo movimiento D

		return this._valorMercadoVenta != null ? this._valorMercadoVenta : 0.0;
	}

	public Double valorMercadoDerechosVenta() {

		this._valorMercadoDerechosVenta = 0.0;
		return this._valorMercadoDerechosVenta;

	}

	public Double valorMercadoFinal() {

		if (instrumento.getTipoInver().contentEquals("D")) {

			Cartera24HVO res = CollectionUtils.find(this.registrosCarteraT, new Predicate<Cartera24HVO>() {
				@Override
				public boolean evaluate(Cartera24HVO o) {
					return ((Cartera24HVO) o).getTipoInver().contentEquals(instrumento.getTipoInver())
							&& ((Cartera24HVO) o).getInstrumento().contentEquals(instrumento.getInstrumento());

				}
			});

			this._valorMercadoFinal = res.getValorRazonable();

		} else {
			this._valorMercadoFinal = null;
		}

		return this._valorMercadoFinal;

	}

	public Double flujoDerechos() {
          
		return this._flujoDerechos;
		
	}

	public Double numerador() {

		this._numerador = (this._valorMercadoFinal != null ? this._valorMercadoFinal : 0.0)
				+ (this._flujoDerechos != null ? this._flujoDerechos : 0.0);

		return this._numerador != null ? this._numerador : 0.0;

	}

	public Double denominador() {

		this._denominador = this._valorMercadoInicial;
		return this._denominador;

	}

	public Double rendimiento() {

		if (instrumento.getTipoInver().contentEquals("D")) {
			this._rendimiento = ((this._numerador != null ? this._numerador : 0.0)
					/ (this._denominador != null ? this._denominador : 0.0) - 1);
		} else {
			this._rendimiento = 0.00;
		}

		return this._rendimiento;

	}

	public Double valorIndice() {

		this._valorIndice = 1 * (1 + this._rendimiento);

		return this._valorIndice;

	}

}
