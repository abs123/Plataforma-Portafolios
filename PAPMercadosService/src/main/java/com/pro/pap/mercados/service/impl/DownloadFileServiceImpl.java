package com.pro.pap.mercados.service.impl;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Vector;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.pro.base.LoadProperties;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.service.DownloadFileService;
import com.pro.pap.mercados.service.FilesToCopyService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.vo.FilesToCopyVO;

import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Zip4jConstants;

@Service("downloadFileService")
@Transactional
public class DownloadFileServiceImpl implements DownloadFileService {

	private static final Logger logger = LoggerFactory.getLogger(DownloadFileServiceImpl.class);

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;
	
	@Autowired
	private FilesToCopyService filesToCopyService;

	@Autowired
	private LoadProperties loadProperties;

	public int downloadFile(Date fechaSis) throws Exception {


		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
		String fechaSF = sdf1.format(fechaSis);
		String localDir = FormatUtil.preProcessWellFormmedDir(
				FormatUtil.preProcessDateProperty(loadProperties.getProperty("cifrado-nafin","xls.path.local.nafin"), fechaSis));

		int var = 0;
		try {

			String idnomsstr = loadProperties.getProperty("cifrado-nafin","sftp.noms");
			String idnomsarr[] = idnomsstr.split(",");
			String idProcess = loadProperties.getProperty("cifrado-nafin","sftp.idProcess");
			List<String> noms = Arrays.asList(idnomsarr);
			copyFilesLocalTemp(noms, fechaSis, localDir, idProcess);

			String files;
			File folder = new File(localDir);
			File[] listOfFiles = folder.listFiles();
			ZipFile zipFile = new ZipFile(localDir + "temp.zip");
			ArrayList<File> filesToAdd = new ArrayList<File>();

			if (listOfFiles != null) {
				for (int i = 0; i < listOfFiles.length; i++) {
					if (listOfFiles[i].isFile()) {
						files = listOfFiles[i].getName();
						filesToAdd.add(new File(localDir + files));
					}
				}

				ZipParameters parameters = new ZipParameters();
				parameters.setCompressionMethod(Zip4jConstants.COMP_DEFLATE);
				parameters.setCompressionLevel(Zip4jConstants.DEFLATE_LEVEL_NORMAL);
				parameters.setEncryptFiles(true);
				parameters.setEncryptionMethod(Zip4jConstants.ENC_METHOD_STANDARD);
				parameters.setPassword(loadProperties.getProperty("cifrado-nafin","cifrado.pass"));
				zipFile.addFiles(filesToAdd, parameters);
				byte[] bytesArray = new byte[(int) zipFile.getFile().length()];
				FileInputStream fis = new FileInputStream(zipFile.getFile());
				fis.read(bytesArray);
				fis.close();
				Map<String, String> params = new HashMap<String, String>();
				params.put("msg", "correo envio cifrado");

				if (loadProperties.getProperty("cifrado-nafin","val.total").equals("si")) {
					if (noms.size() == listOfFiles.length) {
						try {
							emailService.sendEmailByEventoCorreoSetAdjuntoE(EmailService.ENVIO_NAFIN, params, null, null,
									bytesArray, loadProperties.getProperty("cifrado-nafin","file.name.zip") + fechaSF + ".zip");

						} catch (Exception e) {

							logger.error("error en email" + e);
						}

						var = 2;
					} else {
						var = 1;

					}

				} else {
					if (loadProperties.getProperty("cifrado-nafin","val.total").equals("no")) { 
						try {
							emailService.sendEmailByEventoCorreoSetAdjuntoE(EmailService.ENVIO_NAFIN, params, null, null,
									bytesArray, loadProperties.getProperty("cifrado-nafin","file.name.zip") + fechaSF + ".zip"); 
						} catch (Exception e) {
							logger.error("error en email" + e);
						}
						var = 2;
					} else {
						var = 1;
					}
				}

				zipFile.getFile().delete();
				for (int i = 0; i < listOfFiles.length; i++) {
					if (listOfFiles[i].isFile()) {
						listOfFiles[i].delete();
						listOfFiles[i].getParentFile().delete();
					}
				}

			} else {
				var = 1;
			}

		} catch (ZipException e) {
			e.printStackTrace();
			logger.error(e.getMessage());
		}
		return var;
	}

	public void copyFilesLocalTemp(List<String> noms, Date fechaSis, String localDir, String idProcess) {

		Properties config = new Properties();
		config.put("StrictHostKeyChecking", "no");
		try {
			for (int i = 0; i < noms.size(); i++) {
				FilesToCopyVO listFiles = filesToCopyService.findBySrcFile(noms.get(i), idProcess);

				String server = listFiles.getCredentials().getHost();
				Integer port = Integer.parseInt(listFiles.getCredentials().getPort());
				String user = listFiles.getCredentials().getUsername();
				String pass = listFiles.getCredentials().getPassword();
			
				JSch ssh = new JSch();
				Session session = ssh.getSession(user, server, port);
				session.setConfig(config);
				session.setPassword(pass);
				session.connect();
				Channel channel = session.openChannel("sftp");
				channel.connect();

				ChannelSftp sftpChannel = (ChannelSftp) channel;
				String lastFileName = null;

				String dir;

				dir = FormatUtil
						.preProcessWellFormmedDir(FormatUtil.preProcessDateProperty(listFiles.getSrcPath(), fechaSis));

				String nomfecha = FormatUtil.preProcessDateProperty(noms.get(i), fechaSis);

				try {

					sftpChannel.cd(dir);

				} catch (Exception e) {
					logger.error("La ruta del archivo no existe ");
					logger.error(e.getMessage());
				}

				Vector<LsEntry> entries = sftpChannel.ls(nomfecha);

				Collections.sort(entries, new Comparator<LsEntry>() {
					public int compare(LsEntry e1, LsEntry e2) {
						return Long.compare(e2.getAttrs().getMTime(), e1.getAttrs().getMTime());
					}
				});

				if (entries.isEmpty()) {
					logger.error("No se encontro ningun archivo que coincida con el nombre de archivo: " + nomfecha);
				} else {
					lastFileName = entries.get(0).getFilename();
				}

				if (lastFileName != null) {
					File finalFile = new File(localDir + lastFileName);
					finalFile.getParentFile().mkdirs();
					InputStream is = new BufferedInputStream(sftpChannel.get(dir + lastFileName));
					OutputStream os = new FileOutputStream(finalFile);
					IOUtils.copy(is, os);
					is.close();
					os.close();

				}

				sftpChannel.exit();
				channel.disconnect();
				session.disconnect();

			}
		} catch (Exception e) {
			logger.error("La ruta del archivo no existe ");
			logger.error(e.getMessage());
		}

	}

}
