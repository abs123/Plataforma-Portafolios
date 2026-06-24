package com.pro.pap.mf.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = {"com.pro.calculadoras"})
@EnableJpaRepositories(basePackages = {"com.pro.calculadoras"}, entityManagerFactoryRef = "entityManagerFactoryCalc", transactionManagerRef = "transactionManagerCalc")
@EnableTransactionManagement
public class PersistenceCalcConfig {

	
	@Bean(name="dataSourceCalc")
	public DataSource dataSourceCalc() {
        final JndiDataSourceLookup dsLookup = new JndiDataSourceLookup();
        dsLookup.setResourceRef(true);
        
        DataSource dataSource = dsLookup.getDataSource("jdbc/PAPCalculadoras");
        return dataSource;
    } 
	
	@Bean(name="entityManagerFactoryCalc")
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryCalc() {
        LocalContainerEntityManagerFactoryBean entityManagerFactoryBean = new LocalContainerEntityManagerFactoryBean();
        entityManagerFactoryBean.setDataSource(dataSourceCalc());
        entityManagerFactoryBean.setPackagesToScan("com.pro.calculadoras");
        entityManagerFactoryBean.setJpaVendorAdapter(new HibernateJpaVendorAdapter()); 
        entityManagerFactoryBean.setJpaProperties(jpaProperties());
        entityManagerFactoryBean.setBeanName("entityManagerFactoryBeanCalc");
        entityManagerFactoryBean.setPersistenceUnitName("calc");
        return entityManagerFactoryBean;
    }
	
	@Bean(name="transactionManagerCalc")
    public JpaTransactionManager transactionManagerCalc() {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactoryCalc().getObject());
        return transactionManager;
    }
	
	@Bean(name = "calculadorasJdbcTemplate")
	public JdbcTemplate postgresJdbcTemplate(@Qualifier("dataSourceCalc")  DataSource dsCalculadoras) {
		return new JdbcTemplate(dsCalculadoras);
	}
	
	private Properties jpaProperties() {
		Properties jpaProperties = new Properties();
        //Configures the used database dialect. This allows Hibernate to create SQL
        //that is optimized for the used database.
        jpaProperties.put("hibernate.dialect", "org.hibernate.dialect.SQLServerDialect");
        //If the value of this property is true, Hibernate writes all SQL
        //statements to the console.
        jpaProperties.put("hibernate.show_sql", "false");
        //If the value of this property is true, Hibernate will format the SQL
        //that is written to the console.
        jpaProperties.put("hibernate.format_sql", "false");
        jpaProperties.put("hibernate.current_session_context_class", "managed");
        return jpaProperties;        
    }
}
