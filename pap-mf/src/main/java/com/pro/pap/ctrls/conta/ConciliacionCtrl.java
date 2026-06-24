package com.pro.pap.ctrls.conta;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.service.ConciliacionAprobadoService;
import com.pro.pap.mercados.service.ConciliacionService;
import com.pro.pap.mercados.util.ExcelUtilsNew;
import com.pro.pap.mercados.vo.ArbolBalanzaCovaf;
import com.pro.pap.mercados.vo.BitacoraConciliacionVO;
import com.pro.pap.mercados.vo.CategoriaConciliacion;
import com.pro.pap.mercados.vo.Conciliacion;
import com.pro.pap.mercados.vo.CovafAccount;
import com.pro.pap.mercados.vo.CuentaCovaf;
import com.pro.pap.services.conta.CategoriaConciliacionService;

import pro.sap.comparacion.archivo.CompararExcel;
import pro.sap.model.AsientosInstitutoRegla;

@Controller
public class ConciliacionCtrl {

	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionCtrl.class);
	
	@Autowired
	private CategoriaConciliacionService categoriaConciliacionService; 

	@Autowired
	private ConciliacionAprobadoService conciliacionAprobadoService;
	
	@Autowired
	private ConciliacionService conciliacionService;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService ; 

	@RequestMapping("/conciliacion")
	public String conciliacion(HttpSession session) {
		session.removeAttribute("listInfonavit");
		session.removeAttribute("listCovaf");
		session.removeAttribute("listTotales");
		return "conciliacion/conciliacion";
	}
	
	@RequestMapping("/conciliacionNew")
	public String conciliacionNew(HttpSession session) {
		session.removeAttribute("listInfonavit");
		session.removeAttribute("listCovaf");
		session.removeAttribute("listTotales");
		return "conciliacion/conciliacionNew";
	}
	
	@SuppressWarnings("unchecked")
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/archivo/temporal/conciliacion", method = RequestMethod.GET)
	public void obtenerArchivoConciliacion(@RequestParam("date") String date, @RequestParam("claveportafolio") String claveportafolio, HttpSession session, HttpServletResponse response) throws Exception {
		List<Conciliacion> listInfonavit = (List<Conciliacion>) session.getAttribute("listInfonavit");
		if(listInfonavit != null){
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			String username = (String) session.getAttribute("AttrUserName");
			Date fecha = sdf.parse(date);
			conciliacionService.saveConciliacion(username, sdf.parse(date), listInfonavit, "TEMP", claveportafolio);
			Long idBitacora = conciliacionService.getIdConciliacion(fecha, claveportafolio);
			OutputStream os = response.getOutputStream();
			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition", "attachment; filename=\"conciliacion_temporal.xlsx\"");
		
			BitacoraConciliacionVO bitacora = conciliacionAprobadoService.getBitacoraConciliacion(idBitacora);
			
			os.write(conciliacionAprobadoService.exportConciliacion2Excel(bitacora) );
			os.close();
		}
	}
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/uploadinfonavit")
    public @ResponseBody String uploadInfonavit(@RequestParam("file") MultipartFile file, @RequestParam("username") String username, @RequestParam("claveportafolio") String claveportafolio, HttpSession session) throws IOException {
		try {
			List<Conciliacion> list = new ArrayList<Conciliacion>();
	        if (!file.isEmpty()) {
	        	bitacoraActividadesService.insertaBitacoraActividadDespues(19, "Carga de archivo INFONAVIT", file.getOriginalFilename());
	        	BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()));
	        	String line;
				while ((line = br.readLine()) != null) {
					String[] spl = line.split("\\t");
					if( spl.length == 17 ){ 
						LOGGER.info("split3 ("+spl[3].length() +")" + spl[3]);
						if(spl[3].length() >= 10 ){
							LOGGER.info("split16 " +spl[16]);
							Conciliacion c = new Conciliacion();
							c.setPortafolio(spl[2]);
							c.setCuentaInfonavit(spl[3] + "00");
							c.setDescripcion(spl[5]);
							try {
								//String sincomas = this.limpiaCadena(spl[16]);
								String sincomas = spl[16];
								sincomas = sincomas.replaceAll(",","");
								sincomas = sincomas.replaceAll("\"","");
								c.setMontoInfonavit(Double.parseDouble( sincomas ));
								list.add(c);
							} catch (Exception e) {
								LOGGER.error("", e);
							}
						}
					}
				}
	        }
	        if(list.size() > 0 ){
	        	session.setAttribute("listInfonavit", list);
	        }
	        LOGGER.info(String.format("receive %s from %s", file.getOriginalFilename(), username));
	        
		}catch(Exception e) {
			LOGGER.error("Error:" + e.getMessage());
			e.printStackTrace();
		}
		return coorelateFiles(claveportafolio, session);
    }
	
	String limpiaCadena (String cadena) {
		String respuesta =cadena; 
		try {
			respuesta = cadena.replaceAll("[^\\dA-Za-z.]", "");
		}catch(Exception e) {
			LOGGER.error("Error al limpiar valor de columna: " + cadena);
			e.getMessage();
		}
		 
		return respuesta;
	}
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/uploadcovafbalance")
    public @ResponseBody String uploadCovafBalance(@RequestParam("file") MultipartFile file, @RequestParam("username") String username, @RequestParam("claveportafolio") String claveportafolio, HttpSession session ) throws Exception {
		try {
			List<CuentaCovaf> list = new ArrayList<CuentaCovaf>();
	        if (!file.isEmpty()) {
	        	bitacoraActividadesService.insertaBitacoraActividadDespues(19, "Carga de archivo COVAF", file.getOriginalFilename());
	        	InputStream input = file.getInputStream();
	        	POIFSFileSystem fs = new POIFSFileSystem(input);
	        	HSSFWorkbook wb = new HSSFWorkbook(fs);
	        	try{
		            HSSFSheet sheet = wb.getSheetAt(0);
		            int lastRow = sheet.getLastRowNum() + 1;
		            //Not zero based
		            for(int r=7; r<=lastRow; r++){
		            	CuentaCovaf c = new CuentaCovaf();
			    		c.setCuentaCovaf(extractAccountCovaf(sheet, r));
			    		c.setMayor(ExcelUtilsNew.getStringCellValue(sheet, "A", r));
			    		c.setN2(ExcelUtilsNew.getStringCellValue(sheet, "B", r));
			    		c.setN3(ExcelUtilsNew.getStringCellValue(sheet, "C", r));
			    		c.setN4(ExcelUtilsNew.getStringCellValue(sheet, "D", r));
			    		c.setN5(ExcelUtilsNew.getStringCellValue(sheet, "E", r));
			    		c.setN6(ExcelUtilsNew.getStringCellValue(sheet, "F", r));
			    		c.setMontoCovaf(ExcelUtilsNew.getDoubleCellValue(sheet, "J", r));
			    		c.setDescripcion(ExcelUtilsNew.getStringCellValue(sheet, "K", r));
			    		list.add(c);
		            }
	        	}finally{
	        		wb.close();
	        	}
	        	
	        }
	        
	        if(list.size() > 0 ){
	        	session.setAttribute("listCovaf", list);
	        }
	        LOGGER.info(String.format("receive %s from %s", file.getOriginalFilename(), username));
	
	        
		}catch(Exception e) {
			LOGGER.error("Error:" + e.getMessage());
			e.printStackTrace();
		}
        return coorelateFiles(claveportafolio, session);
    }
	
	@SuppressWarnings("unchecked")
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/aprobarconciliacion", method = RequestMethod.GET)
    public @ResponseBody String aprobarConciliacion(@RequestParam("fechaRaw") String fechaRaw, @RequestParam("claveportafolio") String claveportafolio, HttpSession session) {
		try{
			
			String username = (String) session.getAttribute("AttrUserName");
			Date fecha = parseFechaRaw(fechaRaw);
			
			List<Conciliacion> listConciliacion = (List<Conciliacion>) session.getAttribute("listInfonavit");
			
			String msg = conciliacionService.saveConciliacion(username, fecha, listConciliacion, "AUTH", claveportafolio);
			
			return "{\"status\":\"" + msg + "\"}";
		}catch(Exception e){
			LOGGER.error("", e);
			return "{\"status\":\"Error al guardar la conciliacion.\"}";
		}
	}
	
	private String extractAccountCovaf(HSSFSheet sheet, int row) throws Exception{
		String account = ExcelUtilsNew.getStringCellValue(sheet, "A", row);
		account += ExcelUtilsNew.getStringCellValue(sheet, "B", row);
		account += ExcelUtilsNew.getStringCellValue(sheet, "C", row);
		account += ExcelUtilsNew.getStringCellValue(sheet, "D", row);
		account += ExcelUtilsNew.getStringCellValue(sheet, "E", row);
		account += ExcelUtilsNew.getStringCellValue(sheet, "F", row);
		return account;
		
	}
	
	public Date parseFechaRaw(String fechaRaw) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try{
			return sdf.parse(fechaRaw);
		}catch(Exception e){
			throw new Exception("Error al parsear la fecha: " + e.getMessage());
		}
	}
	
	@SuppressWarnings("unchecked")
	private String coorelateFiles(String clavePortafolio, HttpSession session) throws JsonGenerationException, JsonMappingException, IOException{
		
		List<Conciliacion> listInfonavit = (List<Conciliacion>) session.getAttribute("listInfonavit");
		List<CuentaCovaf> listCovaf = (List<CuentaCovaf>) session.getAttribute("listCovaf");
		
		if(listInfonavit!=null && listCovaf!=null){
			
			List<AsientosInstitutoRegla> listAllMapeos = new CompararExcel().obtenerMapeosConciliacionCovaf(clavePortafolio);
			List<AsientosInstitutoRegla> listFilteredMapeos = getNivelesMayores(listAllMapeos);
			List<CategoriaConciliacion> listCategories = categoriaConciliacionService.getAllCategoriaConciliacion();
			
			for(Conciliacion cInfona : listInfonavit){
				
				cInfona.setCategoriaConciliacion(categoriaConciliacionService.findCategory4Conciliacion(cInfona, listCategories));
				
				if(cInfona.getArbolesBalanzaCovaf()!=null){
					cInfona.getArbolesBalanzaCovaf().clear();
				}
				
				for(AsientosInstitutoRegla regla : listFilteredMapeos){
					
					if( cInfona.getCuentaInfonavit().equals(regla.getCuentaInstituto()) ){
												
						ArbolBalanzaCovaf arbol = getArbolCovaf4Account(regla, listCovaf);
						if(arbol != null){
							cInfona.addArbolBalanzaCovaf(arbol);
						}
						
					}
				}
				
				if(cInfona.getArbolesBalanzaCovaf() == null){
					cInfona.setCuentasCovafCsv("SIN INFORMACION");
					cInfona.getMontoDif();
				}
				
			}
			
			//Sort listInfonavit
			Collections.sort(listInfonavit, new Comparator<Conciliacion>() {
				public int compare(Conciliacion c1, Conciliacion c2) {
					Integer v1 = c1.getCategoriaConciliacion().getGrupoOrden();
					Integer v2 = c2.getCategoriaConciliacion().getGrupoOrden();
					return v1.compareTo(v2);
				}
			});
			
			List<Conciliacion> listTotales = new ArrayList<Conciliacion>();
			listTotales.addAll(listInfonavit);
			conciliacionService.addTotales(listTotales);
//			listTotales.addAll(conciliacionService.getTotalesList(listTotales));
			
			session.setAttribute("listInfonavit", listInfonavit);
			session.setAttribute("listTotales", listTotales);
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(listTotales);
		}else{
			return "[]";
		}

	}
	
	private ArbolBalanzaCovaf getArbolCovaf4Account(AsientosInstitutoRegla regla, List<CuentaCovaf> listCovaf) {
		ArbolBalanzaCovaf arbol = null;
		
		int startIndex = -1;
		
		for(int x=0; x<listCovaf.size(); x++){
			CuentaCovaf covaf = listCovaf.get(x);
			if(areEqualAccounts(regla, covaf)){
				arbol = new ArbolBalanzaCovaf();
				arbol.setCuentaCovaf(covaf);
				startIndex = x + 1;
				break;
			}
		}
		
		if(startIndex != -1){
			arbol = fillArbolesSubcuentas(arbol, listCovaf, startIndex);
		}
		
		return arbol;
	}
	
	private ArbolBalanzaCovaf fillArbolesSubcuentas(ArbolBalanzaCovaf parentRoot, List<CuentaCovaf> listCovaf, Integer index){
		
		CuentaCovaf parent = parentRoot.getCuentaCovaf();
		int chkLevel = determineLevel2Check(parent);
		
		while(index < listCovaf.size() && areEqualAccounts(parent, listCovaf.get(index), chkLevel)){
			
			CuentaCovaf curr = listCovaf.get(index);
			index++;
			
			if( areEqualAccounts(parent, curr) ){
				parentRoot.getDetalles().add(curr);
			}else if( isAccountDirectChild(parent, curr, chkLevel) ){
				ArbolBalanzaCovaf arbolSub = new ArbolBalanzaCovaf();
				arbolSub.setCuentaCovaf(curr);
				fillArbolesSubcuentas(arbolSub, listCovaf, index);
				parentRoot.getSubCuentasCovaf().add(arbolSub);
			}

			if(index >= listCovaf.size()){
				break;
			}

		}
		
		return parentRoot;
	}
	
	private List<AsientosInstitutoRegla> getNivelesMayores(List<AsientosInstitutoRegla> asientos){
		
		List<AsientosInstitutoRegla> filteredAsientos = new ArrayList<AsientosInstitutoRegla>();
		
		if(asientos!=null && asientos.size()>0){

			for(int index = 0; index<asientos.size(); index++){
				
				boolean pivotUsable = true;
				AsientosInstitutoRegla pivotAsiento = asientos.get(index);
				int checkLevel = determineLevel2Check(pivotAsiento);
				int tmpIndex = index;
				for(int x=index+1; x<asientos.size(); x++){
					AsientosInstitutoRegla currAsiento = asientos.get(x);
					if(areEqualAccounts(pivotAsiento, currAsiento, checkLevel)){
						if(!areEqualInfonavitAccounts(pivotAsiento, currAsiento)){
							pivotUsable = false;
							break;
						}
					}else{
						break;
					}
					tmpIndex = x;
				}
				
				if(pivotUsable){
					filteredAsientos.add(pivotAsiento);
					index = tmpIndex;
				}

			}

		}
		
		return filteredAsientos;
	}
	
	private int[] transformCovafAccount(CovafAccount asiento){
		int[] acc = new int[6];
		acc[0] =Integer.parseInt(asiento.getMayor());
		acc[1] =Integer.parseInt(asiento.getN2());
		acc[2] =Integer.parseInt(asiento.getN3());
		acc[3] =Integer.parseInt(asiento.getN4());
		acc[4] =Integer.parseInt(asiento.getN5());
		acc[5] =Integer.parseInt(asiento.getN6());
		return acc;
	}
	
	private boolean areEqualAccounts(int[] asiento1, int[] asiento2, int level){
		for(int x=0; x<=level; x++){
			if(asiento1[x] != asiento2[x]){
				return false;
			}
		}
		return true;
	}
	
	private boolean areEqualAccounts(CovafAccount acc1, CovafAccount acc2){
		int[] asiento1 = transformCovafAccount(acc1);
		int[] asiento2 = transformCovafAccount(acc2);
		return areEqualAccounts(asiento1, asiento2, asiento1.length - 1);
	}
	
	private boolean areEqualAccounts(CovafAccount acc1, CovafAccount acc2, int level){
		int[] asiento1 = transformCovafAccount(acc1);
		int[] asiento2 = transformCovafAccount(acc2);
		return areEqualAccounts(asiento1, asiento2, level);
	}
	
	private boolean isAccountDirectChild(CovafAccount acc1, CovafAccount acc2, int level){
		int[] asiento1 = transformCovafAccount(acc1);
		int[] asiento2 = transformCovafAccount(acc2);
		return isAccountDirectChild(asiento1, asiento2, level);
	}
	
	private boolean isAccountDirectChild(int[] asiento1, int[] asiento2, int level){
		for(int x=0; x<asiento1.length; x++){
			if( x != (level+1) ){
				if(asiento1[x] != asiento2[x]){
					return false;
				}
			}
		}
		return true;
	}
	
	private int determineLevel2Check(CovafAccount acc){
		int[] asientoT = transformCovafAccount(acc);
		return determineLevel2Check(asientoT);
	}
	
	private int determineLevel2Check(int[] asientoT){
		for(int x=1; x<asientoT.length; x++){
			if(asientoT[x]==0){
				return x-1;
			}
		}
		return asientoT.length - 1;
	}
	
	private boolean areEqualInfonavitAccounts(AsientosInstitutoRegla acc1, AsientosInstitutoRegla acc2){
		if(acc1.getMayorF().equals(acc2.getMayorF()) 
				&& acc1.getS1().equals(acc2.getS1()) 
				&& acc1.getS2().equals(acc2.getS2()) 
				&& acc1.getS3().equals(acc2.getS3()) 
				&& acc1.getS4().equals(acc2.getS4()) ){
			return true;
		}else{
			return false;
		}
	}
	
}
