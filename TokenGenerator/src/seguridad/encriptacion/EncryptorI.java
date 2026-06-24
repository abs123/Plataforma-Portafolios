package seguridad.encriptacion;


/**
 * Interfaz generica para proveer de los servicios de encriptacion y de-encriptacion.
 * @author Gesfor Mexico
 */
public interface EncryptorI {
	
	/**
	 * Servicio que recibe una cadena de texto y arroja
	 * como resultado una cadena Base64 resultado de aplicar el
	 * algoritmo de encriptacion. 
	 * @param strDecrypt Cadena a la cual aplicar el algoritmo de encriptacion.
	 * @return Cadena Base64 resultado de aplicar el algoritmo de encriptacion.
	 */
	public String encrypt(String strDecrypt);
	
	/**
	 * Servicio de recibe una cadena en Base64 encriptada anteriormente
	 * y retorna como resultado la cadena original de aplicar el 
	 * algoritmo de encriptacion.
	 * @param strEncrypt Cadena encriptada y en Base64.
	 * @return Cadena original.
	 */
	public String decrypt(String strEncrypt);
}
