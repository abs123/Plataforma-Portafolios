package com.pro.calculadoras.services.impl;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePart;
import com.google.api.services.gmail.model.MessagePartBody;
import com.google.api.services.gmail.model.MessagePartHeader;
import com.google.api.services.gmail.model.ModifyMessageRequest;
import com.pro.base.LoadProperties;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.AlertaVO;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.GmailService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.Utilities;

@Service
public class GmailServiceImpl implements GmailService {

	private static  Logger LOGGER = LoggerFactory.getLogger(GmailServiceImpl.class);
	@Autowired
	private ApplicationContext context;

	@Autowired
	private EstadoTransferService cestadoTransfer;

	
	@Autowired
	private Util util;
	
	@Autowired
	private LoadProperties loadProperties;

	/** Application name. */
	private   String APPLICATION_NAME = "CALCULADORAS";

	/** Directory to store user credentials for this application. */
	//private  java.io.File DATA_STORE_DIR = new java.io.File(loadProperties.getProperty("indeval","correo.invedal.store.credentials"));

	/** Global instance of the {@link FileDataStoreFactory}. */
	//private static FileDataStoreFactory DATA_STORE_FACTORY;

	/** Global instance of the JSON factory. */
	private JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();

	/** Global instance of the HTTP transport. */
	private static HttpTransport HTTP_TRANSPORT;

	private static  List<String> SCOPES = Arrays.asList(GmailScopes.GMAIL_LABELS, GmailScopes.GMAIL_READONLY, GmailScopes.GMAIL_MODIFY);

	 {
		try {
			HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
			
		}catch (IOException e) {
			LOGGER.error("Error al crear archivo de credencial indeval", e);
		} catch (Throwable t) {
			LOGGER.error("Error al iniciar capa de transporte", t);
		}
	}

	@Override
	public ArchivoVO revisaCorreoIndevalYDescarga(ArchivoVO archivoVO, ArchivoService archivoService){
		SimpleDateFormat formatoFechaArchivo =  new SimpleDateFormat("yyyyMMdd");	
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Inicia proceso de busqueda del archivo en correo gmail " );
		List<AlertaVO> listaAlertas = new ArrayList<>();
		int subprocesosOK =0;
		int subprocesosError = 0;

		String StrFecha = archivoVO.getStrFechaArchivo() ;
		Date fecha = archivoVO.getDateFechaArchivo() ;
		int cveArchivo = archivoVO.getClaveArchivo();
		boolean reproceso  = archivoVO.getReProceso();
		

		try {
			archivoVO = archivoService.obtenerIndeval(cveArchivo, reproceso, archivoVO.getStrFechaArchivo());
			
			
			if(archivoVO != null ) {
				//en horario de procesamiento
				
				archivoVO.setStrFechaArchivo(StrFecha); 
				archivoVO.setDateFechaArchivo(fecha);

				archivoVO.setNombreArchivo(util.actualizaNombreConFecha(archivoVO));
				archivoVO.setRutaDescarga(util.actualizaRutaConFecha(archivoVO));
				archivoVO.setRutaLocal(util.getHOME_LOCAL() + archivoVO.getStrFechaArchivo() + File.separator);
				archivoVO.setTieneHijos(true);
				archivoVO.setReProceso(reproceso);
				
				
				archivoService.obtenArchivosSubProcesoIndeval(archivoVO);
				
				LOGGER.info("reproceso: " + archivoVO.getReProceso() + " , ExisteArchivoCargadoExitosamente: " +  !cestadoTransfer.existeArchivoCargadoExitosamente(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), null));
				
				if(archivoVO.getReProceso()  || !cestadoTransfer.existeArchivoCargadoExitosamente(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), null)){
					cestadoTransfer.insertarEstadoTransfer(archivoVO, Constantes.EDOTRAN_EN_PROCESO);
					boolean resultadoGeneral  = true;
					for(ArchivoVO proceso: archivoVO.getListaArchivoVO()){
						LOGGER.info("ArchivoHijo:  " + proceso.getClaveArchivo() + " de " +  archivoVO.getClaveArchivo());
						AlertaVO alerta = new AlertaVO();
						alerta.setIdArchivoVO(archivoVO.getClaveArchivo());
						if(archivoVO.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null)) {
							cestadoTransfer.insertarEstadoTransfer(proceso, Constantes.EDOTRAN_EN_PROCESO);
							try {
								
								boolean resultadoCarga  = cargaArchivoIndeval(proceso, archivoService);
								if (resultadoCarga) {
									proceso.setEstatusCarga(Constantes.EDOTRAN_CARGAEXITOSA);
									proceso.setExisteOrigen(Constantes.EDOTRAN_CARGAEXITOSA);
									cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
									

									alerta.setType(Constantes.EDOTRAN_CARGAEXITOSA);
									alerta.setMessage("se obtuvo el archivo " + proceso.getNombreArchivo() + " del correo de indeval exitosamente");
									alerta.setEsSubproceso(true);
									listaAlertas.add(alerta);
									subprocesosOK ++;
								}else {
									resultadoGeneral = false;
									proceso.setEstatusCarga(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
									proceso.setExisteOrigen(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
									cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);

									alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
									alerta.setMessage("No se obtuvo el archivo " + proceso.getNombreArchivo() + " del correo de indeval");
									alerta.setEsSubproceso(true);
									listaAlertas.add(alerta);
									subprocesosError ++;
								}

							} catch (IOException ioe) {
								LOGGER.error("Error al consultar el correo dei indeval", ioe);

								cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
								resultadoGeneral = false;

								alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_ORIGEN.replace("@@@@", "CUSTODIO").replace("&&&&",archivoVO.getClaveArchivo().toString() ));
								alerta.setEsSubproceso(false);
								listaAlertas.add(alerta);
							}
						}
					}
					if(resultadoGeneral) {
						archivoVO.setEstatusCarga(Constantes.EDOTRAN_CARGAEXITOSA);
						archivoVO.setExisteOrigen(Constantes.EDOTRAN_CARGAEXITOSA);
						cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(),Constantes.EDOTRAN_CARGAEXITOSA );

					}else {
						archivoVO.setEstatusCarga(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
						archivoVO.setExisteOrigen(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
						cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(),Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
					}

					if (archivoVO.getListaArchivoVO().size() > 0 && archivoVO.getListaArchivoVO().size()== subprocesosOK) {
						AlertaVO alertaGral = new AlertaVO();
						alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
						alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_EXITO.replace("@@@@",  archivoVO.getClaveArchivo().toString()));
						alertaGral.setType(Constantes.EDOTRAN_CARGAEXITOSA);
						alertaGral.setEsSubproceso(false);
						listaAlertas.add(0,alertaGral);
					}else if(archivoVO.getListaArchivoVO().size() > 0 && archivoVO.getListaArchivoVO().size()== subprocesosError){
						AlertaVO alertaGral = new AlertaVO();
						alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
						alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@",  archivoVO.getClaveArchivo().toString()));
						alertaGral.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
						alertaGral.setEsSubproceso(false);
						listaAlertas.add(0,alertaGral);
					}else if(archivoVO.getListaArchivoVO().size() > 0 ){
						AlertaVO alertaGral = new AlertaVO();
						alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
						alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_INCOMPLETO.replace("@@@@",  archivoVO.getClaveArchivo().toString()));
						alertaGral.setType(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
						alertaGral.setEsSubproceso(false);
						listaAlertas.add(0,alertaGral);
					}
				}
				
				archivoVO.setListAlertaVO(listaAlertas);
				LOGGER.info("idArchivo " + archivoVO.getClaveArchivo() + " Finaliza el proceso de indeval cartera liquidada y estatus general: " + archivoVO.getEstatusCarga());
			}	
		}catch(Exception e ) {
			e.printStackTrace();
		}
		return archivoVO;
	}

	private Boolean cargaArchivoIndeval(ArchivoVO proceso, ArchivoService archivoService) throws IOException{
		
		LOGGER.info("idArchivo " + proceso.getClaveArchivo() + " entra a cargar archivo a sftp");
		SimpleDateFormat formatoFecha =  new SimpleDateFormat("yyyy/MM/dd");	
		SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy HH:mm:ss", Locale.US);
		Boolean exito = false;
		
		// Build a new authorized API client service.
		Gmail service = getGmailService();
		String user = "me";

		LOGGER.info("Revisando mensajes del dia " + formatoFecha.format(proceso.getDateFechaArchivo()));
		
		//TODO: VALIDAR REMITENTE DE BBVA QUE CONTENGA EN EL ASUNTO REPORTE INDEVAL INFONAVIT (Aplica para reenvio y 1er correo) el has:attachment que contenga archivos adjuntos y que sea del dia 
		String query = "from: @bbva.com  has:attachment after:" + formatoFecha.format(proceso.getDateFechaArchivo()) + " before:" +  formatoFecha.format(Utilities.sumaDias(proceso.getDateFechaArchivo(), 1));
		
		
		ListMessagesResponse response = service.users().messages().list(user).setQ(query).execute();
		List<Message> messages = new ArrayList<Message>();

		while (response.getMessages() != null) {
			messages.addAll(response.getMessages());
			if (response.getNextPageToken() != null) {
				String pageToken = response.getNextPageToken();
				response = service.users().messages().list(user).setQ(query).setPageToken(pageToken).execute();
			} else {
				break;
			}
		}

		String nombreArchivo = proceso.getComentario() + "." + proceso.getExtension(); 
		LOGGER.debug("Archivo buscado " + nombreArchivo);
		// el nombre de los archivos en gmail es numerico se guarda en comentario
		for (Message message : messages) {
			if(exito)
				break;
			Date fechaRecibido = null;
			Message specificMessage = service.users().messages().get(user, message.getId()).setFormat("full").execute();
			List<MessagePartHeader> headers = specificMessage.getPayload().getHeaders();
			String subject = "";

			String fileName = "";
			byte[] bodyBytesTxt = null;
			File tempFile = null;
			InputStream is = null;
			MessagePart payload = specificMessage.getPayload();
			List<MessagePart> parts = payload.getParts();


			for(MessagePartHeader header : headers){
				if(header.getName().equalsIgnoreCase("subject")){
					subject = header.getValue(); 
					// comparar con encabezado
					
				}

				if(header.getName().equalsIgnoreCase("X-Received")){
					String regexDate = "(\\d{2}\\s+\\S+\\s+\\d{4}\\s+\\d{2}:\\d{2}:\\d{2})";
					Pattern pattern = Pattern.compile(regexDate);
					Matcher matcher = pattern.matcher(header.getValue());
					if(matcher.find()){
						LOGGER.debug("Correo recibido con fecha: " + matcher.group(1));
						try {
							fechaRecibido = sdf.parse(matcher.group(1));
						} catch (ParseException pe) {
							LOGGER.error("Error en conversion de fechas", pe);;
						}
					}
					
				}

			}	

			if(parts != null && !parts.isEmpty()){
				for(MessagePart part : parts){
					if(exito)
						break;	
					fileName =  part.getFilename().replaceAll("\\((.*?)\\)", "").replaceAll(" ", "")  ;

					LOGGER.info("MIME TYPE: " + part.getMimeType() + " " + part.getFilename() +  " nombrearchivoLimpio: " + fileName);

					MessagePartBody body = part.getBody();
					
					String attachId = body.getAttachmentId();

					if(attachId!=null && nombreArchivo.equals(fileName)){
						LOGGER.info("MIME TYPE: " + part.getMimeType() + " " + part.getFilename());
						LOGGER.info("Archivo encontrado " + fileName);
						MessagePartBody attach = service.users().messages().attachments().get("me", message.getId(), attachId).execute();
						byte[] attachBytes = attach.decodeData();
						is = new ByteArrayInputStream(attachBytes);		

						if(is != null){
							//LOGGER.info("---->>>>>intenta subir archivo a dropbox");
							//exito = dropboxService.uploadFile(null,proceso.getRutaDescarga() +  proceso.getNombreArchivo(), is);
							//sube archivo a cif
							try {
								archivoService.subirArchivoCIF(is,proceso.getRutaDescarga() +  proceso.getNombreArchivo(),proceso);
								exito = true;
							}catch(BusinessException e ) {
								exito = false;
							}

						}			
					}							

					//Dscomentar para que quite de la lista de leidos los correos
					ModifyMessageRequest mods = new ModifyMessageRequest().setRemoveLabelIds(Arrays.asList("UNREAD"));
					service.users().messages().modify(user, message.getId(), mods).execute();
				}
			}	
		}
		LOGGER.info("1071 Finaliza carga de archivo de cartera liquidada con estatus " + exito );
		return exito;
	}

	/**
	 * Build and return an authorized Gmail client service.
	 * @return an authorized Gmail client service
	 * @throws IOException
	 */
	public Gmail getGmailService() throws IOException {
		Credential credential = authorize();
		return new Gmail.Builder(HTTP_TRANSPORT, JSON_FACTORY, credential)
				.setApplicationName(APPLICATION_NAME)
				.build();
	}

	/**s
	 * Creates an authorized Credential object.
	 * @return an authorized Credential object.
	 * @throws IOException
	 */
	public Credential authorize() throws IOException {
		// Load client secrets. InputStream in = context.getResource("file:"+loadProperties.getProperty("indeval","correo.invedal.store.credentials")).getInputStream();
		InputStream in = context.getResource("classpath:client_secret_calculadoras.json").getInputStream();
		GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));

		// Build flow and trigger user authorization request.
		GoogleAuthorizationCodeFlow flow =  new GoogleAuthorizationCodeFlow.Builder(
				HTTP_TRANSPORT, JSON_FACTORY, clientSecrets, SCOPES)
				.setDataStoreFactory(new FileDataStoreFactory(new java.io.File(loadProperties.getProperty("indeval","correo.invedal.store.credentials"))))
				.setAccessType("offline")
				.build();
		Credential credential = new AuthorizationCodeInstalledApp(
				flow, new LocalServerReceiver()).authorize("user");
		LOGGER.info("Credentials saved to ");
		return credential;
	}	
	

}