package com.pro.paneldeusuarios.serviceimpl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.paneldeusuarios.controller.SecurityFunctionController;
import com.pro.paneldeusuarios.dao.SecurityFunctionDAO;
import com.pro.paneldeusuarios.entity.SecurityFunction;
import com.pro.paneldeusuarios.service.SecurityFunctionService;
import com.pro.paneldeusuarios.service.SecurityRolService;
import com.pro.paneldeusuarios.vo.SecurityFunctionVO;
import com.pro.paneldeusuarios.vo.SecurityRolVO;

@Service
public class SecurityFunctionServiceImpl implements SecurityFunctionService {
	
	private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SecurityFunctionServiceImpl.class);
	
	@Autowired
	private SecurityFunctionDAO securityFunctionDAO;

	
	@Override
	public List<SecurityFunctionVO> getByIdRol(Integer idRol){
		
		List<SecurityFunctionVO> listaVO = null;
		List<SecurityFunction>  lista = securityFunctionDAO.getByIdRol(idRol);
		if(lista!= null && lista.size() > 0){
			listaVO = new ArrayList<SecurityFunctionVO>();
			for (SecurityFunction securityFunction : lista) {
				 SecurityFunctionVO securityFunctionVO = new SecurityFunctionVO();
				 securityFunctionVO.setNombreFunction(securityFunction.getNombreFunction());
				 securityFunctionVO.setDescripcion(securityFunction.getNombreFunction());
				 securityFunctionVO.setIdSecurityFucntion(securityFunction.getIdSecurityFucntion());
				 securityFunctionVO.setActivo(securityFunction.isActivo());
				 listaVO.add(securityFunctionVO);
				
			}
		}
		
		
		return listaVO;

		
	}
	
	@Override
	public byte[] generarReporteDeRolesPermisos(List<SecurityRolVO> roles) throws IOException{
		
        Workbook workbook = new XSSFWorkbook();
		
		Sheet firstSheet =   workbook.createSheet();
		
		int fila = 3;
		
		int columna = 1;
		
		Row row = firstSheet.createRow(fila);
		
		for (SecurityRolVO securityRolVO : roles) {
			
            Cell celda = row.createCell(columna);
			
			celda.setCellValue(securityRolVO.getNombre());
			
			List<SecurityFunctionVO> detalles = getByIdRol(securityRolVO.getId());
			 
			 columna++;
			for (SecurityFunctionVO securityFunctionVO : detalles) {
				
				if(securityFunctionVO.isActivo()){
					fila++;
					 Row details = firstSheet.getRow(fila);
					 if(details==null){
						  details = firstSheet.createRow(fila);
					 }
					 Cell de = details.createCell(columna);
					 de.setCellValue(securityFunctionVO.descripcion);
				}
				
				 
			}
			columna++;
			fila = 3;
		    
		}
		
		
		
		
		for (int index = 1;index<(roles.size()*2);index++) {
			firstSheet.autoSizeColumn(index);
		}
		
		
		
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		workbook.write(baos);
		workbook.close();
		baos.close();
		
		return baos.toByteArray();
		
	}
	
	
 
	
	
	@Override
	public  SecurityFunctionVO seleccionarDeseleccionar(SecurityFunctionVO securityFunctionVO){
		LOGGER.info("SecurityFunctionVO" + securityFunctionVO);
		SecurityFunction securityFunction = new SecurityFunction();
		securityFunction.setIdRol(securityFunctionVO.getIdRol());
		securityFunction.setIdSecurityFucntion(securityFunctionVO.getIdSecurityFucntion());
		securityFunction.setActivo(securityFunctionVO.isActivo());
		securityFunctionVO.setIdError(1);
		securityFunction.setUrlPagina(securityFunctionVO.getUrl());
		securityFunction.setDescripcion(securityFunctionVO.getDescripcion());
		securityFunction.setNombreFunction(securityFunction.getNombreFunction());
		securityFunction.setNombreRol(securityFunctionVO.getNombreRol());
		try{
			securityFunctionDAO.seleccionarDeseleccionar(securityFunction);
			securityFunctionVO.setIdError(0);
		}catch(Exception e){
			securityFunctionVO.setIdError(1);
		}
		
		
		return securityFunctionVO;
		
		
	}

}
