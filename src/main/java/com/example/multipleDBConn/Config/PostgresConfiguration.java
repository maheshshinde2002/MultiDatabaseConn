package com.example.multipleDBConn.Config;


import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.multipleDBConn.PostgreSQL.repository",
        transactionManagerRef = "postgresTransactionManager",
        entityManagerFactoryRef = "postgresEntityManagerFactory"
)
public class PostgresConfiguration {

}