package com.pro.pap.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;

public class PDFUtils {

	private static final Logger LOGGER = LoggerFactory.getLogger(PDFUtils.class);

	//	Busca la palabra del archivo PDF y obtiene el valor numerico de ese cocepto
	//	EJ.  "TOTAL EQUITY"    $12,435,455.00	regresa 12435455.0
	public static Double getDoubleValue(InputStream file, String findText){
		Double valor = new Double(-1);
		Boolean encontrado = false;
		try{
			PdfReader pdfReader = new PdfReader(file);
			int pages = pdfReader.getNumberOfPages();
			//Itera mediante el numero de paginas. 
			for(int i=1; i<=pages; i++) { 
				//Extrae el contenido de la pagina utilizando PdfTextExtractor. 				
				String pageContent = PdfTextExtractor.getTextFromPage(pdfReader, i);
				//Sepra el contenido de la pagina por linease. 
				String[] lineasStr = pageContent.split("\n");

				for(String linea: lineasStr){
					if(linea.toLowerCase().contains(findText.toLowerCase())){
						String regexCurrency = "^\\$?[+-]?\\d{1,3}(?:,?\\d{3})*\\.*\\d*$";
						Pattern pattern = Pattern.compile(regexCurrency);
						Matcher matcher = null;

						String[] cifras = linea.split("[ ]+");
						int x = 0;
						for(String cifra: cifras){
							x++;
							matcher = pattern.matcher(cifra);
							while(matcher.find()) {
								String ValorStr = matcher.group(0); 
								LOGGER.info("Valor encontrado: " + ValorStr ); 
								encontrado = true;
								ValorStr = ValorStr.replace(",", "");
								ValorStr = ValorStr.replace("$", "");	
								valor =  Double.parseDouble(ValorStr);
							}	
							if(encontrado){
								if(cifras[x] != null && cifras[x].equals("CR")){
									valor = valor * 1;
								}else if(cifras[x] != null && cifras[x].equals("DR")){
									if(valor != 0)
									valor = valor * -1;
								}
								break;
							}
						}
						if(encontrado)
							break;
					}
				}				
			}				   
			//Cierra PdfReader. 
			pdfReader.close(); 


		}catch(IOException ioe){
			LOGGER.error("Ocurrio un error al leer el archivo PDF.", ioe);
			return null;
		}

		return valor;
	}

}
