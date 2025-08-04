package com.khalifa.clinic.patient.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.khalifa.clinic.patient.repository",
        entityManagerFactoryRef = "patientEntityManager",
        transactionManagerRef = "patientTransactionManager"
)
public class PatientDataSourceConfig {

    @Primary
    @Bean(name = "patientDataSourceProperties")
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties patientDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean(name = "patientDataSource")
    public DataSource patientDataSource(
            @Qualifier("patientDataSourceProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder().build();
    }

    @Primary
    @Bean(name = "patientEntityManager")
    public LocalContainerEntityManagerFactoryBean patientEntityManager(
            EntityManagerFactoryBuilder builder,
            @Qualifier("patientDataSource") DataSource dataSource) {
        return builder
                .dataSource(dataSource)
                .packages("com.khalifa.clinic.patient.model")
                .persistenceUnit("patient")
                .build();
    }

    @Primary
    @Bean(name = "patientTransactionManager")
    public PlatformTransactionManager patientTransactionManager(
            @Qualifier("patientEntityManager") EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}
