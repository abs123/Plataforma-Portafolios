package com.pro.pap.mercados.service.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.service.ConciliacionService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.vo.ArbolBalanzaCovaf;
import com.pro.pap.mercados.vo.Conciliacion;
import com.pro.pap.mercados.vo.CuentaCovaf;

@Service
public class ConciliacionServiceImpl implements ConciliacionService {

    private final Logger LOGGER = LoggerFactory.getLogger(ConciliacionServiceImpl.class);

	public final static int COM_ACTIVO = 1;
	public final static int CTAS_DE_ORDEN = 7;
	
	public Long getIdConciliacion(Date fecha, String clavePortafolio){
		Connection conn = null;
		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			PreparedStatement ps;
			conn = ds.getConnection();

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String sql = "select id from bitacoraConciliacion where fechaConciliacion='" + sdf.format(fecha) + "' and clave_portafolio = '" + clavePortafolio + "'";
			
			ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				return rs.getLong(1);
			}else{
				return 0l;
			}

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}
		return 0l;
	}

	public String saveConciliacion(String username, Date fecha, List<Conciliacion> listConciliacion, String status, String clavePortafolio){
		Connection conn = null;
		String msg = "No ocurrio nada.";
		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			PreparedStatement ps;
			conn = ds.getConnection();

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String sql = "";

			if(listConciliacion.size() > 0){

				sql = "select count(*) contador from bitacoraConciliacion where fechaConciliacion='" + sdf.format(fecha) + "' and status='AUTH' and clave_portafolio = '" + clavePortafolio + "'";

				ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();
				rs.next();
				if(rs.getInt("contador") == 0){
					
					Long id = getIdConciliacion(fecha, clavePortafolio);
					
					sql = "delete bitacoraConciliacionDetalle where idConciliacion=" + id.longValue();
					ps = conn.prepareStatement(sql);
					ps.execute();
					
					sql = "delete bitacoraConciliacion where id=" + id.longValue();
					ps = conn.prepareStatement(sql);
					ps.execute();

					sql = "insert into bitacoraConciliacion(fechaConciliacion, fechaAprobacion, diferencial, username, descripcion, status, clave_portafolio) "
							+ " values('"+ sdf.format(fecha) +"','"+ sdf.format(new Date()) +"',0.0,'"+ username +"','Conciliacion aprobada.','" + status + "', '" + clavePortafolio + "')";
					ps = conn.prepareStatement(sql);
					ps.execute();

					sql = "select id from bitacoraConciliacion where fechaConciliacion='" + sdf.format(fecha) + "' and clave_portafolio = '" + clavePortafolio + "'";
					ps = conn.prepareStatement(sql);
					ResultSet rsIdCon = ps.executeQuery();
					rsIdCon.next();
					int idCon = rsIdCon.getInt("id");

					sql = "";
					for(Conciliacion con : listConciliacion){
						
						if(con.getArbolesBalanzaCovaf()==null){
							List<ArbolBalanzaCovaf> arbs = new ArrayList<ArbolBalanzaCovaf>();
							ArbolBalanzaCovaf arb = new ArbolBalanzaCovaf();
							arb.setCuentaCovaf(new CuentaCovaf("SIN INFORMACION"));
							arbs.add(arb);
							con.setArbolesBalanzaCovaf(arbs);
						}
						
						sql += "insert into bitacoraConciliacionDetalle(portafolio, descripcion, cuentaInfonavit, cuentaCovaf, montoInfonavit, montoCovaf, idConciliacion, categoria, reglaOper) "
								+ "values('"+ con.getPortafolio() +"','"+ con.getDescripcion() +"','"+ con.getCuentaInfonavitFormatted() +"','"+ con.getCuentasCovafCsv() +"',"+ con.getMontoInfonavit() +","+ con.getMontoCovafTotal() +","+ idCon +",'"+ con.getCategoriaConciliacion().getCategoria() +"','"+ con.getCategoriaConciliacion().getReglaOper() +"'); \r\n";

					}

					ps = conn.prepareStatement(sql);
					ps.execute();

					ps.close();

					msg = "Conciliacion aprobada.";
				}else{
					msg = "Ya existe conciliacion aprobada para la fecha seleccionada.";
				}
			}

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return msg;
	}

//	public byte[] exportConciliacion2Excel(List<Conciliacion> lista, Long idBitacora) throws Exception{
//
//		byte[] xlsfile = null;
//		try{
//
//			List<String> titles = new ArrayList<String>(); 
//			titles.add("Conciliacion antes de ser aprobada.");
//			titles.add("");
//
//			List<Conciliacion> listTotales = conciliacionService.getTotalesList(idBitacora);
//
//			xlsfile = excelExportUtils.transformListConciliacion2ExcelFile(titles, 
//					new String[]{"Portafolio","Descripcion","Cuenta Infonavit","Monto Infonavit","Cuentas Covaf","Monto Covaf","Dif","Categoria","","Total Infonavit","Total Covaf","Dif Total"},
//					lista, listTotales, idBitacora);
//
//		}catch(Exception e){
//			LOGGER.error("", e);
//			throw e;
//		}
//
//		return xlsfile;
//	} 
//
//	public List<Conciliacion> getTotalesList(Long idBitacora){
//
//		List<Conciliacion>  listaTotales = new ArrayList<Conciliacion>();
//
//		listaTotales = this.getTotales(idBitacora);
//
//		return listaTotales;
//	}

//	public List<Conciliacion> getTotalesList(List<Conciliacion> lista){
//
//		List<Conciliacion>  listaTotales = new ArrayList<Conciliacion>();
//
//		Map<Integer, Conciliacion> mapaTotales = this.getTotales(lista);
//
//		if(mapaTotales != null){
//			for(Entry<Integer, Conciliacion> c:mapaTotales.entrySet()){
//				listaTotales.add(c.getValue());
//			}
//		}
//
//		return listaTotales;
//	}
	
//	public Map<Integer, Conciliacion> getTotales(List<Conciliacion> lista){
//		Map<Integer, Conciliacion> mapaTotales = new HashMap<Integer, Conciliacion>();
//		if(lista.size() > 0){
//
//			Double montoInfonavit = 0D;
//			Double montoCovaf = 0D;
//
//			for( int x=0; x < lista.size(); x++ ){
//				boolean grupoConcilIgual = false;
//				boolean alcanzoLimite = false;
//
//				if( x + 1 == lista.size())
//					alcanzoLimite = true;
//
//				Conciliacion concil = lista.get(x);
//				Conciliacion concilSig =  alcanzoLimite ?  lista.get(x) : lista.get(x + 1) ;
//
//				int clasificConcil = concil.getCategoriaConciliacion().getGrupoOrden();
//				int clasificConcilSig = concilSig.getCategoriaConciliacion().getGrupoOrden();
//
//				if( clasificConcil == clasificConcilSig ){
//					int mult = 1;
//					if(clasificConcil == COM_ACTIVO || clasificConcil == CTAS_DE_ORDEN ){
//						mult = concil.getCategoriaConciliacion().getReglaOper().charAt(1) == '+' ? 1 : -1;
//					}
//					montoInfonavit = montoInfonavit.doubleValue()  + concil.getMontoInfonavit().doubleValue() ;
//					montoCovaf = montoCovaf + (concil.getMontoCovafTotal().doubleValue() * mult) ;
//					grupoConcilIgual = true;
//				}
//
//				if( !grupoConcilIgual || alcanzoLimite ){
//					Conciliacion contot = new Conciliacion();
//					contot.setCategoriaConciliacion(concil.getCategoriaConciliacion());
//					contot.getCategoriaConciliacion().setReglaOper(getNaturalezaCuentaOperacion(concil.getCategoriaConciliacion().getGrupoOrden()));
//					contot.setDescripcion("TOTAL");
//					contot.setMontoInfonavit(montoInfonavit);
//					contot.setMontoCovafTotal(montoCovaf);
//					contot.getMontoDif();
//
//					mapaTotales.put(concil.getCategoriaConciliacion().getGrupoOrden(), contot);
//
//					montoInfonavit = 0D;
//					montoCovaf = 0D;
//				}
//
//			}
//		}
//		return mapaTotales;
//	}
	
	public void addTotales(List<Conciliacion> lista){
		if(lista.size() > 0){
			
			int orderAnt = lista.get(0).getCategoriaConciliacion().getGrupoOrden();
			Conciliacion contot = new Conciliacion();
			contot.setCategoriaConciliacion(lista.get(0).getCategoriaConciliacion());
			contot.setDescripcion("TOTAL");
			contot.setMontoInfonavit(0d);
			contot.setMontoCovafTotal(0d);
			contot.getCategoriaConciliacion().setReglaOper(getNaturalezaCuentaOperacion(orderAnt));
			
			for(int x=0; x < lista.size(); x++){
				Conciliacion concil = lista.get(x);
				
				int concilLevelClasif = concil.getCategoriaConciliacion().getGrupoOrden();
				if( concilLevelClasif == contot.getCategoriaConciliacion().getGrupoOrden() ){
					int mult = 1;
					if(concil.getCategoriaConciliacion().getCategoria().equals("COM ACTIVO") || concil.getCategoriaConciliacion().getCategoria().equals("CTAS DE ORDEN") ){
						mult = concil.getCategoriaConciliacion().getReglaOper().charAt(1)=='+' ? 1 : -1;
					}
					contot.setMontoInfonavit( contot.getMontoInfonavit().doubleValue() + concil.getMontoInfonavit().doubleValue() );
					contot.setMontoCovafTotal( contot.getMontoCovafTotal().doubleValue() + (concil.getMontoCovafTotal().doubleValue() * mult) );
					
				}else{
					contot.getMontoDif();
					lista.add(x, contot);
					contot = new Conciliacion();
					orderAnt = lista.get(x+1).getCategoriaConciliacion().getGrupoOrden();
					contot.setCategoriaConciliacion(lista.get(x+1).getCategoriaConciliacion());
					contot.setDescripcion("TOTAL");
					contot.setMontoInfonavit(0d);
					contot.setMontoCovafTotal(0d);
					contot.getCategoriaConciliacion().setReglaOper(getNaturalezaCuentaOperacion(orderAnt));
				}
				
			}
			contot.getMontoDif();
			lista.add(contot);
		}
	}
	
	public String getNaturalezaCuentaOperacion(int ordenGrupo){
		String val = "++";
		switch(ordenGrupo){
		case 1:
			val = "+-";
			break;
		case 2:
			val = "++";
			break;
		case 3:
			val = "++";
			break;
		case 4:
			val = "++";
			break;
		case 5:
			val = "+-";
			break;
		case 6:
			val = "++";
			break;
		case 7:
			val = "+-";
			break;
		}
		return val;
	}


//	private List<Conciliacion> getTotales(Long idBitacora ){
//		Conciliacion conciliacionTotal = null;
//		List<Conciliacion> listaConciliacionTotal = new ArrayList<Conciliacion>();
//		String cuentas = "";
//
//		boolean crear = false;
//		String texto = "";
//		for (int intGrupoOrden = 1; intGrupoOrden < 8; intGrupoOrden++){
//			switch(intGrupoOrden){
//			case 1: //"ACTIVO":
//				crear = true;
//				cuentas = "'11','12','15','19','24'";
//				texto ="Total Activo";
//				break;
//			case 2: //"PASIVO":
//				crear = true;
//				cuentas = "'22','23'";
//				texto ="Total Pasivo";
//				break;
//			case 3: //"CAPITAL":
//				crear = true;
//				texto ="Total Capital";
//				cuentas = "'31'";
//				break;
//			case 4: //"CTAS RES INGRESOS":
//				texto ="Total Ctas Res Ingresos";
//				crear = true;
//				break;
//			case 5: //"CTAS RES EGRESOS":
//				crear = true;
//				texto ="Total de Egresos";
//				cuentas = "'51'";
//				break;
//			case 6: //"CTA RES INGRESOS":
//				crear = true;
//				texto ="Total de Ingresos";
//				cuentas = "'41','61'";
//				break;
//			case 7: //"CTAS DE ORDEN":
//				crear = true;
//				texto ="Total Cuentas de Orden";
//				cuentas = "'81'";
//				break;
//			}
//
//			if(crear){
//
//				try {
//					conciliacionTotal = conciliacionAprobadoService.getMontosByIdAndCuentas(idBitacora, cuentas);
//					conciliacionTotal.setDescripcion("TOTAL");
////					conciliacionTotal.getCategoriaConciliacion().setReglaOper(reglaOper);
//					listaConciliacionTotal.add(conciliacionTotal);
//				} catch (Exception e) {
//					crear = false;
//					LOGGER.error("", e);
//				}
//
//			}
//		}
//
//		return listaConciliacionTotal;
//	}

}
