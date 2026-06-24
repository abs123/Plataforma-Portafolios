package com.pro.pap.mercados.service;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import com.dropbox.core.DbxException;
import com.dropbox.core.v2.files.DownloadErrorException;




public interface DropBoxService extends Runnable{
	

	void setData(String operacion, byte[] localFile, String dropboxPath, String fileName);
	public void setName(String name);
}
