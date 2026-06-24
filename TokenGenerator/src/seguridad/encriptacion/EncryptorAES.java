package seguridad.encriptacion;

import java.io.UnsupportedEncodingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import seguridad.cifrado.util.Base64Util;


public class EncryptorAES extends AbstractEncryptor {

//	private static final Logger log = LoggerFactory.getLogger(EncryptorAES.class);
	
	protected final static String ALGORITHM_ENCRYPTOR = "AES/CBC/PKCS5Padding";
	protected final static String ALGORITHM_KEY = "AES";

	public EncryptorAES() {
		this("");
	}

	public EncryptorAES(String psw) {
		super(psw);
	}

	protected String getAlgorithmKey() {
		return ALGORITHM_KEY;
	}

	protected String getAlgorithmEncryptor() {
		return ALGORITHM_ENCRYPTOR;
	}

	public void setPassword(String password) {
		super.setPassword(password); 
	}

	public void setSalt(String salt) {
		try {
			super.setSalt(salt.getBytes(AbstractEncryptor.DEF_ENCODING));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
	
	public void setIv(String iv)
	{
		try {
			super.setIv(iv.getBytes(AbstractEncryptor.DEF_ENCODING));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws UnsupportedEncodingException {
		//URL url = EncryptorAES.class.getClassLoader().getResource("log4j.lcf");	
		//PropertyConfigurator.configure(url);
		Logger logger = LoggerFactory.getLogger(EncryptorAES.class);
		//logger.info(url.toString());
		
		String password = "Pass@word1";
		String salt="S@1tS@1tS@1tS@1t";
		String iv="e675f725e675f725";
		String toEncrypt="Una cadena rara ¡…Õ”⁄·ÈÌÛ˙ƒÀœ÷‰ÎÔˆ¸";
		String toDecrypt="oJMgQ1diS8i7BIune9z23QRpI2IftcTn5GXuxnMXdLQBjYD1M67OFCJsH8WlBtwC";
		
		EncryptorAES aes = new EncryptorAES(password);
		//aes.setSalt(salt.getBytes(AbstractEncryptor.DEF_ENCODING));
		//aes.setIv(iv.getBytes(AbstractEncryptor.DEF_ENCODING));

		EncryptorI encryptor = aes;

		String strE = encryptor.encrypt(toEncrypt);
		String c_salt= new String( aes.getSalt(), AbstractEncryptor.DEF_ENCODING);
		String c_vi= new String( aes.getIv(), AbstractEncryptor.DEF_ENCODING);
		logger.info("SALT: "+c_salt+" VI: "+c_vi+" CADENA ENCRYPTADA: "+strE+" Base64decode["+Base64Util.decode(strE)+"]");

		String strE_D = encryptor.decrypt(strE);
		c_salt= new String( aes.getSalt(), AbstractEncryptor.DEF_ENCODING);
		c_vi= new String( aes.getIv(), AbstractEncryptor.DEF_ENCODING);
		logger.info("SALT: "+c_salt+" VI: "+c_vi+" CADENA DECRYPTADA: "+strE_D);	
		
		aes.setSalt(salt);
		aes.setIv(iv);
		String strD = encryptor.decrypt(toDecrypt);
		c_salt= new String( aes.getSalt(), AbstractEncryptor.DEF_ENCODING);
		c_vi= new String( aes.getIv(), AbstractEncryptor.DEF_ENCODING);
		logger.info("SALT: "+c_salt+" VI: "+c_vi+" CADENA DECRYPTADA PREVIAMENTE: "+strD);	
		
//		EncryptorAES aesRandomSalt = new EncryptorAES("Pass@word1");
//		aesRandomSalt.setIv(iv.getBytes(AbstractEncryptor.DEF_ENCODING));
//		List<String> strEncrypted = new ArrayList<String>();
//		for(int i=0;i<10;i++)
//		{ strEncrypted.add(aesRandomSalt.encrypt(toEncrypt));
//		}
//		log.info(strEncrypted.toString());
//		
//		EncryptorAES aesRandomIv = new EncryptorAES("Pass@word1");
//		aesRandomIv.setSalt(salt.getBytes(AbstractEncryptor.DEF_ENCODING));
//		List<String> strEncrypted2 = new ArrayList<String>();
//		for(int i=0;i<10;i++)
//		{ strEncrypted2.add(aesRandomIv.encrypt(toEncrypt));
//		}
//		log.info(strEncrypted.toString());			
	}


}
