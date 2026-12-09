package com.casl.examples.persistence;

import com.casl.catalog.ExampleDemo;
import com.casl.examples.transactions.TransactionDemoConfiguration;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

import java.io.PrintStream;

public final class NPlusOneDemos {
    private NPlusOneDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runQuery(output, false, false);
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runQuery(output, true, false);
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runQuery(output, false, true);
        }
    }

    private static void runQuery(PrintStream output, boolean useFetchJoin, boolean commonMistake) {
        try (var context = TransactionDemoConfiguration.openContext()) {
            AuthorQueryService service = context.getBean(AuthorQueryService.class);
            service.seedDeterministicData();
            SessionFactory sessionFactory = context.getBean(EntityManagerFactory.class)
                    .unwrap(SessionFactory.class);
            Statistics statistics = sessionFactory.getStatistics();
            statistics.clear();

            int bookCount = useFetchJoin ? service.countBooksWithFetchJoin() : service.countBooksNaively();
            long queryCount = statistics.getPrepareStatementCount();
            String description = commonMistake ? "Error común, consulta por autor" :
                    useFetchJoin ? "Fetch join" : "Carga lazy ingenua";
            output.println(description + ": autores=3, libros=" + bookCount + ", sentencias SQL=" + queryCount);
        }
    }
}