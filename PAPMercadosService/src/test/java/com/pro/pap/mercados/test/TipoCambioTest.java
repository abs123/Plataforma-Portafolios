//package com.pro.pap.mercados.test;
//
//import java.util.Date;
//import java.util.List;
//
//import javax.transaction.Transactional;
//
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//import org.springframework.test.context.web.WebAppConfiguration;
//
//import com.pro.pap.mercados.service.TipoCambioService;
//import com.pro.pap.mercados.service.impl.ExcelExportUtilsConcilImpl;
//import com.pro.pap.mercados.vo.TipoCambioVO;
//
///**
// * Clase para probar la funcionalidad del servicio de custodio
// *
// * @author Hugo Islas Valdespino - hiv
// * @version 1.0
// * @since 1.0 
// * 
// */
//@WebAppConfiguration
//@RunWith(SpringJUnit4ClassRunner.class)
//@ContextConfiguration(locations = {"classpath:test-springwebapp-servlet.xml"})
//@Transactional
//public class TipoCambioTest {
//
//	private final static Logger LOGGER = LoggerFactory.getLogger(ExcelExportUtilsConcilImpl.class);
//
//	@Autowired
//	TipoCambioService tipoCambioService;
//
//
//
//	@Test
//	public void testGuardar() throws Exception {
//
//		TipoCambioVO tipoCambioVO = new TipoCambioVO();
//		tipoCambioVO.setFecha(new Date());
//		tipoCambioVO.setFechaTipoCambio(new Date());
//		tipoCambioVO.setIdUsuario(1);
//		tipoCambioVO.setMoneda("USD");
//		tipoCambioVO.setValor(21.023);
//
//		LOGGER.info(" guarda tipoCambio " + tipoCambioVO);
//		tipoCambioService.guardar(tipoCambioVO);
//
//	}
//
//	@Test
//	public void testBuscarTodos() throws Exception {
//
//
//		LOGGER.info(" buscar tipoCambio " + new Date());
//		List<TipoCambioVO>  listTipoCambioVO  = tipoCambioService.buscaPorFecha(new Date());
//		if(listTipoCambioVO != null)
//		for(TipoCambioVO tipoCambioVO : listTipoCambioVO ){
//			LOGGER.info(tipoCambioVO.toString());
//		}
//
//	}
//
//
//}
