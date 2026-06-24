
package com.pro.pap;

import java.sql.Connection;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pro.sap.bean.BeanSapCovaf;

@WebServlet("/ConciliacionGrid")
public class ConciliacionGrid extends ThreadSafeConnectorServlet {
	private static final long serialVersionUID = 1L;

	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionGrid.class);

public void configure (HttpServletRequest req, HttpServletResponse res){
		
		Connection conn=null;
		try {
		    
			ArrayList<Object> data = new ArrayList<Object>();
			ArrayList<BeanSapCovaf> arregloSapCovaf = (ArrayList<BeanSapCovaf>) req.getSession().getAttribute("arregloSapCovaf");
			
			if(arregloSapCovaf==null){
				data.add(new BeanSapCovaf());
			}
			else{
				for(BeanSapCovaf unSapCovaf : arregloSapCovaf){
					data.add(unSapCovaf);
				}
				LOGGER.info("SIZE: "+data.size());
			}
			
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);			
	        c.render_array(data, "","sociedad,ctaMayor,textoBreve,moneda,div,arrastreSaldos,saldoPerAnteriores,periodoInformeDebe,saldoHaberPerInf,saldoAcumulado,mayor,n2,n3,n4,n5,n6,saldoActual,diferencia");
			
		} catch (Throwable e) {
			LOGGER.error("", e);
		}
	}
}
