
package com.pro.pap;

import java.sql.Connection;
import java.util.ArrayList;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.ConnectorServlet;
import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pro.sap.bean.BeanSaldosInstituto;

@WebServlet("/CargoAbonoGrid")
public class CargoAbonoGrid extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(CargoAbonoGrid.class);

	private static final long serialVersionUID = 1L;	


	public void configure (HttpServletRequest req, HttpServletResponse res){

		Connection conn=null;
		String ruta="";
		try {


			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();
			ruta = req.getParameter("ruta");

			ArrayList<Object> data = new ArrayList<Object>();
			ArrayList<BeanSaldosInstituto> reglas = (ArrayList<BeanSaldosInstituto>) req.getSession().getAttribute("arregloInstituto");

			for(BeanSaldosInstituto unaRegla : reglas){
				data.add(unaRegla);
			}
			LOGGER.info("SIZE: "+data.size());


			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			
			c.servlet(req, res);

			c.render_array(data, "","agrupacion,cargo,registroCargo,abono,registroAbono,registrosTotales,saldo");
		} catch (Throwable e) {
			LOGGER.error("", e);

		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}
	}

}
