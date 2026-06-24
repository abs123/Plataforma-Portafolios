package com.pro.pap.mf.config;

import java.util.Properties;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = {"com.pro.pap","com.pro.pad","com.pro.pap.dao.covaf","com.pro.base","com.pro.email","com.pro.paneldeusuarios","com.pro.reporte"})
@EnableJpaRepositories(basePackages = {"com.pro.pap","com.pro.pad","com.pro.pap.dao.covaf","com.pro.base","com.pro.email","com.pro.paneldeusuarios","com.pro.reporte"}, entityManagerFactoryRef = "entityManagerFactory", transactionManagerRef = "transactionManager")
@EnableTransactionManagement
public class PersistencePapConfig {

	
	@Primary
	@Bean(name="dataSource")
	public DataSource dataSource() {
        final JndiDataSourceLookup dsLookup = new JndiDataSourceLookup();
        dsLookup.setResourceRef(true);
        DataSource dataSource = dsLookup.getDataSource("jdbc/PAPMF");
        return dataSource;
    } 
	
	@Primary
	@Bean(name="entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean entityManagerFactoryBean = new LocalContainerEntityManagerFactoryBean();
        entityManagerFactoryBean.setDataSource(dataSource());
        entityManagerFactoryBean.setPackagesToScan("com.pro.pap","com.pro.pad","com.pro.pap.dao.covaf","com.pro.base","com.pro.email","com.pro.paneldeusuarios","com.pro.reporte");
        entityManagerFactoryBean.setJpaVendorAdapter(new HibernateJpaVendorAdapter()); 
        entityManagerFactoryBean.setJpaProperties(jpaProperties());
        entityManagerFactoryBean.setBeanName("entityManagerFactoryBean");
        entityManagerFactoryBean.setPersistenceUnitName("pap");
        return entityManagerFactoryBean;
    }
	
	@Primary
	@Bean(name="transactionManager")
    public JpaTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory);
        return transactionManager;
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
