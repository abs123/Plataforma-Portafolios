package seguridad;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import seguridad.encriptacion.EncryptorAESRandomSalt;

public class TokenValidation {
	private static final Logger logger = LoggerFactory.getLogger(TokenValidation.class);
	private static final String SEPARATOR="|";
	
	protected SimpleDateFormat sdf = null;
	protected SimpleDateFormat sdf2 = null;
	
	protected EncryptorAESRandomSalt aes = new EncryptorAESRandomSalt();

	public TokenValidation(String usuario, String nu_token) {
		if(usuario==null || usuario.length()==0 || nu_token==null || nu_token.length()==0)
		{
			throw new NullPointerException("Parametro en blanco o nulo");
		}
		
		sdf = new SimpleDateFormat("yyMMdd");
		sdf2 = new SimpleDateFormat("yyMMdd HH:mm:ss");
		sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
		sdf2.setTimeZone(TimeZone.getTimeZone("UTC"));
		
		//Siempre tiene que ser de 16 caracteres.
		String iv = String.format("%6s%10s", sdf.format(new Date()), usuario);
		
		try {
			aes.setPassword(nu_token);
			aes.setIv(iv.getBytes("UTF-8"));
		} catch (UnsupportedEncodingException e) {
			logger.error("",e);
		}
	}

	public String generateToken(String rawToken){   
		rawToken+=SEPARATOR+sdf2.format(new Date());
	
	    String tokenEncr = aes.encrypt(rawToken);
		
		return tokenEncr;
	}	

	public static void main(String[] args) throws InterruptedException {
		
		Logger logger = LoggerFactory.getLogger(TokenValidation.class);
		
		String rawToken1="FI  140709   001-1TRINFO01";
		String rawToken2="400329482018-03-13TRINFO01";
		String rawToken3="FI  140709   001TRINFO01";
		
		TokenValidation tokenValidation = new TokenValidation("QUIROZSAT2","1234567890");
		String token1 = tokenValidation.generateToken(rawToken1);
		logger.info("TOKEN 1: {}",token1);
		
		String token2 = tokenValidation.generateToken(rawToken2);
		logger.info("TOKEN 2: {}",token2);
		
		String token3 = tokenValidation.generateToken(rawToken3);
		logger.info("TOKEN 3: {}",token3);
	}
}
