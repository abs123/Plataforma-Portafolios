package com.pro.pap.mercados.service.impl;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import javax.transaction.Transactional.TxType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.AsientoBitacoraDAO;
import com.pro.pap.mercados.dao.AsientoCovafDAO;
import com.pro.pap.mercados.dao.AsientosInstitutoReglasDAO;
import com.pro.pap.mercados.entity.AsientoBitacora;
import com.pro.pap.mercados.entity.AsientoCovaf;
import com.pro.pap.mercados.entity.AsientosInstitutoReglas;
import com.pro.pap.mercados.entity.EstatusAsiento;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.AsientoCovafService;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.AsientoCovafVO;
import com.pro.pap.mercados.vo.EstatusAsientoVO;
import com.pro.pap.mercados.vo.SecurityUserVO;

@Service
@Transactional
public class AsientoCovafServiceImpl extends BaseServiceImpl<AsientoCovafVO>  
implements AsientoCovafService  {

	private final Logger LOGGER = LoggerFactory.getLogger(AsientoCovafService.class);

	public AsientoCovafServiceImpl() {
		super(AsientoCovafVO.class);
	}

	@Autowired
	private AsientoCovafDAO asientoCovafDAO;

	@Autowired
	AsientosInstitutoReglasDAO asientosInstitutoReglasDAO;

	@Autowired
	AsientoBitacoraDAO asientoBitacoraDAO;

	@Autowired
	SecurityUserService securityUserService;

	@Autowired
	@Qualifier(value="emailService")
	EmailService emailService;

	protected AsientoCovafDAO getBaseDAO() {
		return this.asientoCovafDAO;
	}

	public List<AsientoCovafVO> buscar(Map<String, Object> parametros) {
		List<AsientoCovafVO> listaVO = null;
		List<AsientoCovaf> lista = null;
		lista = asientoCovafDAO.buscar(parametros);
		if(lista != null  ){
			listaVO = new ArrayList<AsientoCovafVO>();
			if( lista.size() > 0 ){
				listaVO = new ArrayList<AsientoCovafVO>();
				for(AsientoCovaf asientoCovaf:lista){
					AsientoCovafVO asientoCovafVO = new AsientoCovafVO();
					asientoCovafVO.setDescripcionCovaf(asientoCovaf.getDescripcionCovaf());
					asientoCovafVO.setDescripcionInfonavit(asientoCovaf.getDescripcionInfonavit());
					asientoCovafVO.setFecha(asientoCovaf.getFecha());
					asientoCovafVO.setIdAsientoCovaf(asientoCovaf.getIdAsientoCovaf());
					asientoCovafVO.setIdEstatusAsiento(asientoCovaf.getIdEstatusAsiento());
					asientoCovafVO.setIdUsuario(asientoCovaf.getIdUsuario());
					asientoCovafVO.setMayor(asientoCovaf.getMayor());
					asientoCovafVO.setN2(asientoCovaf.getN2());
					asientoCovafVO.setN3(asientoCovaf.getN3());
					asientoCovafVO.setN4(asientoCovaf.getN4());
					asientoCovafVO.setN5(asientoCovaf.getN5());
					asientoCovafVO.setN6(asientoCovaf.getN6());
					asientoCovafVO.setMayorF(asientoCovaf.getMayorF());
					asientoCovafVO.setS1(asientoCovaf.getS1());
					asientoCovafVO.setS2(asientoCovaf.getS2());
					asientoCovafVO.setS3(asientoCovaf.getS3());
					asientoCovafVO.setS4(asientoCovaf.getS4());
					asientoCovafVO.setFechaL(asientoCovaf.getFecha().getTime());
					asientoCovafVO.setClavePortafolio(asientoCovaf.getClavePortafolio());

					SecurityUser securityUser = asientoCovaf.getSecurityUser();
					if( securityUser != null){
						SecurityUserVO securityUserVO = new SecurityUserVO();
						securityUserVO.setId(securityUser.getId());
						securityUserVO.setUsername(securityUser.getUsername());
						asientoCovafVO.setSecurityUserVO(securityUserVO);
					}
					EstatusAsiento estatusAsiento = asientoCovaf.getEstatusAsiento();
					if( estatusAsiento != null){
						EstatusAsientoVO estatusAsientoVO = new EstatusAsientoVO();
						estatusAsientoVO.setDescripcion(estatusAsiento.getDescripcion());
						estatusAsientoVO.setIdEstatusAsiento(estatusAsiento.getIdEstatusAsiento());
						asientoCovafVO.setEstatusAsientoVO(estatusAsientoVO);
						if(estatusAsientoVO.getIdEstatusAsiento()>=2){
							AsientoBitacora asientoBitacora = asientoCovafDAO.buscarByIdAsiento(asientoCovaf.getIdAsientoCovaf());
							asientoCovafVO.setFechaConfirmacionInfonavit(asientoBitacora.getFecha());
							if(asientoBitacora.getSecurityUser() != null){
								SecurityUserVO securityUserVO = new SecurityUserVO();
								SecurityUser securityUsert = asientoBitacora.getSecurityUser();
								securityUserVO.setId(securityUsert.getId());
								securityUserVO.setUsername(securityUsert.getUsername());
								asientoCovafVO.setSecurityUserVO(securityUserVO);
							}
						}
					}
					listaVO.add(asientoCovafVO);
				}
			}
		}
		return listaVO;
	}

	@Transactional(value=TxType.SUPPORTS)
	public int contar(Map<String, Object> parametros) {
		int resultado = asientoCovafDAO.contar(parametros);
		return resultado;
	}

	@Override
	public void confirmarCuenta(AsientoCovafVO asientoCovafVO, String usuarioSistema, Integer estusActualizar )  throws Exception {
		Integer estatus = null;
		asientoCovafVO.setIdError("-1");

		DecimalFormat formatter = new DecimalFormat("00");

		asientoCovafVO.setS1(formatter.format(Integer.parseInt(asientoCovafVO.getS1())));
		asientoCovafVO.setS2(formatter.format(Integer.parseInt(asientoCovafVO.getS2())));
		asientoCovafVO.setS3(formatter.format(Integer.parseInt(asientoCovafVO.getS3())));
		asientoCovafVO.setS4(formatter.format(Integer.parseInt(asientoCovafVO.getS4())));
				
		if(usuarioSistema != null){
			SecurityUserVO securityUserVO = securityUserService.buscarByUsuarioSistema(usuarioSistema);
			asientoCovafVO.setIdUsuario(securityUserVO.getId());
		}

		AsientosInstitutoReglas asientosInstitutoReglas = asientosInstitutoReglasDAO.buscarByCuenta(
				asientoCovafVO.getMayor(), asientoCovafVO.getN2(), asientoCovafVO.getN3(), asientoCovafVO.getN4(), asientoCovafVO.getN5(), asientoCovafVO.getN6());

		AsientoCovaf asientoCovaf = asientoCovafDAO.buscarByCuenta(
				asientoCovafVO.getMayor(), asientoCovafVO.getN2(), asientoCovafVO.getN3(), asientoCovafVO.getN4(), asientoCovafVO.getN5(), asientoCovafVO.getN6());

		if(asientosInstitutoReglas == null){

			if(asientoCovaf != null ){
				if( asientoCovaf.getIdEstatusAsiento() == EstatusAsiento.RECIBIDA_COVAV  && estusActualizar == EstatusAsiento.CONFIRMADA_INFONAVIT  ){
					estatus = EstatusAsiento.CONFIRMADA_INFONAVIT;
				}else if( asientoCovaf.getIdEstatusAsiento() == EstatusAsiento.CONFIRMADA_INFONAVIT  && estusActualizar == EstatusAsiento.CONFIRMADA_COVAF){
					if(		asientoCovafVO.getS1().equals(asientoCovaf.getS1()) && 
							asientoCovafVO.getS2().equals(asientoCovaf.getS2()) &&
							asientoCovafVO.getS3().equals(asientoCovaf.getS3()) &&
							asientoCovafVO.getS4().equals(asientoCovaf.getS4())
							){
						estatus = EstatusAsiento.CONFIRMADA_COVAF;
					}else{
						asientoCovafVO.setDescError("ERROR: La cuenta confirmada por infonavit, no corresponde con la confirmada por COVAF.");
					}
				}else{
					asientoCovafVO.setDescError("ERROR: La cuenta no tiene un estatus correcto para confirmarla.");
				}

				if(estatus != null){

					if(estatus != EstatusAsiento.CONFIRMADA_COVAF)
						asientoCovaf.setDescripcionInfonavit(asientoCovafVO.getDescripcionInfonavit());
					asientoCovaf.setMayorF(asientoCovafVO.getMayorF());
					asientoCovaf.setS1(formatter.format(Integer.parseInt(asientoCovafVO.getS1())));
					asientoCovaf.setS2(formatter.format(Integer.parseInt(asientoCovafVO.getS2())));
					asientoCovaf.setS3(formatter.format(Integer.parseInt(asientoCovafVO.getS3())));
					asientoCovaf.setS4(formatter.format(Integer.parseInt(asientoCovafVO.getS4())));
					asientoCovaf.setIdUsuario(asientoCovafVO.getIdUsuario());
					asientoCovaf.setIdEstatusAsiento(estatus);
					asientoCovafDAO.actualizar(asientoCovaf);
					asientoCovafVO.setIdError("0");
					asientoCovafVO.setDescError("OK: La cuenta se confirmo de manera correcta.");
					if(estatus == EstatusAsiento.CONFIRMADA_INFONAVIT){
						Map<String, String> mapaParametros = new HashMap<String, String>();
						mapaParametros.put("numeroCuenta", asientoCovaf.getCuentaCOVAFG());
						mapaParametros.put("descripcionCovaf", asientoCovaf.getDescripcionCovaf());
						mapaParametros.put("numeroCuentaInfonavit", asientoCovaf.getCuentaINFONAVITG());
						mapaParametros.put("descripcionInfonavit", asientoCovaf.getDescripcionInfonavit());
						mapaParametros.put("portafolio", asientoCovaf.getClavePortafolio());
						emailService.sendEmailByEventoCorreo(EmailService.CONFIRMACION_INFONAVIT, mapaParametros, null, null);
					}

					if(estatus == EstatusAsiento.CONFIRMADA_COVAF ){

						Map<String, String> mapaParametros = new HashMap<String, String>();
						mapaParametros.put("numeroCuenta", asientoCovaf.getCuentaCOVAFG());
						mapaParametros.put("descripcionCovaf", asientoCovaf.getDescripcionCovaf());
						mapaParametros.put("numeroCuentaInfonavit", asientoCovaf.getCuentaINFONAVITG());
						mapaParametros.put("descripcionInfonavit", asientoCovaf.getDescripcionInfonavit());
						mapaParametros.put("portafolio", asientoCovaf.getClavePortafolio());

						asientosInstitutoReglas = new AsientosInstitutoReglas();
						asientosInstitutoReglas.setCargoAbono(null);
						asientosInstitutoReglas.setDescripcion(asientoCovaf.getDescripcionCovaf());
						asientosInstitutoReglas.setMvto(asientoCovaf.getDescripcionCovaf());
						asientosInstitutoReglas.setFechaActualizacion(new Date());
						asientosInstitutoReglas.setFechaAlta(new Date());
						asientosInstitutoReglas.setOpcnF(asientoCovaf.getDescripcionCovaf());
						asientosInstitutoReglas.setPoliza(null);
						asientosInstitutoReglas.setRegla(null);
						asientosInstitutoReglas.setSts(null);
						asientosInstitutoReglas.setTipoValor(null);
						asientosInstitutoReglas.setbConciliacionCovaf(false);

						asientosInstitutoReglas.setMayor(asientoCovafVO.getMayor());
						asientosInstitutoReglas.setN2(asientoCovafVO.getN2());
						asientosInstitutoReglas.setN3(asientoCovafVO.getN3());
						asientosInstitutoReglas.setN4(asientoCovafVO.getN4());
						asientosInstitutoReglas.setN5(asientoCovafVO.getN5());
						asientosInstitutoReglas.setN6(asientoCovafVO.getN6());
						asientosInstitutoReglas.setClavePortafolio(asientoCovafVO.getClavePortafolio());


						try{
							asientosInstitutoReglas.setMayorF(asientoCovafVO.getMayorF());
							asientosInstitutoReglas.setS1(formatter.format(Integer.parseInt(asientoCovafVO.getS1())));
							asientosInstitutoReglas.setS2(formatter.format(Integer.parseInt(asientoCovafVO.getS2())));
							asientosInstitutoReglas.setS3(formatter.format(Integer.parseInt(asientoCovafVO.getS3())));
							asientosInstitutoReglas.setS4(formatter.format(Integer.parseInt(asientoCovafVO.getS4())));

							asientosInstitutoReglasDAO.guardar(asientosInstitutoReglas);
							emailService.sendEmailByEventoCorreo(EmailService.CONFIRMACION_COVAF, mapaParametros, null, null);
						}catch(NumberFormatException nfe){
							asientoCovafVO.setDescError("ERROR: En el formato de la cuenta, favor de verificar.");
						}catch(IllegalArgumentException il){
							asientoCovafVO.setDescError("ERROR: En el formato de la cuenta, favor de verificar.");
						} 
					}
				}
			}else{
				asientoCovafVO.setDescError("ERROR: La cuenta no existe, primero se tiene que dar de alta.");
			}

		}else{
			asientoCovafVO.setDescError("ERROR: La cuenta ya existe y fue confirmada por COVAF.");
		}

		AsientoBitacora asientoBitacora = new AsientoBitacora();
		if(asientoCovaf != null && asientoCovaf.getIdAsientoCovaf() != null)
			asientoBitacora.setIdAsientoCovaf(asientoCovaf.getIdAsientoCovaf());
		asientoBitacora.setFecha(new Date());
		asientoBitacora.setIdEstatusAsiento(estatus); //inserta sistema
		asientoBitacora.setIdUsuarioModifica(asientoCovafVO.getIdUsuario());

		asientoBitacoraDAO.guardar(asientoBitacora);
	}

	@Override
	public void altaCuenta(AsientoCovafVO asientoCovafVO, String usuarioSistema) throws Exception {
		LOGGER.info("Inicia altaCuenta");
		asientoCovafVO.setIdError("-1");


		if(usuarioSistema != null){
			SecurityUserVO securityUserVO = securityUserService.buscarByUsuarioSistema(usuarioSistema);
			asientoCovafVO.setIdUsuario(securityUserVO.getId());
		}

		AsientosInstitutoReglas asientosInstitutoReglas = asientosInstitutoReglasDAO.buscarByCuenta(
				asientoCovafVO.getMayor(), asientoCovafVO.getN2(), asientoCovafVO.getN3(), asientoCovafVO.getN4(), asientoCovafVO.getN5(), asientoCovafVO.getN6());

		AsientoCovaf asientoCovaf = asientoCovafDAO.buscarByCuenta(
				asientoCovafVO.getMayor(), asientoCovafVO.getN2(), asientoCovafVO.getN3(), asientoCovafVO.getN4(), asientoCovafVO.getN5(), asientoCovafVO.getN6());


		if(asientosInstitutoReglas == null){

			if(asientoCovaf == null){

				asientoCovaf = new AsientoCovaf();

				asientoCovaf.setDescripcionCovaf(asientoCovafVO.getDescripcionCovaf());
				asientoCovaf.setFecha(new Date());
				asientoCovaf.setMayor(asientoCovafVO.getMayor());
				asientoCovaf.setN2(asientoCovafVO.getN2());
				asientoCovaf.setN3(asientoCovafVO.getN3());
				asientoCovaf.setN4(asientoCovafVO.getN4());
				asientoCovaf.setN5(asientoCovafVO.getN5());
				asientoCovaf.setN6(asientoCovafVO.getN6());
				asientoCovaf.setIdUsuario(asientoCovafVO.getIdUsuario());
				asientoCovaf.setIdEstatusAsiento(EstatusAsiento.RECIBIDA_COVAV);
				asientoCovaf.setClavePortafolio(asientoCovafVO.getClavePortafolio());

				asientoCovafDAO.guardar(asientoCovaf);
				asientoCovafVO.setIdError("0");
				asientoCovafVO.setDescError("OK: La cuenta se agrego de manera correcta");
				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("numeroCuenta", asientoCovaf.getCuentaCOVAFG());
				mapaParametros.put("portafolio", asientoCovaf.getClavePortafolio());
				emailService.sendEmailByEventoCorreo(EmailService.ALTA_CUENTA, mapaParametros, null, null);


			}else{
				asientoCovafVO.setDescError("ERROR: La cuenta ya existe, aun no ha sido confirmada");
			}
		}else{
			asientoCovafVO.setDescError("ERROR: La cuenta ya existe y fue confirmada por COVAF");
		}

		AsientoBitacora asientoBitacora = new AsientoBitacora();
		if(asientoCovaf != null && asientoCovaf.getIdAsientoCovaf() != null)
			asientoBitacora.setIdAsientoCovaf(asientoCovaf.getIdAsientoCovaf());
		asientoBitacora.setFecha(new Date());
		asientoBitacora.setIdEstatusAsiento(EstatusAsiento.RECIBIDA_COVAV); //inserta sistema
		asientoBitacora.setIdUsuarioModifica(asientoCovafVO.getIdUsuario());
		//		asientoBitacora.setDescError(asientoCovafVO.getDescError());

		asientoBitacoraDAO.guardar(asientoBitacora);

		LOGGER.info("Inicia altaCuenta");
	}
}
