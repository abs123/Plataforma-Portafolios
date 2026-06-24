package com.pro.pap.mercados.service.datosGrafica;

import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.AliasQueryService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesService;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesServicePortType;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOpOperacionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOperacionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOpOperacionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOperacionPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

@Service
public class DatosGraficaServiceImpl implements DatosGraficaService {

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private AliasQueryService alqs;

	private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;

	@Override
	public Map<String, Double> datos(String fecha, String cvePortafolio,String usuarioCustodio  ) {

		PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();

		try {
			portafolioMovimientoVO.setFechaInicial(sdf.parse(fecha));
			portafolioMovimientoVO.setFechaFinal(sdf.parse(fecha));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		portafolioMovimientoVO.setItemsPerPage(3000);

		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();
		Portafolio p = portafolioService.findByCvePortafolio(cvePortafolio);

		 

		List<PortafolioMovimientoVO> todas = this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
		for (PortafolioMovimientoVO porta : todas) {
			if (porta.getOperaciones() != null && porta.getOperaciones().size() > 2) {
				porta.getOperaciones().remove(porta.getOperaciones().size() - 1);
				porta.getOperaciones().remove(porta.getOperaciones().size() - 1);
				listaReporteOperacionVO.addAll(todas);
			}
		}

		listaReporteOperacionVO = listaReporteOperacionVO != null
				? listaReporteOperacionVO.get(0).getCuentaEfectivo() == Integer.parseInt(p.getCveCustodio())
						? listaReporteOperacionVO
						: null
				: null;

		return this.calculoFlujoEfectivo(listaReporteOperacionVO);

	}

	private Map<String, Double> calculoFlujoEfectivo(List<PortafolioMovimientoVO> listaReporteOperacionVO) {
		Map<String, Double> datos = new HashMap<String, Double>();
		if (listaReporteOperacionVO == null)
			return datos;

		String[] derechosCorp = alqs.findByAlias("DERECHOS_CORP").getQuery().split("\\|");

		PortafolioMovimientoVO pm = listaReporteOperacionVO.get(0);

		Double saldoInicial = pm.getSaldoInicial();

		Double vencimientos = 0.0;

		Double tempAbono = 0.0;
		Double temCargo = 0.0;

		Double tempAbono2 = 0.0;
		Double temCargo2 = 0.0;

		Double inicioReportosCompras = 0.0;
		Double inicioReportosVentas = 0.0;
		Double derechosCorporativos = 0.0;

		Double efectivoCargos = 0.0;
		Double efectivoAbonos = 0.0;

		Double saldoDisponible = 0.0;

		for (PortafolioMovimientoVO operaciones : pm.getOperaciones()) {
			// vencimientos
			if (operaciones.getOperacion().trim().contentEquals("VENCIMIENTO DE REPORTO")) {

				tempAbono += operaciones.getImporteAbono() != null ? operaciones.getImporteAbono() : 0.0;
				temCargo += operaciones.getImporteCargo() != null ? operaciones.getImporteCargo() : 0.0;

			}

			// inicio reporto compras y ventas
			if (operaciones.getOperacion().trim().contentEquals("INICIO DE REPORTO")) {

				inicioReportosCompras += operaciones.getImporteCargo() != null ? operaciones.getImporteCargo() : 0.0;
				inicioReportosVentas += operaciones.getImporteAbono() != null ? operaciones.getImporteAbono() : 0.0;

			}

			// derechos corporativos

			for (int i = 0; i < derechosCorp.length; i++) {
				if (operaciones.getOperacion().trim().contentEquals(derechosCorp[i])) {

					tempAbono2 += operaciones.getImporteAbono() != null ? operaciones.getImporteAbono() : 0.0;
					temCargo2 += operaciones.getImporteCargo() != null ? operaciones.getImporteCargo() : 0.0;

				}
			}

			// efectivo
			if (operaciones.getOperacion().trim().contentEquals("ABONO DE EFECTIVO")) {

				efectivoCargos += operaciones.getImporteCargo() != null ? operaciones.getImporteCargo() : 0.0;
				efectivoAbonos += operaciones.getImporteAbono() != null ? operaciones.getImporteAbono() : 0.0;

			}

		}

		vencimientos = tempAbono - temCargo;

		inicioReportosCompras = inicioReportosCompras * -1;

		derechosCorporativos = tempAbono2 - temCargo2;

		efectivoCargos = efectivoCargos * -1;

		datos.put("saldoInicial", saldoInicial);
		datos.put("vencimientos", vencimientos);
		datos.put("inicioReportosCompras", inicioReportosCompras);
		datos.put("inicioReportosVentas", inicioReportosVentas);
		datos.put("derechosCorporativos", derechosCorporativos);
		datos.put("efectivoCargos", efectivoCargos);
		datos.put("efectivoAbonos", efectivoAbonos);

		for (Double sd : datos.values()) {
			saldoDisponible += sd;
		}
		datos.put("saldoDisponible", saldoDisponible);
		return datos;

	}

	private List<PortafolioMovimientoVO> getReporte(PortafolioMovimientoVO portafolioMovimientoVO, Portafolio p, String usuarioCustodio) {
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			ConsultaReporteOperacionesServicePortType consultaReporteOperacionesServicePortType = new ConsultaReporteOperacionesService(
					new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.operaciones")))
							.getConsultaReporteOperacionesServiceHttpPort();

			headerToken.setToken(consultaReporteOperacionesServicePortType,
					Boolean.parseBoolean(
							loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.operaciones")),
					usuarioCustodio,
					p.getClienteCustodio(), // cliente
					"-1", sdf.format(portafolioMovimientoVO.getFechaInicial()), // fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), // fechaFinal
					usuarioCustodio // usuario custodio
			);

			ArrayOfRepOperacionPOJO arrayOfRepOperacionPOJO = consultaReporteOperacionesServicePortType
					.getReporteOperaciones(p.getClienteCustodio(), // cliente
							-1, sdf.format(portafolioMovimientoVO.getFechaInicial()), // fechaInicial
							sdf.format(portafolioMovimientoVO.getFechaFinal()), // fechaFinal
							usuarioCustodio // usuario custodio
			);

			if (arrayOfRepOperacionPOJO != null) {
				List<RepOperacionPOJO> listaRepOperacionPOJO = arrayOfRepOperacionPOJO.getRepOperacionPOJO();
				for (RepOperacionPOJO repOperacionPOJO : listaRepOperacionPOJO) {
					PortafolioMovimientoVO rm = new PortafolioMovimientoVO();
					rm.setAdeudoTotal(repOperacionPOJO.getAdeudoTotal().getValue());
					rm.setCobranza(repOperacionPOJO.getCobranza().getValue());
					rm.setCuentaEfectivo(repOperacionPOJO.getCUENTAEFECTIVO().getValue());
					rm.setNombreFiscal(repOperacionPOJO.getNOMBREFISCAL().getValue());
					rm.setSaldoInicial(repOperacionPOJO.getSaldoInicial().getValue());
					rm.setSaldoMesActual(repOperacionPOJO.getSaldoMesActual().getValue());
					rm.setSaldoMesAnterior(repOperacionPOJO.getSaldoMesAnterior().getValue());
					rm.setTotalAbonos(repOperacionPOJO.getTotalAbonos().getValue());
					rm.setTotalCargos(repOperacionPOJO.getTotalCargos().getValue());
					rm.setTotalSaldoBalance(repOperacionPOJO.getTotalSaldoBalance().getValue());

					if (repOperacionPOJO.getOperaciones().getValue().getRepOpOperacionPOJO().size() > 0) {
						rm.setOperaciones(this.getOperaciones(repOperacionPOJO.getOperaciones().getValue(), rm));

						// LOGGER.info( "Contrato = " + -1 + "Clienete = " + p.getClienteCustodio());
						listaReporteOperacionVO.add(rm);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(ArrayOfRepOpOperacionPOJO operaciones,
			PortafolioMovimientoVO porta) throws ParseException {
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepOpOperacionPOJO> repOpOperacionPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Double saldo = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();
		Double saldoInicial = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();

		if (operaciones != null && operaciones.getRepOpOperacionPOJO() != null
				&& !operaciones.getRepOpOperacionPOJO().isEmpty()) {
			repOpOperacionPOJO = operaciones.getRepOpOperacionPOJO();
			for (RepOpOperacionPOJO rrepOpOperacionPOJO : repOpOperacionPOJO) {
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

				pm.setContraparte(rrepOpOperacionPOJO.getCONTRAPARTE().getValue());
				pm.setCuentaEfectivo(rrepOpOperacionPOJO.getCUENTAEFECTIVO().getValue());
				pm.setTasaCupon(Double.valueOf(rrepOpOperacionPOJO.getCUPON().getValue().toString()));
				pm.setOperacion(rrepOpOperacionPOJO.getDESCOPERACION().getValue());
				pm.setEmisora(rrepOpOperacionPOJO.getEMISORA().getValue());

				pm.setFechaLiquidacion(
						sdf.parse(rrepOpOperacionPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setFechaVencimiento(
						sdf.parse(rrepOpOperacionPOJO.getFECHADEVENCIMIENTO().toString().substring(0, 10)));

				pm.setFolioCustodio(rrepOpOperacionPOJO.getFOLIOCONTROL().getValue());

				pm.setImporteAbono(rrepOpOperacionPOJO.getIMPORTEABONO().getValue());
				pm.setImporteCargo(rrepOpOperacionPOJO.getIMPORTECARGO().getValue());
				pm.setMovimiento(pm.getImporteAbono() == null ? "CARGO" : "ABONO");
				pm.setSaldo(pm.getImporteAbono() == null ? saldo - pm.getImporteCargo() : saldo + pm.getImporteAbono());
				saldo = pm.getSaldo();
				pm.setIndicador(rrepOpOperacionPOJO.getINDICADOR().getValue());
				pm.setIsin(rrepOpOperacionPOJO.getISIN().getValue());
				pm.setNombreFiscal(rrepOpOperacionPOJO.getNOMBREFISCAL().getValue());
				pm.setPlazo(rrepOpOperacionPOJO.getPLAZO().getValue());

				pm.setPrecioLimpio(rrepOpOperacionPOJO.getPRECIOTITULO().getValue());
				pm.setReferencia(rrepOpOperacionPOJO.getREFERENCIA().getValue());
				pm.setSerie(rrepOpOperacionPOJO.getSERIE().getValue());
				pm.setTasa(rrepOpOperacionPOJO.getTASA().getValue());
				pm.setTipoValor(rrepOpOperacionPOJO.getTIPOVALOR().getValue());
				pm.setTitulos(Double.valueOf(rrepOpOperacionPOJO.getTITULOS().getValue().toString()));
				pm.setNombreUsuarioModificacion(rrepOpOperacionPOJO.getUSUARIOAUTORIZA().getValue());
				pm.setNombreUsuarioSolicitante(rrepOpOperacionPOJO.getUSUARIOCAPTURA().getValue());

				lista.add(pm);
			}
			porta.setSaldoFinal(saldo);
			if (lista.size() > 0) {
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
				pm.setOperacion("");
				lista.add(pm);

				pm = new PortafolioMovimientoVO();
				pm.setOperacion("Saldo inicial");
				pm.setSaldo(saldoInicial);
				lista.add(pm);
				pm = new PortafolioMovimientoVO();
				pm.setOperacion("Saldo final");
				pm.setSaldo(saldo);
				lista.add(pm);
			}
		}
		return lista;
	}

}
