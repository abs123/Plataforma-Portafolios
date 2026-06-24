package com.pro.mejorEjecucion;



import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;





@Configuration
public class MultipleDBConfig {
	
	
	
	@Bean(name="dataSourceSecurity")
    public DataSource dataSource() {
		final JndiDataSourceLookup dsLookup = new JndiDataSourceLookup();
        dsLookup.setResourceRef(true);
        DataSource dataSource = dsLookup.getDataSource("jdbc/PAPMF");
        return dataSource;
    }
	

	//@Primary
	@Bean(name = "mercadosJdbcTemplate")
	public JdbcTemplate jdbcTemplate(@Qualifier("dataSourceSecurity") DataSource mercados) {
		return new JdbcTemplate(mercados);
	}
	
	
	

	
	
	
	
	


}