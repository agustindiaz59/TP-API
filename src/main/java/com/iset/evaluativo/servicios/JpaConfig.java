package com.iset.evaluativo.servicios;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.activation.DataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.xml.crypto.Data;

@Configuration
public class JpaConfig {

    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        // JpaTransactionManager es la implementación estándar para entornos que usan JPA/Hibernate.
        JpaTransactionManager transactionManager = new JpaTransactionManager();

        // Se le pasa la fábrica de entidades para que sepa con qué unidad de persistencia trabajar.
        transactionManager.setEntityManagerFactory(entityManagerFactory);

        return transactionManager;
    }
}
