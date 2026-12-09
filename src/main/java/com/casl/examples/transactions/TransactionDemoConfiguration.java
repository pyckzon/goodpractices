package com.casl.examples.transactions;

import com.casl.examples.persistence.AccountEntity;
import com.casl.examples.persistence.AuthorQueryService;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Map;
import java.util.UUID;

@Configuration(proxyBeanMethods = false)
@EnableTransactionManagement
@ComponentScan(basePackageClasses = {AccountService.class, AuthorQueryService.class})
@Profile("demo")
@PropertySource("classpath:application-demo.properties")
public class TransactionDemoConfiguration {
    @Bean
    public DataSource dataSource(Environment environment) {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(environment.getRequiredProperty("demo.datasource.url-prefix") + UUID.randomUUID());
        dataSource.setUsername(environment.getRequiredProperty("demo.datasource.username"));
        dataSource.setPassword(environment.getRequiredProperty("demo.datasource.password"));
        dataSource.setMaximumPoolSize(2);
        dataSource.setMinimumIdle(0);
        return dataSource;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            DataSource dataSource,
            Environment environment
    ) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPackagesToScan(AccountEntity.class.getPackageName());
        factory.setPersistenceUnitName("transaction-demo");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        factory.setJpaPropertyMap(Map.of(
                "hibernate.hbm2ddl.auto", environment.getRequiredProperty("demo.jpa.ddl-auto"), // Error común: create en una base compartida puede borrar tablas.
                "hibernate.show_sql", environment.getRequiredProperty("demo.jpa.show-sql"),
                "hibernate.format_sql", "false",
                "hibernate.jdbc.time_zone", environment.getRequiredProperty("demo.jpa.jdbc-time-zone"),
                "hibernate.generate_statistics", "true",
                "hibernate.session.events.log", "false"
        ));
        return factory;
    }

    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    public static org.springframework.context.annotation.AnnotationConfigApplicationContext openContext() {
        org.springframework.context.annotation.AnnotationConfigApplicationContext context =
                new org.springframework.context.annotation.AnnotationConfigApplicationContext();
        context.getEnvironment().setActiveProfiles("demo");
        context.register(TransactionDemoConfiguration.class);
        context.refresh();
        return context;
    }
}