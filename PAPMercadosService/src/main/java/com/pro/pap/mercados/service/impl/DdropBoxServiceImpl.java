package com.pro.pap.mercados.service.impl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.dropbox.core.DbxException;
import com.dropbox.core.NetworkIOException;
import com.dropbox.core.RetryException;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.CommitInfo;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.ListFolderResult;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.files.UploadErrorException;
import com.dropbox.core.v2.files.UploadSessionCursor;
import com.dropbox.core.v2.files.UploadSessionFinishErrorException;
import com.dropbox.core.v2.files.UploadSessionLookupErrorException;
import com.dropbox.core.v2.files.WriteMode;
import com.pro.pap.mercados.service.DropBoxService;



@Service
@Scope("prototype")
public class DdropBoxServiceImpl implements DropBoxService {

	private static SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

	private String operacion = null;
	byte[] localFile = null;
	String dropboxPath = null;
	String fileName = null;
	String name;

	
	private static Logger LOGGER = LoggerFactory.getLogger(DdropBoxServiceImpl.class);
	// Adjust the chunk size based on your network speed and reliability. Larger chunk sizes will
	// result in fewer network requests, which will be faster. But if an error occurs, the entire
	// chunk will be lost and have to be re-uploaded. Use a multiple of 4MiB for your chunk size.
	private static final long CHUNKED_UPLOAD_CHUNK_SIZE = 8L << 20; // 8MiB
	private static final int CHUNKED_UPLOAD_MAX_ATTEMPTS = 5;

	/**
	 * Uploads a file in a single request. This approach is preferred for small files since it
	 * eliminates unnecessary round-trips to the servers.
	 *
	 * @param dbxClient Dropbox user authenticated client
	 * @param localFIle local file to upload
	 * @param dropboxPath Where to upload the file to within Dropbox
	 */
	private static void uploadFile(DbxClientV2 dbxClient, byte[]  localFile, String dropboxPath) {
		try (InputStream in = new ByteArrayInputStream(localFile)) {
			FileMetadata metadata = dbxClient.files().uploadBuilder(dropboxPath)
					.withMode(WriteMode.ADD)
					.withClientModified(new Date())
					.uploadAndFinish(in);

			LOGGER.info(metadata.toStringMultiline());
		} catch (UploadErrorException ex) {
			LOGGER.error("Error uploading to Dropbox: " + ex.getMessage());

		} catch (DbxException ex) {
			LOGGER.error("Error uploading to Dropbox: " + ex.getMessage());

		} catch (IOException ex) {
			LOGGER.error("Error reading from file \"" + localFile + "\": " + ex.getMessage());

		}
	}

	/**
	 * Uploads a file in chunks using multiple requests. This approach is preferred for larger files
	 * since it allows for more efficient processing of the file contents on the server side and
	 * also allows partial uploads to be retried (e.g. network connection problem will not cause you
	 * to re-upload all the bytes).
	 *
	 * @param dbxClient Dropbox user authenticated client
	 * @param localFIle local file to upload
	 * @param dropboxPath Where to upload the file to within Dropbox
	 */
	private static void chunkedUploadFile(DbxClientV2 dbxClient, byte[]  localFile, String dropboxPath) {
		long size = localFile.length;

		// assert our file is at least the chunk upload size. We make this assumption in the code
		// below to simplify the logic.
		if (size < CHUNKED_UPLOAD_CHUNK_SIZE) {
			LOGGER.error("File too small, use upload() instead.");
			return;
		}

		long uploaded = 0L;
		DbxException thrown = null;

		// Chunked uploads have 3 phases, each of which can accept uploaded bytes:
		//
		//    (1)  Start: initiate the upload and get an upload session ID
		//    (2) Append: upload chunks of the file to append to our session
		//    (3) Finish: commit the upload and close the session
		//
		// We track how many bytes we uploaded to determine which phase we should be in.
		String sessionId = null;
		for (int i = 0; i < CHUNKED_UPLOAD_MAX_ATTEMPTS; ++i) {
			if (i > 0) {
				LOGGER.info("Retrying chunked upload (%d / %d attempts)\n", i + 1, CHUNKED_UPLOAD_MAX_ATTEMPTS);
			}

			try (InputStream in = new ByteArrayInputStream(localFile)) {
				// if this is a retry, make sure seek to the correct offset
				in.skip(uploaded);

				// (1) Start
				if (sessionId == null) {
					sessionId = dbxClient.files().uploadSessionStart()
							.uploadAndFinish(in, CHUNKED_UPLOAD_CHUNK_SIZE)
							.getSessionId();
					uploaded += CHUNKED_UPLOAD_CHUNK_SIZE;
					printProgress(uploaded, size);
				}

				UploadSessionCursor cursor = new UploadSessionCursor(sessionId, uploaded);

				// (2) Append
				while ((size - uploaded) > CHUNKED_UPLOAD_CHUNK_SIZE) {
					dbxClient.files().uploadSessionAppendV2(cursor)
					.uploadAndFinish(in, CHUNKED_UPLOAD_CHUNK_SIZE);
					uploaded += CHUNKED_UPLOAD_CHUNK_SIZE;
					printProgress(uploaded, size);
					cursor = new UploadSessionCursor(sessionId, uploaded);
				}

				// (3) Finish
				long remaining = size - uploaded;
				CommitInfo commitInfo = CommitInfo.newBuilder(dropboxPath)
						.withMode(WriteMode.ADD)
						.withClientModified(new Date())
						.build();
				FileMetadata metadata = dbxClient.files().uploadSessionFinish(cursor, commitInfo)
						.uploadAndFinish(in, remaining);

				LOGGER.info(metadata.toStringMultiline());
				return;
			} catch (RetryException ex) {
				thrown = ex;
				// RetryExceptions are never automatically retried by the client for uploads. Must
				// catch this exception even if DbxRequestConfig.getMaxRetries() > 0.
				sleepQuietly(ex.getBackoffMillis());
				continue;
			} catch (NetworkIOException ex) {
				thrown = ex;
				// network issue with Dropbox (maybe a timeout?) try again
				continue;
			} catch (UploadSessionLookupErrorException ex) {
				if (ex.errorValue.isIncorrectOffset()) {
					thrown = ex;
					// server offset into the stream doesn't match our offset (uploaded). Seek to
					// the expected offset according to the server and try again.
					uploaded = ex.errorValue
							.getIncorrectOffsetValue()
							.getCorrectOffset();
					continue;
				} else {
					// Some other error occurred, give up.
					LOGGER.error("Error uploading to Dropbox: " + ex.getMessage());

					return;
				}
			} catch (UploadSessionFinishErrorException ex) {
				if (ex.errorValue.isLookupFailed() && ex.errorValue.getLookupFailedValue().isIncorrectOffset()) {
					thrown = ex;
					// server offset into the stream doesn't match our offset (uploaded). Seek to
					// the expected offset according to the server and try again.
					uploaded = ex.errorValue
							.getLookupFailedValue()
							.getIncorrectOffsetValue()
							.getCorrectOffset();
					continue;
				} else {
					// some other error occurred, give up.
					LOGGER.error("Error uploading to Dropbox: " + ex.getMessage());

					return;
				}
			} catch (DbxException ex) {
				LOGGER.error("Error uploading to Dropbox: " + ex.getMessage());

				return;
			} catch (IOException ex) {
				LOGGER.error("Error reading from file \"" + localFile + "\": " + ex.getMessage());

				return;
			}
		}

		// if we made it here, then we must have run out of attempts
		LOGGER.error("Maxed out upload attempts to Dropbox. Most recent error: " + thrown.getMessage());

	}

	private static void printProgress(long uploaded, long size) {
		LOGGER.info("Uploaded %12d / %12d bytes (%5.2f%%)\n", uploaded, size, 100 * (uploaded / (double) size));
	}

	private static void sleepQuietly(long millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException ex) {
			// just exit
			LOGGER.error("Error uploading to Dropbox: interrupted during backoff.");

		}
	}

	public static String exitFile(String dropboxPath,String fileName,DbxClientV2 dbxClient){

		// Get files and folder metadata from Dropbox root directory
		ListFolderResult result;
		try {
			result = dbxClient.files().listFolder(dropboxPath);
			String filePath = dropboxPath+fileName;

			while (true) {
				//para comparar si existe la ruta , nos llega en minuscula tenemos que convertir nuestro path en minuscula tambien
				for (Metadata metadata : result.getEntries()) {
					LOGGER.info(metadata.toString());

					if(metadata.getPathLower().endsWith(filePath.toLowerCase())){
						return "existe";
					}
				}

				if (!result.getHasMore()) {
					break;
				}

				result = dbxClient.files().listFolderContinue(result.getCursor());
			}
		} catch (DbxException e) {
			// TODO Auto-generated catch block
			LOGGER.error("Error uploading to Dropbox: " + e.getMessage());
		}

		return "noexiste";

	}



	private static void dropBoxMovefiles(String dropboxPath,String fileName,String newPath,String newName,DbxClientV2 dbxClient){

		LOGGER.info("El archivo sera movido");
		try {

			if(newName == null){
				dbxClient.files().move(dropboxPath+fileName, newPath+ dateformat.format(new Date().getTime())  +"-"+fileName);
			}else{
				dbxClient.files().move(dropboxPath+fileName, newPath+new Date()+newName);
			}

		} catch (DbxException e) {
			LOGGER.error(e.getMessage());
		}
	}

	
	

	


	

	@Override
	public void setData(String operacion, byte[] localFile, String dropboxPath, String fileName){
		this.operacion = operacion;
		this.localFile = localFile;
		this.dropboxPath = dropboxPath;
		this.fileName = fileName;
	}

	@Override
	public void run() {
		LOGGER.info(Thread.currentThread().getName());
		if(operacion != null && operacion.equals("upload")){
		//	this.upload2dropBox(localFile, dropboxPath, fileName);
		}

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	

	


}



