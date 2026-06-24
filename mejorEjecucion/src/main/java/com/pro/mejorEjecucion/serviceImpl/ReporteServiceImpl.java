package com.pro.mejorEjecucion.serviceImpl;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.calculadoras.service.MejorEjecucionService;
import com.pro.email.service.EmailService;
import com.pro.mejorEjecucion.dao.CalculadorasDao;
import com.pro.mejorEjecucion.dao.MercadoDao;
import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.mejorEjecucion.pojo.Portafolio;
import com.pro.mejorEjecucion.service.ExcelService;
import com.pro.mejorEjecucion.service.ReporteService;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.vo.MejorEjecucionPKVO;
import com.pro.pap.mercados.vo.MejorEjecucionVO;

@Service
@Scope("prototype")
public class ReporteServiceImpl implements ReporteService {
	
	@Autowired
	private MercadoDao mercadoDao;
	@Autowired
	private CalculadorasDao calculadorasDao;
	@Autowired
	private ExcelService excelService;
	@Autowired 
	private MejorEjecucionService mejorEjecucionService;
	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;

	private PortafolioMovimiento portafolioMovimiento;
	private Date fechaOperacion;

	public PortafolioMovimiento getPortafolioMovimiento() {
		return portafolioMovimiento;
	}

	public void setPortafolioMovimiento(PortafolioMovimiento portafolioMovimiento) {
		this.portafolioMovimiento = portafolioMovimiento;
	}

	public Date getFechaOperacion() {
		return fechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	@Autowired
	private LoadProperties loadProperties;
	
	SimpleDateFormat formato = 
		    new SimpleDateFormat("yyyy-MM-dd", new Locale("es","ES"));
	
	@Override
	public byte[] generarReportt(Date fecha){
		   
		     //String fechaF = formato.format(fecha);
		
	       // List<Portafolio> listPortafolio = mercadoDao.getPortafolio(fechaF);
	        List<DesviacionEstandarCalculada> listaDesviacion = getMejorEjecucion(fecha);//calculadorasDao.listDesviacionEstandarCalculada(listPortafolio, fechaF);
		    try {
				return excelService.generarExcel(listaDesviacion) ;
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
		
	}
	
	@Override
	public void generarMejorEjecucion(){

		reporte(this.fechaOperacion,this.getPortafolioMovimiento());	
	}
	
	@Override
	public List<DesviacionEstandarCalculada> getMejorEjecucion(Date date){
		
		String fechaF = formato.format(date);
		
		
		
		  MejorEjecucionPKVO mejorEjecucionPKVOD = new MejorEjecucionPKVO();
		  MejorEjecucionVO mejorEjecucionVOD  = new MejorEjecucionVO();
		  
		  try {
			mejorEjecucionPKVOD.setFechaOperacion(formato.parse(fechaF));
			mejorEjecucionVOD.setMejorEjecucionPK(mejorEjecucionPKVOD);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		  
		  List<DesviacionEstandarCalculada> listDesv = null;
		  List<MejorEjecucionVO> listMejorEjecucion =  mejorEjecucionService.getByFechaOperacion(mejorEjecucionVOD);
		  
		  if(listMejorEjecucion != null && listMejorEjecucion.size() > 0){
			  listDesv = new ArrayList<DesviacionEstandarCalculada>();
			  
			  for (MejorEjecucionVO mejorEjecucionVO : listMejorEjecucion) {
				   DesviacionEstandarCalculada desvEst = new DesviacionEstandarCalculada();
				   
				  
				   desvEst.setTipoMovimiento(mejorEjecucionVO.getTipoMovimeinto());
				   desvEst.setFecha(formato.format(mejorEjecucionVO.getMejorEjecucionPK().getFechaOperacion()));
				   desvEst.setTipoValor(mejorEjecucionVO.getTipoValor());
				   desvEst.setEmisora(mejorEjecucionVO.getEmisora());
				   desvEst.setSerie(mejorEjecucionVO.getSerie());
				   desvEst.setPromPs(Double.toString(mejorEjecucionVO.getPrecioPromedio()));
				   desvEst.setAntPs(Double.toString(mejorEjecucionVO.getPrecioAnterior()));
				   desvEst.setDesvMult(mejorEjecucionVO.getDesviacion());
				   desvEst.setDesvPs(Double.toString(mejorEjecucionVO.getRango()));
				   desvEst.setMinPS();
				   desvEst.setPsAc(Double.toString(mejorEjecucionVO.getPrecioActual()));
				   desvEst.setMaxPs();
				   desvEst.setFueraDeRango(mejorEjecucionVO.getObservacion()!=null?true:false);
				   desvEst.setIdPortafolioMovimiento(mejorEjecucionVO.getMejorEjecucionPK().getIdPortaFolioMovimiento());			
				   listDesv.add(desvEst);
				   
				
			}
		  }
		
		return listDesv;
		
	}
	
	@Override
	public List<DesviacionEstandarCalculada> reporte(Date fecha,PortafolioMovimiento portafolioMovimientoObj){
		
		    String fechaF = formato.format(fecha);
		    
		    List<Portafolio> listPortafolio = mercadoDao.getPortafolio(fechaF);
		    final PortafolioMovimiento portafolioMovimiento = portafolioMovimientoObj;
		    
		    
		    Iterator<Portafolio> it = listPortafolio.iterator();
		    while (it.hasNext()) {
		    	Portafolio p = it.next();
		    	
		    	boolean idCrims  =  new  Long(p.getIdCrims()).longValue() == portafolioMovimiento.getIdCRIMS().longValue();
		    	boolean emisora =  p.getEmisora().contentEquals(portafolioMovimiento.getEmisora());
		    	boolean serie   =  p.getEmisora().contentEquals(portafolioMovimiento.getEmisora());
		    	 if( idCrims ==true && emisora == true && serie == true ){
				    	
				    	
				    }else{
				    	it.remove();
				    }
		    }
		    
		  
		    
		    List<DesviacionEstandarCalculada> listaDesviacion =null;
		    
		    
		    
		      MejorEjecucionPKVO mejorEjecucionPKVOD = new MejorEjecucionPKVO();
			  MejorEjecucionVO mejorEjecucionVOD  = new MejorEjecucionVO();
			  
			  try {
				mejorEjecucionPKVOD.setFechaOperacion(formato.parse(fechaF));
				mejorEjecucionVOD.setMejorEjecucionPK(mejorEjecucionPKVOD);
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			    //mejorEjecucionService.borrarPorFecha(mejorEjecucionVOD);
			    
			    
		    if(listPortafolio != null && listPortafolio.size() > 0 ){
	         listaDesviacion = calculadorasDao.listDesviacionEstandarCalculada(listPortafolio, fechaF);
	       
	        	
	        	  for (DesviacionEstandarCalculada desviacionEstandarCalculada : listaDesviacion) {
	  	        	 boolean fueraDRangoPs =  fueraDeRango(desviacionEstandarCalculada.getPsAc(),desviacionEstandarCalculada.getMaxPs(),desviacionEstandarCalculada.getMinPS());
	  				 if(fueraDRangoPs){
	  					 desviacionEstandarCalculada.setFueraDeRango(true);
	  					 
	  					Map<String, String> mapaParametros = new HashMap<String, String>();
						mapaParametros.put("tipovalor", desviacionEstandarCalculada.getTipoValor());
						mapaParametros.put("emisora", desviacionEstandarCalculada.getEmisora());
						mapaParametros.put("serie", desviacionEstandarCalculada.getSerie());
						mapaParametros.put("idCrims", desviacionEstandarCalculada.getIdCrims()+"");
						
						mapaParametros.put("url", "<a href = '"+ loadProperties.getProperty("config", "url.email")+desviacionEstandarCalculada.getIdPortafolioMovimiento()+"'>Link</a>");
						
 
						emailService.setDataE(loadProperties.getProperty("config", "MEJOR_EJECUCION_FUERA_DE_RANGO"), mapaParametros, "jlmunguia@mailprocp.com", "");
						emailService.run();
	  					
	  				 }
	  				 
	  				 
				/*		Map<String, String> mapaParametros = new HashMap<String, String>();
						mapaParametros.put("tipovalor", desviacionEstandarCalculada.getTipoValor());
						mapaParametros.put("emisora", desviacionEstandarCalculada.getEmisora());
						mapaParametros.put("serie", desviacionEstandarCalculada.getSerie());
						mapaParametros.put("idCrims", desviacionEstandarCalculada.getIdCrims()+"");
						
						emailService.setData(16, mapaParametros, "jlmunguia@mailprocp.com", "");
						emailService.run();*/
	  				 
	  				 
	  				 
	  				  MejorEjecucionPKVO mejorEjecucionPKVO = new MejorEjecucionPKVO();
	  				  MejorEjecucionVO mejorEjecucionVO  = new MejorEjecucionVO();
	  				  
	  				  	  				  
	  				  
	  				  try {
						mejorEjecucionPKVO.setFechaOperacion(formato.parse(fechaF));
						mejorEjecucionPKVO.setIdPortaFolioMovimiento(desviacionEstandarCalculada.getIdPortafolioMovimiento()); 
						mejorEjecucionPKVO.setiDcrims(desviacionEstandarCalculada.getIdCrims());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
	  				 
	  			    	  			     
	  				mejorEjecucionVO.setDesviacion(desviacionEstandarCalculada.getDesvMult());
	  				mejorEjecucionVO.setEmisora(desviacionEstandarCalculada.getEmisora());
	  				mejorEjecucionVO.setMejorEjecucionPK(mejorEjecucionPKVO);
	  				mejorEjecucionVO.setObservacion(desviacionEstandarCalculada.isFueraDeRango() == true ?" fuera de rango" : null);
	  				mejorEjecucionVO.setPrecioActual(Double.parseDouble(desviacionEstandarCalculada.getPsAc()));
	  				mejorEjecucionVO.setPrecioAnterior(Double.parseDouble(desviacionEstandarCalculada.getAntPs()));
	  				mejorEjecucionVO.setPrecioMaximo(Double.parseDouble(desviacionEstandarCalculada.getMaxPs()));
	  				mejorEjecucionVO.setPrecioMinimo(Double.parseDouble(desviacionEstandarCalculada.getMinPS()));
	  				mejorEjecucionVO.setRango(Double.parseDouble(desviacionEstandarCalculada.getDesvPs()));
	  				mejorEjecucionVO.setPrecioPromedio(Double.parseDouble(desviacionEstandarCalculada.getPromPs()));
	  				mejorEjecucionVO.setSerie(desviacionEstandarCalculada.getSerie());
	  				mejorEjecucionVO.setTipoMovimeinto(desviacionEstandarCalculada.getTipoMovimiento());
	  				mejorEjecucionVO.setTipoValor(desviacionEstandarCalculada.getTipoValor());
	  				mejorEjecucionVO.setEmisora(desviacionEstandarCalculada.getEmisora());
	  				
	  			     
	  				  
	  			      
	  			      try{
	  			    	  
	  			    	mejorEjecucionService.guardar(mejorEjecucionVO);
	  			    	

	  			      }catch(Exception e){
	  			    	  
	  			      };
	  			}
	        	  
	        }
		    
		  
		    
		    
		    
	      
	        return listaDesviacion;
		
	}
	
	
	
	public boolean fueraDeRango(String precioSucioAc,String maxPresioSucio,String minPrecioSucio){
		   boolean fueraDeRango  = true;
		    if( Double.parseDouble(precioSucioAc) >  Double.parseDouble(minPrecioSucio) && 	Double.parseDouble(precioSucioAc) < Double.parseDouble(maxPresioSucio)){
		    	return fueraDeRango = false;
		    }
		     
		   return fueraDeRango;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		this.generarMejorEjecucion();
		
	}

	@Override
	public List<DesviacionEstandarCalculada> reporte(Date fecha) {
		// TODO Auto-generated method stub
		return null;
	}
	
	

	
//	public boolean fueraDeRango(String precioSucio,double desvMult){
//		   boolean fueraDeRango  = false;
//		    if( Double.parseDouble(precioSucio) >  desvMult	){
//		    	return fueraDeRango = true;
//		    }
//		     
//		   return fueraDeRango;
//	}

}
