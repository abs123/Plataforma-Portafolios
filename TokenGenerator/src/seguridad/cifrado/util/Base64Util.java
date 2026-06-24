package seguridad.cifrado.util;

import java.io.UnsupportedEncodingException;

import org.apache.commons.codec.binary.Base64;

public class Base64Util {
	
	public final static String DEF_ENCODING="UTF-8";//StandardCharsets.UTF_8;
	
	public static String encode(byte[] bytes)
	{  String strBase64 = null;		
	   try {
		strBase64= new String(Base64.encodeBase64(bytes),DEF_ENCODING);
	   } catch (UnsupportedEncodingException e) {			
		   e.printStackTrace();
	   	}
	   return strBase64;
	}
	
	public static byte[] decode(String strBase64)
	{  byte[] bytesDecoded=null;
	
	   try {
		bytesDecoded = Base64.decodeBase64(strBase64.getBytes(DEF_ENCODING));
	   } catch (UnsupportedEncodingException e) {			
		e.printStackTrace();
	   }
	   
	   return bytesDecoded;
	}
}
