//package com.pro.pap.mercados.test;
//
//import java.util.HashMap;
//import java.util.Map;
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
//import com.pro.pap.mercados.service.EmailService;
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
//@ContextConfiguration(locations = {"classpath*:test-springwebapp-servlet.xml"})
//@Transactional
//public class EmailTest {
//
//    private final static Logger LOGGER = LoggerFactory.getLogger(EmailTest.class);
//
//	@Autowired
//	EmailService emailService;
//
//	@Test
//	public void testBuscarTodos() throws Exception {
//		LOGGER.info("send mail");
//		
//		String html = "<p>Estimados:</p><br><p>Adjunto saldo final de efectivo del d&iacute;a de hoy.</p><br><table style=\"border-collapse:collapse;\"><tr style=\"background-color:#00B0F0;\"><th style=\"padding:10px; border: 1px solid #000000;\">Fecha</th><th style=\"padding:10px; border: 1px solid #000000;\">Portafolio</th> <th style=\"padding:10px; border: 1px solid #000000;\">Saldo&nbsp;Final</th></tr><tr><td style=\"padding:10px; border: 1px solid #000000;\">Jill</td><td style=\"padding:10px; border: 1px solid #000000;\">Smith</td> <td style=\"padding:10px; border: 1px solid #000000; text-align:right;\">50</td></tr></table>";
//		
//		Map<String, String> params = new HashMap<String , String>();
//		params.put("msg", html);
//		
//		emailService.sendEmailByEventoCorreo(1, params, null, null);
//	}
//
//
//}
