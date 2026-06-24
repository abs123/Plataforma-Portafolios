package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.pro.base.LoadProperties;
import com.pro.mejorEjecucion.pojo.Portafolio;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.ActualizaEstatusService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mf.config.AbstractHttpServlet;
import com.pro.pap.utils.CustodioUtil;

import pro.pt.log.InsertaError;
import servicios.OperacionesStub;
import servicios.OperacionesStub.CargaOperacion;
import servicios.OperacionesStub.CargaOperacionResponse;


@WebServlet("/custodioSaveServlet")
public class custodioSaveServlet extends AbstractHttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(custodioSaveServlet.class);
	private static final long serialVersionUID = 1L;

	@Autowired
	UsuarioService usuarioService;
	
	@Autowired
	PortafolioMovimientoService portafolioMovimientoService;

	@Autowired
	private ActualizaEstatusService actualizaEstatusService;
	
	@Autowired
	private DataSource dataSource;

	@Autowired
	private LoadProperties loadProperties;

	public custodioSaveServlet() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();//sessiones
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);


		String MensajeError = "";
		String[] updater = null;

		if(!CustodioUtil.isEnvioCustodioOcupado()){			
			CustodioUtil.setEnvioCustodioOcupado(true);
			Connection conn = null;
			try {
				conn=null;
				//-----------------
				boolean StatusUpdateCustodio = false;
				String tipoError = "";
				//-------------------
				//se define el formato del numero para las siguiente variables 
				NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("US"));
				//formato de fecha
				SimpleDateFormat dateFormatterY = new SimpleDateFormat("yyyyMMdd");
				//se obtine una ruta mediante servletContext
				//ServletContext context = getServletContext();
				LOGGER.info(loadProperties.getProperty("rutas","rutaCustodio"));	

				LOGGER.info("Empiezo");
				//obtine el nombre de los parametros pasados al servlet
				Enumeration attributeNames = request.getParameterNames();

				conn = dataSource.getConnection();  

				String mensaje = "";
				//EJEMPLO attributeNames [gridbox_63_0, gridbox_64_0, gridbox_65_0]
				while(attributeNames.hasMoreElements()) {
					String current = (String) attributeNames.nextElement();//combierte sus atributos en string y los pasa a la variable}
					//imprime el nombre y obtiene su valor para mostrarlo en pantalla
					LOGGER.info(current + "=" + request.getParameter(current));
					//se obtiene una arreglo a partir de la separacion de guion bajo _
					updater = current.split("_");
					String status = "CONFIRMADA";
					//si el nombre del parametro es igual con 1 devuelve true
					if (request.getParameter(current).equalsIgnoreCase("1")){
						if(!this.esChequeraEnDolares(updater[1])){
							//se prepara la consula Anterior antes de 1ISP
							//String select = "SELECT p.*, c.*, port.cveCustodio, datediff(d, p.fechaliquidacion, p.fechavencimiento) difdias FROM PortafolioMovimiento p "
							//		+ " LEFT JOIN PortafolioContrapartes c on p.contraparte = c.idcrims and p.cvePortafolio = c.cvePortafolio "
							//		+ " LEFT JOIN portafolio port ON p.cvePortafolio = port.cveportafolio WHERE p.status = 'CONFIRMADA' AND p.id = " + updater[1];
							
							String select = "SELECT p.Id ,p.cvePortafolio ,p.Status ,p.TipoMovimiento "
									+ " ,case when p.tipoValor =  '1ISP' then '1I' else p.tipoValor end as tipoValor "
									+ " ,p.Emisora ,p.Serie ,p.TasaCupon ,p.FechaVencimiento "
									+ " ,p.FechaOperacion ,FechaLiquidacion ,Contraparte ,Titulos ,PrecioLimpio ,Monto "
									+ " ,p.Tasa ,p.PrecioSucio ,p.Comision ,p.Impuesto ,p.MontoSucio ,p.Usuario ,p.IdCRIMS "
									+ " ,p.URLCartaConfirmacion ,p.MatutinoVespertino ,p.Modulo,p.MonedaOperacion ,p.MonedaInstrumento "
									+ " ,p.TipoCambio ,p.TipoLiquidacion ,p.subtipo ,p.ClasificacionInstrumento ,p.consecutivo ,p.referencia "
									+ " ,p.folio_custodio ,p.cajon_origen ,p.cajon_destino ,p.TipoMovimientoCustodio ,p.tipo_operacion_custodio "
									+ " ,p.cliente_custodio ,p.contrato_origen ,p.contrato_destino ,p.cuenta_origen ,p.cuenta_destino  ,p.chequera_origen "
									+ " ,p.chequera_destino ,p.beneficiario  ,p.comentarios, c.*, port.cveCustodio, datediff(d, p.fechaliquidacion, p.fechavencimiento) difdias FROM PortafolioMovimiento p  "
									+ " LEFT JOIN PortafolioContrapartes c on p.contraparte = c.idcrims and p.cvePortafolio = c.cvePortafolio  "
									+ " LEFT JOIN portafolio port ON p.cvePortafolio = port.cveportafolio WHERE p.status = 'CONFIRMADA' AND p.id = " + updater[1];
							LOGGER.info(select);
							PreparedStatement psSelect = conn.prepareStatement(select);
							ResultSet rsSelect = psSelect.executeQuery();//ejecuta consulta 

							if (rsSelect.next()){
								String referencia = rsSelect.getString("idCRIMS");
								if(referencia != null){
									referencia = dateFormatterY.format(new Date()) + referencia.substring(referencia.length() - 5);  
								}else{
									referencia = dateFormatterY.format(new Date()) + updater[1];  
								}
								mensaje += "Se envio al Custodio la orden con Folio: " +  updater[1] + "(  Contraparte: "+rsSelect.getString("NombreContraparte")+" Instrumento: "+ rsSelect.getString("TipoValor") +" " +rsSelect.getString("Emisora")+" " +rsSelect.getString("Serie") +" | Monto: $"+numberFormatter.format(rsSelect.getDouble("monto"))+" | T�tulos:"+numberFormatter.format(rsSelect.getDouble("titulos"))+" )<br>\n";

								//Genera Carta para este movimiento y asignarsela
								LOGGER.info("Empiezo Cartas");
								CartasConfirmacion cc = new CartasConfirmacion ( );

								String carta = cc.creaCustodio(loadProperties.getProperty("rutas","rutaCartas"), loadProperties.getProperty("rutas","rutaTemplateCartas") + "TemplateCartasConfirmacion.pdf"  , rsSelect.getString("TipoMovimiento"),
										rsSelect.getString("TipoValor") + "_" + rsSelect.getString("Emisora") + "_" + rsSelect.getString("Serie") , rsSelect.getDate("FechaVencimiento"), 
										"MXN", rsSelect.getDouble("titulos"), rsSelect.getDouble("monto"), rsSelect.getDate("FechaOperacion"), rsSelect.getDate("FechaLiquidacion"), 
										rsSelect.getDouble("precioLimpio"), rsSelect.getDouble("precioSucio"), rsSelect.getString("Contraparte"), rsSelect.getDouble("tasa"), rsSelect.getDouble("MontoSucio"),
										rsSelect.getDouble("Comision"), rsSelect.getDouble("Impuesto"), rsSelect.getDouble("MontoSucio"), rsSelect.getString("Nombrecontraparte"), rsSelect.getString("NumeroContrato"), 
										referencia, rsSelect.getString("IDCustodio"), rsSelect.getString("cveCustodio"), rsSelect.getInt("difdias"));
								LOGGER.info("Termino Cartas");

								try {

									// Se revisa si existe la contraparte.
									if (rsSelect.getString("Nombrecontraparte")==null || rsSelect.getString("Nombrecontraparte").equals("null") 
											|| rsSelect.getString("Nombrecontraparte").equals("") || rsSelect.getString("Nombrecontraparte").isEmpty()){
										throw new Exception("La contraparte " + rsSelect.getString("Contraparte") + " no esta registrada en el portafolio " + rsSelect.getString("cvePortafolio"));
									}

									String flagCustodio = loadProperties.getProperty("custodio_v2","custodio.send");
									LOGGER.info("bandera de envio custodio valor: " + flagCustodio);
									if(flagCustodio!=null && flagCustodio.equals("true")){
										LOGGER.info("entro envio custodio " );
										if(loadProperties.getProperty("custodio_v2", "custodio.crea.operacion.valores.version").equals("1")){
											//Descomentar desde aqui
											OperacionesStub operacionesStub = new OperacionesStub(loadProperties.getProperty("custodio_v2", "custodio.wsdl.captura.valores.v2") );
											CargaOperacion co = new CargaOperacion();
											LOGGER.info(carta);
											co.setIn0(carta);
											co.setIn1("TRINFO01");
											CargaOperacionResponse cor = null; 
											cor = operacionesStub.cargaOperacion(co);
											LOGGER.info(cor.getOut());
											InsertaError.InsertarExito(carta, cor.getOut(), conn);
											status = "CAPTURADA";
											//Descomentar Hasta aqui
										}else if(loadProperties.getProperty("custodio_v2", "custodio.crea.operacion.valores.version").equals("2")){
											PortafolioMovimiento portafolioMovimiento = portafolioMovimientoService.findById(Long.parseLong((updater[1])));
											if(portafolioMovimiento != null){
												carta = carta.replace("\r", "").replace("\n", "");
												portafolioMovimientoService.creaOperacionValoresV2(portafolioMovimiento, carta,usuarioCustodio  );
												if(portafolioMovimiento.getRespuesta().equals("OK")){
													portafolioMovimiento.setStatus("CAPTURADA");
													status = "CAPTURADA";
													actualizaEstatusService.actualizarByFolioCustodio(portafolioMovimiento,usuarioCustodio);
													//TODO: hiv: poner metodo para actualizar tipo movimiento custodio
												}else{
													tipoError = " Folio = " + updater[1] + ", Error Eguard ExcepcionException: " + portafolioMovimiento.getRespuestaCustodio() + ".::";
													throw new Exception(portafolioMovimiento.getRespuestaCustodio());
												}

											}
											InsertaError.InsertarExito(carta, portafolioMovimiento.getRespuestaCustodio(), conn);
										}
									} else {
										LOGGER.info(" la bandera esta apagada ");
										status = "CAPTURADA";
									}

									StatusUpdateCustodio = true;

								} catch (Exception e) {

									LOGGER.error("", e);
									InsertaError.InsertarError(carta, e, conn);

									StatusUpdateCustodio = false;
									tipoError = " Folio = " + updater[1] + " : " + rsSelect.getString("TipoValor") + "_" + rsSelect.getString("Emisora") + "_" + rsSelect.getString("Serie") + "_" + rsSelect.getString("Contraparte") + " : " + e.getMessage() + ". Excepcion.::";
									tipoError = " Folio = " + updater[1] + ", Error Eguard ExcepcionException: " + e.getMessage() + ",";
								}

								if(StatusUpdateCustodio){

									String update  = "update portafoliomovimiento set status = '" + status + "', referencia = '" + referencia + "' where id = ?";//consulta a ejecutar
									//lla a la clase logger que cuarda logs en la BD
									//logger.log(conn, "ConfOP", "Se envió a custodio la orden con id =" + ""+updater[1]+"", (String)session.getAttribute("AttrUserName"), "OK");
									//prepara para su ejecucion del query muchas veces y sustitullendo parametros
									PreparedStatement psUpdate = conn.prepareStatement(update);

									//sustituye el ? por un id	                
									psUpdate.setInt(1, Integer.parseInt(updater[1]));
									psUpdate.execute();//ejecuta el query
									psUpdate.close();//cierra conexion

								}else{
									MensajeError += tipoError;
								}


							}else{
								MensajeError += "ERROR 5 : Previo Envio : No se envio el registro con id: " + updater[1] + ", posiblemente ya se procesó.::";
								LOGGER.info("ERRPI-CSS: No se envio el registro con id: " + updater[1] + ", posiblemente ya se procesó.");
							}
						}else{
							String update  = "update portafoliomovimiento set status = 'CUSTODIO' where id = ?";//consulta a ejecutar
							PreparedStatement psUpdate = conn.prepareStatement(update);             
							psUpdate.setInt(1, Integer.parseInt(updater[1]));
							psUpdate.execute();//ejecuta el query
							psUpdate.close();//cierra conexion
						}
					}       

				}

				LOGGER.info(mensaje);
				LOGGER.info("MensaajeError = " + MensajeError);

				session.setAttribute("MensajeError", MensajeError);
				response.sendRedirect("envioCustodio.jsp");

			}catch(Exception e){
				MensajeError += "ERROR 5 : Previo Envio : No se envio el registro con id: " + updater[1] + ", posiblemente ya se procesó.::";
				LOGGER.info("ERRPI-CSS: No se envio el registro con id: " + updater[1] + ", posiblemente ya se procesó.");
				session.setAttribute("MensajeError", MensajeError);

				LOGGER.error("", e);
				LOGGER.info(e.getMessage());

			}finally{
				CustodioUtil.setEnvioCustodioOcupado(false);
				try{
					if(conn!=null){
						conn.close();
					}
				}catch(Exception e){
					LOGGER.error("", e);
				}
			}

		}else{
			LOGGER.info("No se pudo realizar el envio porque ya hay una operacion en proceso.");
			session.setAttribute("MensajeError", "ERROR 6 : PROCESO OCUPADO : No se pudo realizar el envio porque ya hay una operacion en proceso.::");
			response.sendRedirect("envioCustodio.jsp");
		}

	}

    private boolean esChequeraEnDolares(String id) {
        try {
			String select = "SELECT p.*, c.*, port.cveCustodio, datediff(d, p.fechaliquidacion, p.fechavencimiento) difdias FROM PortafolioMovimiento p "
					+ " LEFT JOIN PortafolioContrapartes c on p.contraparte = c.idcrims and p.cvePortafolio = c.cvePortafolio "
					+ " LEFT JOIN portafolio port ON p.cvePortafolio = port.cveportafolio WHERE p.tipovalor = 'CHD' AND p.status = 'CONFIRMADA' AND p.id = " + id ;
			LOGGER.info(select);
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Portafolio> number = jdbcTemplate.query(select, new RowMapper<Portafolio>(){
                @Override
                public Portafolio mapRow(ResultSet rs, int rowNum) throws SQLException {
                	Portafolio portCartera = new Portafolio();
                	portCartera.setiDPort((rs.getObject("id"))!=null ? (Integer) rs.getInt("id"):null );
                	
                    return portCartera;
                }
            });
            if (number != null && number.size() > 0) {
                return true;
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return false;
    }

}
