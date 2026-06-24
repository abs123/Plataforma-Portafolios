package com.pro.pap;

import java.io.File;
import java.io.FileOutputStream;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.pro.base.LoadProperties;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.service.util.SpringContextUtil;
 
@Service()
public class CartasConfirmacion extends  Thread {

	private final static Logger LOGGER = LoggerFactory.getLogger(CartasConfirmacion.class);
	
	private Long idPortafolioMovimiento;
	
	@Autowired
	private LoadProperties loadProperties;

	public Long getIdPortafolioMovimiento() {
		return idPortafolioMovimiento;
	}

	public void setIdPortafolioMovimiento(Long idPortafolioMovimiento) {
		this.idPortafolioMovimiento = idPortafolioMovimiento;
	}

	void creaCartas(Long id) {

		LOGGER.info("Empieza cartas");
		
		String mensaje= "";
		try {
			
			NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			layoutFormatter.setGroupingUsed(false);

			SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat dateFormatterY = new SimpleDateFormat("yyyyMMdd");
			priceFormatter.setMaximumFractionDigits(8);
			layoutFormatter.setMaximumFractionDigits(2);
			LOGGER.info("Formatters");
			
			String orden=""; 
			String tipoOperacion = "";
			String tOperacion = "";

			PortafolioMovimientoDAO portafolioMovimientoDAO = (PortafolioMovimientoDAO) SpringContextUtil.getApplicationContext().getBean("portafolioMovimientoDAOImpl");
			PortafolioMovimiento portafolioMovimiento =portafolioMovimientoDAO.obtenerPortafolioMovimientoXId(id); 
			if (portafolioMovimiento != null){
				portafolioMovimiento.setRutaTemplate(loadProperties.getProperty("rutas", "rutaTemplateCartas") + "TemplateCartasConfirmacion.pdf");
				portafolioMovimiento.setMoneda("MXN");
				mensaje = "Se confirmó la órden con Folio: " + portafolioMovimiento.getId() + "( Contraparte: "
						+ portafolioMovimiento.getNombreContraparte() + " Instrumento: "
						+ portafolioMovimiento.getTipoValor() + " " + portafolioMovimiento.getEmisora()+ " "
						+ portafolioMovimiento.getSerie()+ " | Monto: $"
						+ numberFormatter.format(portafolioMovimiento.getMonto()) + " | Títulos:"
						+ numberFormatter.format(portafolioMovimiento.getTitulos()) + " )<br>\n";
				// Genera Carta para este movimiento y asignasela

				

				portafolioMovimiento.setLinkCarta(FormatUtil.preProcessDateProperty(loadProperties.getProperty("rutas", "LinkCartas"),
						portafolioMovimiento.getFechaOperacion()));
				portafolioMovimiento.setLinkCarta(FormatUtil.preProcessWellFormmedDir(portafolioMovimiento.getLinkCarta()));
				portafolioMovimiento.setRutaSalida(FormatUtil.preProcessDateProperty(loadProperties.getProperty("rutas", "rutaCartas"),
						portafolioMovimiento.getFechaOperacion()));
				portafolioMovimiento.setRutaSalida(FormatUtil.preProcessWellFormmedDir(portafolioMovimiento.getRutaSalida()));

				createLocalDirectories(portafolioMovimiento.getRutaSalida());

				if (portafolioMovimiento.getTipoMovimiento().equalsIgnoreCase("CD")) {
					tipoOperacion ="Compra";
					tOperacion = "DIRECTO";
				}
				if (portafolioMovimiento.getTipoMovimiento().equalsIgnoreCase("VD")) {
					tipoOperacion ="Venta";
					tOperacion = "DIRECTO";
				}
				if (portafolioMovimiento.getTipoMovimiento().equalsIgnoreCase("CR")) {
					tipoOperacion ="REPORTO"; 
					tOperacion = "REPORTO";
				}
				LOGGER.info("OPS" + tipoOperacion);
				
				if(portafolioMovimiento.getIdCRIMS()!=0L){
					orden=portafolioMovimiento.getIdCRIMS().toString();
					orden = dateFormatterY.format(new Date()) + orden.substring(orden.length() - 5);
				}else{
					String idx = portafolioMovimiento.getId().toString();
					orden = dateFormatterY.format(new Date()) + idx.substring(idx.length() - 5);
				}
				long[] fechas = getTimeDifference(portafolioMovimiento.getFechaOperacion() ,portafolioMovimiento.getFechaVencimiento());
				String Entrega = "";
				String Recibe = "";
				LOGGER.info("Fechas-->" + fechas);
				if (tipoOperacion.equalsIgnoreCase("Compra")) {
					Entrega = "Entregaremos MXN en:";
					Recibe = "Recibiremos Valores en:";
				}

				if (tipoOperacion.equalsIgnoreCase("Venta")) {
					Entrega = "Entregaremos Valores en:";
					Recibe = "Recibiremos MXN en:";
				}

				if (tOperacion.equalsIgnoreCase("REPORTO") || tOperacion.equalsIgnoreCase("DIRECTO")) {
					LOGGER.info("Es Repo o Directo");

					PdfReader reader = new PdfReader(portafolioMovimiento.getRutaTemplate());
					LOGGER.info(portafolioMovimiento.getRutaSalida() + dateFormatterY.format(portafolioMovimiento.getFechaOperacion()) + "-" + portafolioMovimiento.getContraparte() + "-" + orden
							+ ".pdf");
					PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(portafolioMovimiento.getRutaSalida()
							+ dateFormatterY.format(portafolioMovimiento.getFechaOperacion()) + "-" + portafolioMovimiento.getContraparte()  + "-" + orden + ".pdf"));

					AcroFields form = stamp.getAcroFields();

					form.setField("orden", orden);
					form.setField("Lstorden", orden);
					form.setField("LstContrato", portafolioMovimiento.getContraparte());
					form.setField("LstFecConc", dateFormatter.format(portafolioMovimiento.getFechaOperacion()));
					form.setField("LstFecLiq", dateFormatter.format(portafolioMovimiento.getFechaLiquidacion()));
					form.setField("LstCV", tipoOperacion);
					form.setField("LstTipoOp", tOperacion);
					form.setField("LstInstrumento", portafolioMovimiento.getTipoValor() + "_" + portafolioMovimiento.getEmisora() + "_"
							+ portafolioMovimiento.getSerie());
					form.setField("LstTitulos", numberFormatter.format(portafolioMovimiento.getTitulos()));
					form.setField("LstMoneda", portafolioMovimiento.getMoneda());
					form.setField("LstPrecioLimpio", priceFormatter.format(portafolioMovimiento.getPrecioLimpio()));
					form.setField("LstPrecioSucio", priceFormatter.format(portafolioMovimiento.getPrecioSucio()));
					form.setField("LstMonto", numberFormatter.format(portafolioMovimiento.getMonto()));
					form.setField("LstMontoTotal", numberFormatter.format(portafolioMovimiento.getMontoSucio()));
					form.setField("LstTasa", priceFormatter.format(portafolioMovimiento.getTasa()) + "%");
					form.setField("LstComision", numberFormatter.format(portafolioMovimiento.getComision()));
					form.setField("LstIVA", numberFormatter.format(portafolioMovimiento.getImpuesto()));
					form.setField("LstPlazo", numberFormatter.format(fechas[0]));
					form.setField("Entregamos", Entrega);
					form.setField("EntBenef", portafolioMovimiento.getNombreContraparte());
					form.setField("EntCta", portafolioMovimiento.getNumeroContrato());
					form.setField("Recibimos", Recibe);
					form.setField("recLug", "INDEVAL");
					form.setField("RecBenef", "Fideicomiso F/80715");
					form.setField("RecCta", "020136592");
					stamp.setFormFlattening(true);
					stamp.close();
					
					String nomFile = dateFormatterY.format(portafolioMovimiento.getFechaOperacion()) + "-" + portafolioMovimiento.getContraparte() + "-" + orden + ".pdf";
					
					if (nomFile != null) {
						portafolioMovimientoDAO.actualizaURLXId(portafolioMovimiento.getId(),portafolioMovimiento.getLinkCarta() +nomFile);

						LOGGER.info("Cargando carta a orden");
						
					}
					copyFilesServerCif(portafolioMovimiento.getRutaSalida(), nomFile, portafolioMovimiento.getFechaOperacion());
					
				} else {
					LOGGER.info("NO ES DIRECTO NI REPO");
				}

				LOGGER.info("Procesando Orden: " + orden);
			}
		} catch (Exception e) {
			LOGGER.error("", e);
		} finally {
			LOGGER.info(mensaje);
		}
	}

	
	public void copyFilesServerCif(String rutaSalida, String filename, Date Fechaconcertacion) {

		String server = loadProperties.getProperty("nafin", "sftp.nafin.server.cif.layout");
		String port = loadProperties.getProperty("nafin","sftp.nafin.port.cif.layout");
		String user = loadProperties.getProperty("nafin","sftp.nafin.user.cif.layout");
		String pass = loadProperties.getProperty("nafin","sftp.nafin.pass.cif.layout");


		String dirSftp = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin", "xls.nafin.path.cif.pdf"),
				Fechaconcertacion);
		dirSftp = FormatUtil.preProcessWellFormmedDir(dirSftp);
		
		Properties configCIF = new Properties();
		configCIF.put("StrictHostKeyChecking", "no");
		

		LOGGER.info("ruta: " + dirSftp);

		try {

			JSch ssh = new JSch();
			Session session = ssh.getSession(user, server, Integer.parseInt(port));
			session.setConfig(configCIF);
			session.setPassword(pass);
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();

			ChannelSftp sftpChannel = (ChannelSftp) channel;

			sftpChannel.cd("/");
			String[] folders = dirSftp.split("/");
			for (int x = 1; x < folders.length; x++) {
				String folder = folders[x];
				try {
					sftpChannel.cd(folder);
				} catch (SftpException e) {
					// No such folder yet:
					sftpChannel.mkdir(folder);
					sftpChannel.cd(folder);
				}
			}
			sftpChannel.put(rutaSalida + filename, filename);

			sftpChannel.exit();
			channel.disconnect();
			session.disconnect();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String creaCustodio(String rutaSalida, String rutaTemplate, String TipoOperacion, String Instrumento,
			Date fechaVencimiento, String Moneda, Double Titulos, Double Monto, Date Fechaconcertacion,
			Date fechaLiquidacion, Double precioLimpio, Double precioSucio, String contraparte, Double tasa,
			Double MontoNeto, Double Comision, Double impuesto, Double MontoTotal, String beneficiario, String cuenta,
			String referencia, String custodio, String CtaCustodio, int difdias) {

		LOGGER.info("Empieza cartas");
		try {
			NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			layoutFormatter.setGroupingUsed(false);

			SimpleDateFormat dateFormatterCust = new SimpleDateFormat("ddMMyy");
			priceFormatter.setMaximumFractionDigits(8);
			layoutFormatter.setMaximumFractionDigits(2);
			LOGGER.info("Formatters");

			try {

				if (TipoOperacion.compareTo("CD") == 0) {
					TipoOperacion = "Compra";
				}
				if (TipoOperacion.compareTo("VD") == 0) {
					TipoOperacion = "Venta";
				}
				if (TipoOperacion.compareTo("CR") == 0) {
					TipoOperacion = "REPORTO";
				}
				LOGGER.info("OPS" + TipoOperacion);
				
				LOGGER.info("Fechas");

				String[] instrumento = Instrumento.split("_");

				String TV = instrumento[0];
				String Emisora = instrumento[1];
				String Serie = instrumento[2];

				LOGGER.info("Procesando Orden: " + referencia);
				if (TipoOperacion.compareTo("REPORTO") == 0) {
					return "{1A:F01:541:" + dateFormatterCust.format(Fechaconcertacion) + ":" + referencia + "}{2A:A::"
							+ CtaCustodio + ":::" + dateFormatterCust.format(Fechaconcertacion) + ":"
							+ dateFormatterCust.format(fechaLiquidacion) + ":" + custodio + "}{3A:" + TV + ":" + Emisora
							+ ":" + Serie + ":::" + layoutFormatter.format(Titulos) + ":}{3CM:"
							+ layoutFormatter.format(tasa) + ":" + difdias + ":"
							+ dateFormatterCust.format(fechaVencimiento) + "::}{4A:"
							+ layoutFormatter.format(MontoTotal) + ":MXP:::}\r\n";
				} else {
					if (TipoOperacion.compareTo("Compra") == 0) {
						return "{1A:F01:541:" + dateFormatterCust.format(Fechaconcertacion) + ":" + referencia + "}{2A:A::"
								+ CtaCustodio + ":::" + dateFormatterCust.format(Fechaconcertacion) + ":"
								+ dateFormatterCust.format(fechaLiquidacion) + ":" + custodio + "}{3A:" + TV + ":"
								+ Emisora + ":" + Serie + ":::" + layoutFormatter.format(Titulos) + ":}{4A:"
								+ layoutFormatter.format(MontoTotal) + ":MXP:::}\r\n";
					}
					if (TipoOperacion.compareTo("Venta") == 0) {
						return "{1A:F01:543:" + dateFormatterCust.format(Fechaconcertacion) + ":" + referencia + "}{2A:A::"
								+ CtaCustodio + ":::" + dateFormatterCust.format(Fechaconcertacion) + ":"
								+ dateFormatterCust.format(fechaLiquidacion) + ":" + custodio + "}{3A:" + TV + ":"
								+ Emisora + ":" + Serie + ":::" + layoutFormatter.format(Titulos) + ":}{4A:"
								+ layoutFormatter.format(MontoTotal) + ":MXP:::}\r\n";
					}

				}

			} catch (Exception e) {
				LOGGER.error("", e);
			}
			return null;

		} catch (Exception e) {
			LOGGER.error("", e);
			return null;
		} finally {
			
		}

	}

	public String equivInstrCustodio(String TV, String Emisora) {

		String NewEmisora = Emisora;
		return NewEmisora;
	}



	/**
	 * Calculate the absolute difference between two Date without regard for
	 * time offsets
	 *
	 * @param d1
	 *            Date one
	 * @param d2
	 *            Date two
	 * @return The fields day, hour, minute, second and millisecond
	 */
	public static long[] getTimeDifference(Date d1, Date d2) {

		long[] result = new long[5];
		if (d1 == null || d2 == null) {
			result[0] = 0l;
			result[1] = 0l;
			result[2] = 0l;
			result[3] = 0l;
			result[4] = 0l;
			return result;
		}
		long ms = d2.getTime() - d1.getTime();

		long s = ms / 1000 % 60;
		long m = ms / (60 * 1000) % 60;
		long h = ms / (60 * 60 * 1000) % 24;
		long d = ms / (24 * 60 * 60 * 1000);

		result[0] = d;
		result[1] = h;
		result[2] = m;
		result[3] = s;
		result[4] = ms;

		return result;
	}
	
	public void run() {
		try {
			creaCartas( this.getIdPortafolioMovimiento()); 
		} catch (Exception e) {
			LOGGER.error("", e);
		}
		
		
	}
	private static void createLocalDirectories(String... dirs) throws Exception {
		for (int x = 0; x < dirs.length; x++) {
			File dir = new File(dirs[x]);
			if (!dir.exists()) {
				dir.mkdirs();
			}
		}
	}
}
