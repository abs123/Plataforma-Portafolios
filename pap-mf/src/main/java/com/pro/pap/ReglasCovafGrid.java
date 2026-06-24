package com.pro.pap;

import java.sql.Connection;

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

@WebServlet("/ReglasCovafGrid")
public class ReglasCovafGrid extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(ReglasCovafGrid.class);
	private static final long serialVersionUID = 1L;

	public void configure (HttpServletRequest req, HttpServletResponse res){

		Connection conn=null;
		try {


			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			GridConnector c = new GridConnector(conn,DBType.MSSQL);

			c.servlet(req, res);

			String query = "SELECT Id, isnull(CargoAbono,'NULL') as CargoAbono, isnull(Mayor,'NULL') as Mayor, isnull(N2, 'NULL') as N2, isnull(N3, 'NULL') as N3, isnull(N4, 'NULL') as N4, isnull(N5, 'NULL') as N5, isnull(N6, 'NULL') as N6, isnull(TipoValor,'NULL') as TipoValor, isnull(Poliza, 'NULL') as Poliza, isnull(OpcnF, 'NULL') as OpcnF, isnull(Mvto, 'NULL') as Mvto, isnull(MayorF, 'NULL') as MayorF, isnull(S1, 'NULL') as S1, isnull(S2, 'NULL') as S2, isnull(S3, 'NULL') as S3, isnull(S4, 'NULL') as S4, isnull(Regla, 'NULL') as Regla, isnull(Sts, 'NULL') as Sts FROM AsientosInstitutoReglas ";

			LOGGER.info(query);
			LOGGER.info("", c);

			c.render_complex_sql(query, "Id", "CargoAbono,Mayor,N2,N3,N4,N5,N6,TipoValor,Poliza,OpcnF,Mvto,MayorF,S1,S2,S3,S4,Regla,Sts");

			conn.close();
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
