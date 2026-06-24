package com.pro.pap.mercados.service.util;


import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UtilPassword {


	static Logger LOGGER = LoggerFactory.getLogger("UtilPassword");
	private static final int iterations = 10000;
	
	public static boolean validatePassword(String originalPassword, String storedPassword)
			throws NoSuchAlgorithmException, java.security.spec.InvalidKeySpecException{

		String[] parts = storedPassword.split(":");
		byte[] salt = fromHex(parts[1]);
		byte[] hash = fromHex(parts[2]);
		LOGGER.debug("validatePassword = " + originalPassword);

		PBEKeySpec spec = new PBEKeySpec(originalPassword.toCharArray(), salt, iterations, hash.length * 8);
		SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
		byte[] testHash = skf.generateSecret(spec).getEncoded();

		int diff = hash.length ^ testHash.length;
		for (int i = 0; (i < hash.length) && (i < testHash.length); i++)
		{
			diff |= hash[i] ^ testHash[i];
		}
		return diff == 0;

	}

	private static byte[] fromHex(String hex)
			throws NoSuchAlgorithmException
	{
		byte[] bytes = new byte[hex.length() / 2];
		for (int i = 0; i < bytes.length; i++)
		{
			bytes[i] = ((byte)Integer.parseInt(hex.substring(2 * i, 2 * i + 2), 16));
		}
		return bytes;
	}


	public static String generateStrongPasswordHash(String password)
			throws NoSuchAlgorithmException, java.security.spec.InvalidKeySpecException
	{
		char[] chars = password.toCharArray();
		byte[] salt = getSalt().getBytes();
		PBEKeySpec spec = new PBEKeySpec(chars, salt, iterations, 1024);
		SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
		byte[] hash = skf.generateSecret(spec).getEncoded();
		return iterations + ":" + toHex(salt) + ":" + toHex(hash);
	}





	private static String getSalt()
			throws NoSuchAlgorithmException
	{
		SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
		byte[] salt = new byte[16];
		sr.nextBytes(salt);
		return salt.toString();
	}






	private static String toHex(byte[] array)
			throws NoSuchAlgorithmException
	{
		BigInteger bi = new BigInteger(1, array);
		String hex = bi.toString(16);
		int paddingLength = array.length * 2 - hex.length();
		if (paddingLength > 0)
		{
			return String.format(new StringBuilder("%0").append(paddingLength).append("d").toString(), new Object[] { Integer.valueOf(0) }) + hex;
		}
		return hex;
	}
	
	
	public static String politicaPassword(){
		 
		   String SALTCHARS = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
		   
		   

            return null;
		
		
	}

	public static String getRandomPassword() {
		String key = ("ABCDEFGHIJKLMNOPQRSTUVWXYZ!#$%&/()=?abcdefghijklmnopqrstuvwxyz"+
				"ABCDEFGHIJKLMNOPQRSTUVWXYZ!#$%&/()=?abcdefghijklmnopqrstuvwxyz");
		String pswd = "";

		SimpleDateFormat sdfs = new SimpleDateFormat("s");
		SimpleDateFormat sdfm = new SimpleDateFormat("SSS");
		Date now = new Date();
		int time = Integer.parseInt( sdfs.format( now.getTime() ) );

		for (int i = 0; i < 6; i++) {
			pswd+=(key.charAt((int)(Math.random() * time)));
		}
		int milis = Integer.parseInt( sdfm.format( now.getTime() ) );

		return pswd + (int)(Math.random() * milis);
	}
}
