/**
 * 
 */
package com.pro.calculadoras.services.impl;

import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.CargaCarteraLiquidadaService;
import com.pro.calculadoras.services.CargaConciliacionService;
import com.pro.calculadoras.services.CargaMovimientosCovafService;
import com.pro.calculadoras.services.DerechosAplicadosService;
import com.pro.calculadoras.services.FondoCarteraService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.FormatUtil;
import com.pro.calculadoras.utils.Utilities;


@Service
public class CargaConciliacionServiceImpl implements CargaConciliacionService {

	private final static Logger LOGGER = LoggerFactory.getLogger(CargaConciliacionServiceImpl.class);

	@Autowired
	private ArchivoService archivoService;

	@Autowired
	private CargaCarteraLiquidadaService carteraLiquidadaService;

	@Autowired
	private FondoCarteraService fondoCarteraService;

	@Autowired
	private DerechosAplicadosService derechosAplicadosService;

	@Autowired
	private CargaMovimientosCovafService cargaMovimientosCovafService;

	@Override
	public Map<String, String> cargaProcesoConciliacion(Integer proceso, Date fecha, Boolean reproceso, Boolean forzar) throws FileNotFoundException {
		SimpleDateFormat formatoFecha =  new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));	
		Set<Date> listFechas = null;
		ArchivoVO procesoArchivo = null;
		Integer resultado = null;
		Map<String, String> estatusCarga = new HashMap<>();
		String strFecha = null;

		if(reproceso == null)
			reproceso = false;
		//Obtiene la lista de archivos a procesars
		if(proceso != null)
			procesoArchivo = archivoService.getArchivoVO(proceso);

		if(procesoArchivo != null){	
			if(fecha != null){
				strFecha = formatoFecha.format(fecha);
				strFecha = strFecha + "-" + strFecha;
				listFechas = Utilities.getFechas(strFecha, procesoArchivo.getDiferenciaDias());
			}	
		}		

		if(proceso != null && procesoArchivo != null && reproceso != null && (listFechas != null && !listFechas.isEmpty())){
			procesoArchivo.setDateFechaArchivo((Date)listFechas.toArray()[0]);
			procesoArchivo.setStrFechaArchivo(formatoFecha.format(procesoArchivo.getDateFechaArchivo()));

			estatusCarga.put("nombreArchivo", this.obenerNombreArchivosHijos(procesoArchivo));

			switch (proceso){
			//1040
			case Constantes.CARTERA_LIQUIDADA_CUSTODIO:
				resultado = carteraLiquidadaService.gestionaInsert(procesoArchivo, archivoService);
				break;

				//1037	
			case Constantes.CARTERA_LIQUIDADA_COVAF:
				resultado =  carteraLiquidadaService.gestionaInsert(procesoArchivo, archivoService);
				break;	

				//1036	
			case Constantes.POSITION_COVAF:
				resultado = cargaMovimientosCovafService.gestionaPosition(procesoArchivo, forzar, archivoService);
				break;

				//1033	
			case Constantes.MOVIMIENTOS_COVAF:
				resultado = cargaMovimientosCovafService.procesaMovimientosCovaf(procesoArchivo, archivoService);
				break;	

				//1024
			case Constantes.DERECHOS_APLICADOS:
				resultado = derechosAplicadosService.gestionaInsert(procesoArchivo, procesoArchivo.getListaArchivoVO(), forzar, archivoService);
				break;	

				//1006 OK
			case Constantes.FONDO_CARTERA:
				resultado = fondoCarteraService.gestionaInsert(procesoArchivo, archivoService);
				break;	

			default:
				LOGGER.warn("Numero de proceso no corresponde a los archivos de conciliacion");
				estatusCarga.put("estatus_key", "-3");
				estatusCarga.put("estatus_desc", "Error, proceso no corresponde a los archivos de conciliacion");			
				break;				
			}
			if(resultado != null){
				estatusCarga.put("estatus_key", resultado.toString());
				estatusCarga.put("estatus_desc", archivoService.obtenerEstatusDesc(resultado));
			}else{
				estatusCarga.put("estatus_key", "-1");
				estatusCarga.put("estatus_desc", "Favor de validar, la carga mando un dato nullo(vacio)");
			}
		}else{
			if(proceso == null){
				estatusCarga.put("estatus_key", "-1");
				estatusCarga.put("estatus_desc", "Error, proceso requerido");				
			}else{
				estatusCarga.put("estatus_key", "-3");
				estatusCarga.put("estatus_desc", "Error, proceso no corresponde a los archivos de conciliacion");		
			}
			if(fecha == null){
				estatusCarga.put("estatus_key", "-2");
				estatusCarga.put("estatus_desc", "Error, fecha requerida");
			}
			if(listFechas == null || listFechas.isEmpty()){
				estatusCarga.put("estatus_key", "-4");
				estatusCarga.put("estatus_desc", "Error, fecha invalida");
			}
		}

		return estatusCarga;
	}

	private String obenerNombreArchivosHijos(ArchivoVO procesoArchivo){
		List<ArchivoVO>  listaSubprocesos = archivoService.obteneHijosArchivoVOConciliacion(procesoArchivo.getArchivoPadre());
		String nombre = "";

		if(listaSubprocesos != null && listaSubprocesos.size()>0){
			for(ArchivoVO archivoVO:listaSubprocesos){
				archivoVO.setDateFechaArchivo(procesoArchivo.getDateFechaArchivo());
				nombre = nombre + FormatUtil.preProcessDateProperty(archivoVO.getNombreArchivo(), archivoVO.getFondo(), archivoVO.getDateFechaArchivo()) + " , ";
			}
		}else{
			nombre = procesoArchivo.getNombreArchivo();

		}

		nombre = nombre.replace(",", "<br>");
		return nombre;
	}

}