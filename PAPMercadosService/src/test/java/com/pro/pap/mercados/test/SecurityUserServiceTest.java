//package com.pro.pap.mercados.test;
//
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
//import com.pro.pap.mercados.service.SecurityUserService;
//import com.pro.pap.mercados.vo.SecurityUserVO;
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
//public class SecurityUserServiceTest {
//
//    private final static Logger LOGGER = LoggerFactory.getLogger(SecurityUserServiceTest.class);
//
//	@Autowired
//	SecurityUserService securityUserService;
//
//
//
//	@Test
//	public void testBuscarTodos() throws Exception {
//		List<SecurityUserVO> listaSecurityUserVO = securityUserService.buscarTodos();
//		for(SecurityUserVO securityUserVO:listaSecurityUserVO)
//			LOGGER.info(securityUserVO.toString());
//
//	}
//
//
//}
