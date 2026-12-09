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

    // Jr: inicia el perfil de demo y comprueba que JPA puede usar el datasource H2 local.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            try (var context = TransactionDemoConfiguration.openContext()) {
                output.println("Perfil demo y datasource H2 inicializados; filas iniciales="
                        + context.getBean(AccountService.class).count());
            }
        }
    }

    // Senior inspecciona el datasource, el EntityManagerFactory y el perfil activo, no solo el resultado de una consulta.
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

    // Error común: create puede borrar el esquema existente; aquí solo se describe el riesgo y se usa H2 aislado.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Error común: usar create en una base compartida puede borrar tablas; " // Esta salida señala la configuración peligrosa, que no se ejecuta en esta demo.
                    + "esta demo usa H2 aislado y create-drop.");
        }
    }
}