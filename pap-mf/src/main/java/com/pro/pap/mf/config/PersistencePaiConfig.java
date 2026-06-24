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
@ComponentScan(basePackages = {"com.pro.reporte"})
@EnableJpaRepositories(basePackages = {"com.pro.reporte"}, entityManagerFactoryRef = "entityManagerFactoryBeanPai", transactionManagerRef = "transactionManagerPai")
@EnableTransactionManagement
public class PersistencePaiConfig {	
	
	@Bean(name="dataSourcePai")
	public DataSource dataSourcePai() {
        final JndiDataSourceLookup dsLookup = new JndiDataSourceLookup();
        dsLookup.setResourceRef(true);
        
        DataSource dataSource = dsLookup.getDataSource("jdbc/PAPTESO");
        return dataSource;
    } 
	
	@Bean(name="entityManagerFactoryPai")
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryPai() {
        LocalContainerEntityManagerFactoryBean entityManagerFactoryBean = new LocalContainerEntityManagerFactoryBean();
        entityManagerFactoryBean.setDataSource(dataSourcePai());
        entityManagerFactoryBean.setPackagesToScan("com.pro.reporte");
        entityManagerFactoryBean.setJpaVendorAdapter(new HibernateJpaVendorAdapter()); 
        entityManagerFactoryBean.setJpaProperties(jpaProperties());
        entityManagerFactoryBean.setBeanName("entityManagerFactoryBeanPai");
        entityManagerFactoryBean.setPersistenceUnitName("papteso");
        return entityManagerFactoryBean;
    }
	
	@Bean(name="transactionManagerPai")
    public JpaTransactionManager transactionManagerPai() {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactoryPai().getObject());
        return transactionManager;
    }
	
	@Bean(name = "PaiJdbcTemplate")
	public JdbcTemplate postgresJdbcTemplate(@Qualifier("dataSourcePai")  DataSource dsPai) {
		return new JdbcTemplate(dsPai);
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
