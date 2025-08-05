package com.khalifa.clinic.prescription.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.khalifa.clinic.prescription.repository",
        entityManagerFactoryRef = "prescriptionEntityManager",
        transactionManagerRef = "prescriptionTransactionManager"
)
public class PrescriptionDataSourceConfig {

    @Bean(name = "prescriptionDataSourceProperties")
    @ConfigurationProperties("prescription.datasource")
    public DataSourceProperties prescriptionDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "prescriptionDataSource")
    public DataSource prescriptionDataSource(
            @Qualifier("prescriptionDataSourceProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder().build();
    }

    @Bean(name = "prescriptionEntityManager")
    public LocalContainerEntityManagerFactoryBean prescriptionEntityManager(
            EntityManagerFactoryBuilder builder,
            @Qualifier("prescriptionDataSource") DataSource dataSource) {
        return builder
                .dataSource(dataSource)
                .packages("com.khalifa.clinic.prescription.model")
                .persistenceUnit("prescription")
                .build();
    }

    @Bean(name = "prescriptionTransactionManager")
    public PlatformTransactionManager prescriptionTransactionManager(
            @Qualifier("prescriptionEntityManager") EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}
