package seguridad.encriptacion;

import java.io.UnsupportedEncodingException;
import java.security.Provider;
import java.security.Security;
import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import seguridad.cifrado.util.Base64Util;


public class EncryptorAESRandomSalt extends EncryptorAES {

	public EncryptorAESRandomSalt() {
		this("");
	}

	public EncryptorAESRandomSalt(String psw) {
		super(psw);
	}
	
	public String encrypt(String strInput) {
		byte[] saltBytesBAK = getSalt();
		byte[] saltBytes = generateSalt();
		setSalt(saltBytes);
		String strB64Encrypt = super.encrypt(strInput);
		setSalt(saltBytesBAK);
		//log.info("SALT FOR ENCRYPT: " + Base64Util.encode(saltBytes)+" | "+strB64Encrypt);
		
		byte[] combinedBytes = combineBytes(saltBytes, Base64Util.decode(strB64Encrypt));

		return Base64Util.encode(combinedBytes);
	}
	
	@Override
	public String decrypt(String strEncrypt)
	{  
		byte[] combinedBytes = Base64Util.decode(strEncrypt);
		byte[] saltBytes = new byte[getSaltLength()];
		byte[] bytesToDecrypt= new byte[combinedBytes.length-saltBytes.length];
		
		System.arraycopy(combinedBytes,0,saltBytes,0,saltBytes.length);
		System.arraycopy(combinedBytes,saltBytes.length,bytesToDecrypt,0,bytesToDecrypt.length);
		
		String strB64Decrypt = Base64Util.encode(bytesToDecrypt);

		//log.info("SALT FOR DECRYPT: " + Base64Util.encode(saltBytes)+" | "+strB64Decrypt);
		
		byte[] saltBytesBAK = getSalt();
		setSalt(saltBytes);
		String strDecrypt = super.decrypt(strB64Decrypt);
		setSalt(saltBytesBAK);
		
		return strDecrypt;	
	}

	public void setPassword(String password) {
		super.setPassword(password); 
	}

	public void setIv(String iv)
	{
		try {
			super.setIv(iv.getBytes(AbstractEncryptor.DEF_ENCODING));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		//URL url = EncryptorAESRandomSalt.class.getClassLoader().getResource("log4j.lcf");	
		//PropertyConfigurator.configure(url);
		Logger logger = LoggerFactory.getLogger(EncryptorAESRandomSalt.class);
		//logger.info(url.toString());
		Provider[] providers = Security.getProviders();
		logger.info("Proveedores: {}",Arrays.toString(providers));
		
		String password = "Pass@wordDeVariosCaracteres";//Numero de Token
		//String iv="e675f725e675f725";
		String iv="12 456789 12 456";//usuario+yymmdd
		//String toEncrypt="BETOBETO";//"Una cadena rara ¡…Õ”⁄·ÈÌÛ˙ƒÀœ÷‰ÎÔˆ¸";
		String toEncrypt="Una cadena rara ¡…Õ”⁄·ÈÌÛ˙ƒÀœ÷‰ÎÔˆ¸";
		String toDecrypt="njk1y3EcySQAaCP0lzLyIh5RRr0U32hXM23FmBhsq2xNp/OkQm9cUc+5DcIXdUUb0klV92jKzIBMsKSW9cSlMYPRonA0CiT4E5TOdSecQlo=";
		
		EncryptorAESRandomSalt aes = new EncryptorAESRandomSalt();
		aes.setPassword(password);
		try {
			aes.setIv(iv.getBytes(AbstractEncryptor.DEF_ENCODING));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		EncryptorI encryptor = aes;
		for(int i=0;i<100;i++)
		{
		String strE = encryptor.encrypt(toEncrypt);
		logger.info("CADENA ENCRYPTADA: "+strE/*+" Normal:["+new String(Base64Util.decode(strE))+"]"*/);	
		String strE_D = encryptor.decrypt(strE);
		logger.info("CADENA DECRYPTADA: "+strE_D);	
		}
		
		String strD = encryptor.decrypt(toDecrypt);
		logger.info("CADENA DECRYPTADA PREVIAMENTE ENCRYPTADA: "+strD);
	}

}
