package com.pro.paneldeusuarios.util;



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.commons.io.IOUtils;
import org.springframework.stereotype.Component;

@Component
public class ResourceUtil {

	public String getResource(String recurso) {
		StringBuilder recursoReturn = new StringBuilder();
		BufferedReader br = null;

		InputStream l = getClass().getResourceAsStream(recurso);
        
		try {

			br = new BufferedReader(new InputStreamReader(l));

			String sCurrentLine;

			while ((sCurrentLine = br.readLine()) != null) {
				recursoReturn.append(sCurrentLine);
			}

		} catch (IOException e) {

			e.printStackTrace();

		} finally {

			try {

				if (br != null)
					br.close();

			} catch (IOException ex) {

				ex.printStackTrace();

			}

		}
		return recursoReturn.toString();

	}
	
	
	public byte[] recurso(String path) {



		try {

			InputStream in = getClass().getResourceAsStream(path);

			return IOUtils.toByteArray(in);

		} catch (Exception e) {


		}

		return null;

	}
	
	
}
