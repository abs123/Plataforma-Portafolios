package seguridad.encriptacion;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import seguridad.cifrado.util.Base64Util;


/**
 * Clase abstracta que define el comportamiento general para la encryptacion basada en password(PBE).
 * @author Gesfor Mexico
 *
 */
public abstract class AbstractEncryptor implements EncryptorI {
	private static final Logger log = LoggerFactory.getLogger(AbstractEncryptor.class);
	/**
	 * Codificacion de caracteres UTF-8 por default para las cadenas de texto 
	 * manejadas en esta clase y sus derivadas.
	 */
	protected final static String DEF_ENCODING = "UTF-8";//StandardCharsets.UTF_8;
	/**
	 * Definicion del algoritmo utilizado por default para la generacion aleatoria de numeros
	 * requeridos dentro de esta clase y sus derivadas.
	 */
	protected final static String ALGORITHM_RANDOM_NUM_GENERATOR = "SHA1PRNG";
	/**
	 * Definicion del algoritmo por default utilizado para la generacion de llave derivada(KDF-Key Derivation Function)
	 * requerida dentro de esta clase y sus derivadas.
	 */
	//protected final static String ALGORITHM_SECRET_KEY_GENERATOR = "PBKDF2WithHmacSHA1";
	protected final static String ALGORITHM_SECRET_KEY_GENERATOR = "PBKDF2WithHmacSHA512";//Java 8+

	/**
	 * Valor por default para el parametro numero de interacciones utilizado en la funcion
	 * de generacion de llave derivada KDF. 
	 */
	protected final static int DEFAULT_ITERATION_COUNT = 1000;//Al menos 1000+
	
	/**
	 * Valor por default para el tamaño resultante en bytes de la llave derivada 
	 * utilizado en la funcion de generacion de llave derivada KDF. 
	 */
	protected final static int DEFAULT_KEY_LENGTH = 16;
	
	/**
	 * Valor por default para el tamaño en bytes del salt utilizado en
	 * la funcion de generacion de llave derivada KDF.   
	 */
	protected final static int DEFAULT_SALT_LENGTH = 16;
	
	/**
	 * Valor por default para el tamaño en bytes del Vector de Inicializacion(VI) utilizado en
	 * el algoritmo de encryptacion utilizado.
	 */
	protected final static int DEFAULT_IV_LENGTH = 16;

	
	private int iterationCount = DEFAULT_ITERATION_COUNT;
	private int keyLength = DEFAULT_KEY_LENGTH;
	private int saltLength = DEFAULT_SALT_LENGTH;
	private int ivLength = DEFAULT_IV_LENGTH;

	private String password;// Native password
	private byte[] keyData;// Hash Password
	private byte[] salt; // Salt randomize password hashing
	private byte[] iv; // IV randomize block encryption

	public AbstractEncryptor() {
		this("");
	}

	public AbstractEncryptor(String psw) {
		this.setPassword(psw);
	}

	public int getIterationCount() {
		return iterationCount;
	}

	public void setIterationCount(int iterationCount) {
		this.iterationCount = iterationCount;
	}

	public int getKeyLength() {
		return keyLength;
	}

	public void setKeyLength(int keyLength) {
		this.keyLength = keyLength;
	}

	public int getSaltLength() {
		return saltLength;
	}

	public void setSaltLength(int saltLength) {
		this.saltLength = saltLength;
	}

	public int getIvLength() {
		return ivLength;
	}

	public void setIvLength(int ivLength) {
		this.ivLength = ivLength;
	}

	public byte[] getIv() {
		if (iv != null && iv.length==getIvLength()) {
			return iv;
		}
		log.debug("getIv() Generando Iv(Tam. esperado {}) [{},{}]",getIvLength(),iv!=null?new String(iv):"NULL",iv!=null?iv.length:0);
		return (iv=generateIv());
	}

	public void setIv(byte[] iv) {
		this.iv = iv.clone();
	}

	public byte[] getSalt() {
		if (salt != null && salt.length==getSaltLength()) {
			return salt;
		}
		log.debug("getSalt() Generando Salt(Tam. esperado {}) [{},{}]",getSaltLength(),salt!=null?new String(salt):"NULL",salt!=null?salt.length:0);
		return (salt=generateSalt());
	}

	public void setSalt(byte[] salt) {
		this.salt = salt.clone();
	}

	public byte[] getKeyData() {
		if (keyData != null && keyData.length==getKeyLength()) {
			return keyData;
		}
		
		return generateKeyData();
	}

	public void setKeyData(byte[] keyData) {
		
		this.keyData = keyData.clone();
	}
	
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = new String(password);
	}

	protected byte[] generateSalt() {
		try {
			return getRandomBytes(getSaltLength(),AbstractEncryptor.ALGORITHM_RANDOM_NUM_GENERATOR);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		return null;
	}

	protected byte[] generateIv() {
		try {
			return getRandomBytes(getIvLength(),AbstractEncryptor.ALGORITHM_RANDOM_NUM_GENERATOR);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		return null;
	}

	protected byte[] generateKeyData() {
		PBEKeySpec keySpec = new PBEKeySpec(getPassword().toCharArray(),getSalt(), getIterationCount(), getKeyLength()*8);
		
		try {
			SecretKeyFactory keyFactory = SecretKeyFactory.getInstance(ALGORITHM_SECRET_KEY_GENERATOR);
			SecretKey secretKey = keyFactory.generateSecret(keySpec);
			return secretKey.getEncoded();
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (InvalidKeySpecException e) {
			e.printStackTrace();
		}
		
		return null;
	}

	abstract protected String getAlgorithmKey();
	abstract protected String getAlgorithmEncryptor();
	
	protected Cipher getCipher(int decryptMode) {
		
        Cipher cipher = null;
        
		try {
			cipher = Cipher.getInstance(getAlgorithmEncryptor(),"SunJCE");
			cipher.init(decryptMode, generateKey(), getAPS());
	        return cipher;
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (NoSuchPaddingException e) {
			e.printStackTrace();
		} catch (InvalidKeyException e) {
			e.printStackTrace();
		} 
		catch (InvalidAlgorithmParameterException e) {
			log.info(new String(getPassword()));
			log.info(new String(getSalt()));
			log.info(new String(getIv()));
			e.printStackTrace();
		} catch (NoSuchProviderException e) {
			e.printStackTrace();
		}
		
		return cipher;
        
	}
	
	protected AlgorithmParameterSpec getAPS() {		
		return new IvParameterSpec(getIv());
	}
	
	protected SecretKey generateKey() {

		byte[] l_keyData = getKeyData();
		
		//log.info("KEY_HASH: " + Base64Util.encode(l_keyData));

		return new SecretKeySpec(l_keyData, getAlgorithmKey());
	}

	public String encrypt(String strInput) {
		Cipher c = getCipher(Cipher.ENCRYPT_MODE);

		byte[] strInputBytesEncrypt = null;
		try {
			strInputBytesEncrypt = c.doFinal(strInput.getBytes(DEF_ENCODING));
			return Base64Util.encode(strInputBytesEncrypt);
		} catch (IllegalBlockSizeException e) {
			e.printStackTrace();
		} catch (BadPaddingException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		return null;
	}

	public String decrypt(String strEncrypt) {
		byte[] decodedValue = null;
		byte[] decValue = null;
		try {
			decodedValue = Base64Util.decode(strEncrypt);
			Cipher c = getCipher(Cipher.DECRYPT_MODE);
			decValue = c.doFinal(decodedValue);
			return new String(decValue, DEF_ENCODING);
		} catch (IllegalBlockSizeException e) {
			e.printStackTrace();
		} catch (BadPaddingException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {			
			e.printStackTrace();
		}
		return null;
	}

	protected byte[] getRandomBytes(int bytesSize, String algorithm)
			throws NoSuchAlgorithmException {
		byte[] salt = new byte[bytesSize];

		SecureRandom.getInstance(algorithm).nextBytes(salt);

		return salt;
	}

	protected byte[] combineBytes(byte[] a, byte[] b) {
		byte[] combined = new byte[a.length + b.length];
		System.arraycopy(a, 0, combined, 0, a.length);
		System.arraycopy(b, 0, combined, a.length, b.length);

		return combined;
	}

	protected byte[] longToBytes(long x) {
		ByteBuffer buffer = ByteBuffer.allocate(Long.SIZE / Byte.SIZE);
		buffer.putLong(x);
		return buffer.array();
	}

	protected long bytesToLong(byte[] bytes) {
		ByteBuffer buffer = ByteBuffer.allocate(Long.SIZE / Byte.SIZE);
		buffer.put(bytes);
		buffer.flip();// need flip
		return buffer.getLong();
	}

}
