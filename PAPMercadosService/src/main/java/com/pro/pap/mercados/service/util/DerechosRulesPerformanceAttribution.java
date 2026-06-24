package com.pro.pap.mercados.service.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pro.calculadoras.vo.Cartera24HVO;
import com.pro.calculadoras.vo.DerechosAplicadosVO;

/*
1.- AMORTIZACION:
	Es una entrada de efectivo, por lo que se debe tomar el valor del campo Importe Bruto y sumarlo al Numerador. Este caso se debe contemplar en la columna Flujo_derechos.
	 
2.-	CANJE:
	
	Hay dos casos:
	Cambio en términos del prospecto, pero se mantiene la Emisora y la Serie -> No hay efecto.
	Cambio de Emisora o Serie -> Un instrumento deja de existir y un instrumento empieza a existir. El campo Emisora_serie indica el instrumento que deja de existir (con el dato de la posición en el campo Posicion) y el campo Nueva_emisora_serie indica el instrumento que empieza a existir (con el dato de la posición en el campo Acciones_nuevas). Para poder registrarlos, es necesario saber el precio de ambos instrumentos y estos datos no vienen en el archivo de derechos aplicados. Una vez que se conoce el precio de los instrumentos, se debe hacer lo siguiente:
	Para el instrumento que deja de existir, se debe multiplicar el campo Posicion por el precio y se debe sumar el monto al Numerador. Este caso se debe contemplar en la columna Valor_mercado_derechos_venta.
	Para el instrumento que empieza a existir, se debe multiplicar el campo Acciones_nuevas por el precio y se debe sumar el monto al Denominador. Este caso se debe contemplar en la columna Valor_mercado_derechos_compra.
	 
	Se puede comprobar cuál es el caso comparando el campo Emisora_serie contra el campo Nueva_emisora_serie.
	 
3.-	DIV. ACC. COR. CUPON:
	Es una entrada de acciones, por lo que debe se debe multiplicar el campo Acciones_nuevas por el campo Importe_bruto y se debe sumar el monto al Denominador. Este caso se debe contemplar en la columna Valor_mercado_derechos_compra.
	 
4.-	DIV. EFE. COR. CUPON:
	Es una entrada de efectivo, por lo que se debe tomar el valor del campo Importe Bruto y sumarlo al Numerador. Este caso se debe contemplar en la columna Flujo_derechos.
	
	DIV.ACC.COR.DE DER.:
	Sin efecto.
	 
5.-	DIV.EFE.COR.DE DER. : 
	Es una entrada de efectivo, por lo que se debe tomar el valor del campo Importe Bruto y sumarlo al Numerador. Este caso se debe contemplar en la columna Flujo_derechos.
	 
6.-	PAG. DE INT. CUPON:
	Es una entrada de efectivo, por lo que se debe tomar el valor del campo Importe Bruto y sumarlo al Numerador. Este caso se debe contemplar en la columna Flujo_derechos.
	 
7.-	PAGO INT COR DER:
	Es una entrada de efectivo, por lo que se debe tomar el valor del campo Importe Bruto y sumarlo al Numerador. Este caso se debe contemplar en la columna Flujo_derechos.
	 
8.-	SPINN-OFF:
	Un instrumento empieza a existir. El campo Nueva_emisora_serie indica el instrumento que empieza a existir (con el dato de la posición en el campo Acciones_nuevas). Para poder registrarlos, es necesario saber el precio de ambos instrumentos y estos datos no vienen en el archivo de derechos aplicados. Una vez que se conoce el precio de los instrumentos, se debe multiplicar el campo Acciones_nuevas por el precio y se debe sumar el monto al Denominador. Este caso se debe contemplar en la columna Valor_mercado_derechos_compra.
	 
9.-	SUSCRIPCION:
	Es una llamada de capital de un CKD. No se tomará en cuenta, ya que el día en que aplica el derecho se registra una CD (Compra en Directo en la tabla Portafolio Movimiento).
	 
10.-VENCIMIENTO:
	Corresponde al vencimiento de un reporto. Pendiente por definir con Gilberto el trato que se le dará.
*/

public class DerechosRulesPerformanceAttribution {

	static final int ENTRADA_DE_EFECTIVO = 0;
	static final int ENTRADA_DE_ACCIONES = 1;
	static final int ENTRADA_DE_TITULOS = 2;
	static final int NUEVO_INSTRUMENTO = 3;
	static final int SIN_EFECTO = 4;

	protected Double _numerador;
	protected Double _denominador;
	protected Double _flujoDerechos;

	private Double importeBruto = 0.0;

	private String emisoraSerie;

	private Cartera24HVO instrumento;

	private List<String> derechosEncontrados = null;

	protected List<DerechosAplicadosVO> listDerechosAplicados = null;

	private Map<String, Integer> regrasDerechApl = new HashMap<String, Integer>();

	public DerechosRulesPerformanceAttribution(){
		
		regrasDerechApl.put("AMORTIZACION", ENTRADA_DE_EFECTIVO);
		regrasDerechApl.put("CANJE", SIN_EFECTO);
		regrasDerechApl.put("DIV. ACC. COR. CUPON", ENTRADA_DE_ACCIONES);
		regrasDerechApl.put("DIV. EFE. COR. CUPON", ENTRADA_DE_EFECTIVO);
		regrasDerechApl.put("DIV.ACC.COR.DE DER.", SIN_EFECTO);
		regrasDerechApl.put("DIV.EFE.COR.DE DER.", ENTRADA_DE_EFECTIVO);
		regrasDerechApl.put("PAG. DE INT. CUPON", ENTRADA_DE_EFECTIVO);
		regrasDerechApl.put("PAGO INT COR DER", ENTRADA_DE_EFECTIVO);
		regrasDerechApl.put("SPINN-OFF", NUEVO_INSTRUMENTO);
		regrasDerechApl.put("SUSCRIPCION", ENTRADA_DE_TITULOS);
		regrasDerechApl.put("VENCIMIENTO", ENTRADA_DE_EFECTIVO);

		derechosEncontrados = new ArrayList<String>();

		
	}

	public void aplicarReglaDerechosD(List<DerechosAplicadosVO> listDerechosAplicados, Cartera24HVO instrumento) {

		this.listDerechosAplicados = listDerechosAplicados;
		this.instrumento = instrumento;
		emisoraSerie = instrumento.getEmisora() + "-" + instrumento.getSerie();
		

		encontrarDerechosaplicados();

		for (String derecho : derechosEncontrados) {

			for (DerechosAplicadosVO arg0 : this.listDerechosAplicados) {

				if (arg0.getFondo().contentEquals(instrumento.getFondo())
						&& arg0.getEmisoraSerie().contentEquals(emisoraSerie)
						&& arg0.getDerecho().contentEquals(derecho)) {

					int regla = regrasDerechApl.containsKey(arg0.getDerecho()) ? regrasDerechApl.get(arg0.getDerecho()): -1;
					if (regla != -1) {

						switch (regla) {
						case ENTRADA_DE_EFECTIVO:
							entradaDeefectivo(arg0);
							break;
						case ENTRADA_DE_ACCIONES:
							entradaDeAcciones(arg0);
							break;
						case ENTRADA_DE_TITULOS:

							break;
						case NUEVO_INSTRUMENTO:

							break;
						case SIN_EFECTO:

							break;

						default:
							break;
						}

					}

				}//fin if
			} // fin iteracion tabla derechos aplicados

		}//fin iteracion derechos aplicados encontrados

	}
 
	/* Buscamos los derechos en la tabla derechos aplicados , que coincidan con la emisoria serie del instrumento.
	 * y aprovechamos la iteracion para calcuar el importe bruto
	 * */
	public void encontrarDerechosaplicados() {

		for (DerechosAplicadosVO arg0 : this.listDerechosAplicados) {

			if (arg0.getFondo().contentEquals(instrumento.getFondo())
					&& arg0.getEmisoraSerie().contentEquals(emisoraSerie)) {

				derechosEncontrados.add(arg0.getDerecho());

				this.importeBruto += arg0.getImporteBruto();

			}

		}

		// calculamos el flujo derechos
		this._flujoDerechos = this.importeBruto;

	}

	/*
	 * Es una entrada de efectivo, por lo que se debe tomar el valor del campo
	 * Importe Bruto y sumarlo al Numerador. Este caso se debe contemplar en la
	 * columna Flujo_derechos.
	 */
	public void entradaDeefectivo(DerechosAplicadosVO arg0) {

		this._numerador += arg0.getImporteBruto();

	}

	/*
	 * Es una entrada de acciones, por lo que debe se debe multiplicar el campo
	 * Acciones_nuevas por el campo Importe_bruto y se debe sumar el monto al
	 * Denominador. Este caso se debe contemplar en la columna
	 * Valor_mercado_derechos_compra.
	 */
	public void entradaDeAcciones(DerechosAplicadosVO arg0) {

		this._denominador += arg0.getAcciones();
	}

	public void entradaDeTitulos() {

	}

	public void sinEfecto() {

	}

	public Map<String, Integer> getRegrasDerechApl() {
		return regrasDerechApl;
	}

	public void setRegrasDerechApl(Map<String, Integer> regrasDerechApl) {
		this.regrasDerechApl = regrasDerechApl;
	}

}
