package com.casl.examples.persistence;

import com.casl.catalog.ExampleDemo;
import com.casl.examples.transactions.AccountService;
import com.casl.examples.transactions.TransactionDemoConfiguration;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;

import java.io.PrintStream;

public final class JpaConfigurationDemos {
    private JpaConfigurationDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            try (var context = TransactionDemoConfiguration.openContext()) {
                output.println("Perfil demo y datasource H2 inicializados; filas iniciales="
                        + context.getBean(AccountService.class).count());
            }
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            try (var context = TransactionDemoConfiguration.openContext()) {
                HikariDataSource dataSource = context.getBean(HikariDataSource.class);
                EntityManagerFactory entityManagerFactory = context.getBean(EntityManagerFactory.class);
                output.println("Datasource efímero H2=" + dataSource.getJdbcUrl().startsWith("jdbc:h2:mem:")
                        + ", EntityManagerFactory abierta=" + entityManagerFactory.isOpen()
                        + ", perfil=" + context.getEnvironment().getActiveProfiles()[0]);
            }
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Error común: usar create en una base compartida puede borrar tablas; "
                    + "esta demo usa H2 aislado y create-drop.");
        }
    }
}