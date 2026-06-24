package com.pro.base.service.impl;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.LlaveSeguridadDAO;
import com.pro.base.dto.LlaveSeguridadVO;
import com.pro.base.entity.LlaveSeguridad;
import com.pro.base.service.LlaveSeguridadService;
@Service("llaveSeguridadService")
public class LlaveSeguridadServicesImpl implements LlaveSeguridadService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LlaveSeguridadServicesImpl.class);

	@Autowired
	private LlaveSeguridadDAO llaveSeguridadDAO;


	@Override
	public List<LlaveSeguridadVO> obtenerLLaves() {
		List<LlaveSeguridadVO> listaLlaveVO = new ArrayList<LlaveSeguridadVO>();
		try {
			List<LlaveSeguridad> lista = llaveSeguridadDAO.getLLaves();
			if(lista != null && lista.size() > 0){
				for(LlaveSeguridad lsitaLLaves: lista){
					LlaveSeguridadVO porta = new LlaveSeguridadVO(); 
					BeanUtils.copyProperties(lsitaLLaves, porta);
					//porta.setValor(porta.getLlave().toUpperCase().contains("PASS")? "*****": decrypt(porta.getValor(), porta.getLlave()));

					listaLlaveVO.add(porta);
				}
			}
		}catch(Exception e) {
			LOGGER.error("erro: " +  e.getMessage()) ;
			e.printStackTrace();
			listaLlaveVO =  null; 
		}
		return listaLlaveVO;	
	}



	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void insertarLlave(LlaveSeguridadVO llavesserguridadVO) {
		LOGGER.info("entra a insertar:" + llavesserguridadVO);
		LlaveSeguridad  llavenueva = null ; 
		try {
			llavenueva = new LlaveSeguridad();
			llavenueva.setValor(encrypt(llavesserguridadVO.getValor(), llavesserguridadVO.getLlave()));
			llavenueva.setLlave(llavesserguridadVO.getLlave());
			llavenueva.setUsuario(llavesserguridadVO.getUsuario());
			llavenueva.setFechaCreacion(new Date());

			llaveSeguridadDAO.insertaLlave(llavenueva);

		} catch (Exception e) {
			LOGGER.error("error ********=>" + e);
			e.printStackTrace();
		}

		LOGGER.info("llave guardada:" + llavenueva);
	}

	@Override
	public  LlaveSeguridadVO obtenerLLavesKey(String llave) {
		LOGGER.debug("consulta de llave:" +  llave);
		LlaveSeguridadVO llaveSeguridadVO = null;
		LlaveSeguridad llaveSeguridad = llaveSeguridadDAO.getLLavesLlave(llave);

		if (llaveSeguridad != null) {

			LOGGER.debug("llave encontrada en base de datos: " + llaveSeguridad );

			llaveSeguridadVO = new LlaveSeguridadVO();
			llaveSeguridadVO.setId(llaveSeguridad.getId());
			llaveSeguridadVO.setLlave(llaveSeguridad.getLlave());
			llaveSeguridadVO.setValor(decrypt(llaveSeguridad.getValor(), llaveSeguridad.getLlave()));
			if (!llaveSeguridadVO.getLlave().contains("pass")) {
				LOGGER.debug("id llave: " + llaveSeguridadVO.getId()  + ", nombre llave: " +  llaveSeguridadVO.getLlave() + ", valor llave: "  + llaveSeguridadVO.getValor());
			}else {
				LOGGER.debug("id llave: " + llaveSeguridadVO.getId()  + ", nombre llave: " +  llaveSeguridadVO.getLlave() + ", valor llave: ******"  );
			}
		}else {
			LOGGER.info("llave no encontrada en BD: " + llave);
		}


		return llaveSeguridadVO;

	}

	public SecretKeySpec setKey( String myKey,byte[] key) {
		SecretKeySpec secretKey =  null; 
		MessageDigest sha = null;
		try {
			key = myKey.getBytes("UTF-8");
			sha = MessageDigest.getInstance("SHA-1");
			key = sha.digest(key);
			key = Arrays.copyOf(key, 16);
			secretKey = new SecretKeySpec(key, "AES");
			LOGGER.debug("mapabits" +  key);
		} catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
			LOGGER.error("Error" +  e.getMessage());
			e.printStackTrace();
			secretKey = null; 
		}
		return secretKey; 
	}

	public String encrypt( String strToEncrypt,  String secret) {
		SecretKeySpec secretKey = null;
		byte[] key= null;
		try {
			secretKey = setKey(secret,key);
			Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, secretKey);
			return Base64.getEncoder()
					.encodeToString(cipher.doFinal(strToEncrypt.getBytes("UTF-8")));
		} catch (Exception e) {
			LOGGER.error("Error while encrypting: " + e.toString());
		}
		return null;
	}

	public String decrypt( String strToDecrypt,  String secret) {
		SecretKeySpec secretKey = null;
		byte[] key= null;
		try {
			secretKey = setKey(secret,key);
			Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
			cipher.init(Cipher.DECRYPT_MODE, secretKey);
			return new String(cipher.doFinal(Base64.getDecoder()
					.decode(strToDecrypt)));
		} catch (Exception e) {
			System.out.println("Error while decrypting: " + e.toString());
		}
		return null;
	}


	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void editarLlave(LlaveSeguridadVO llavesserguridadVO) {
		LOGGER.info("entra a editarLlave:" + llavesserguridadVO);
		Date fecha = new Date();


		LlaveSeguridad llavenueva = new LlaveSeguridad();
		LlaveSeguridad llaveVieja = llaveSeguridadDAO.getLLavesLlave(llavesserguridadVO.getLlave());
		if(llaveVieja!=null && llaveVieja.getId()>0) {


			Integer idLlave  = llaveVieja.getId();
			LOGGER.info("id:" + idLlave);

			llavenueva.setId(idLlave);
			llavenueva.setValor(encrypt(llavesserguridadVO.getValor(), llavesserguridadVO.getLlave()));
			llavenueva.setLlave(llavesserguridadVO.getLlave());
			llavenueva.setUsuario(llavesserguridadVO.getUsuario());
			llavenueva.setFechaCreacion(fecha);
			LOGGER.info("" + llavenueva);
			try {
				llaveSeguridadDAO.insertaLlave(llavenueva);

			} catch (Exception e) {
				LOGGER.error("error ********=>" + e);
				e.printStackTrace();
			}
		}
		LOGGER.info("llave guardada:" + llavenueva);
	}



	public void eliminarLLave (LlaveSeguridadVO llavesserguridadVO) {
		LOGGER.info("entra a eliminar llave id " + llavesserguridadVO.getId());
		llaveSeguridadDAO.eliminarLLaves(llavesserguridadVO.getId());
	}
}
