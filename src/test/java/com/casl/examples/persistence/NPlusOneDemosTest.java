package com.casl.examples.persistence;

import com.casl.examples.transactions.TransactionDemoConfiguration;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NPlusOneDemosTest {
    @Test
    void lazyCollectionAccessProducesNPlusOneAndFetchJoinUsesOneStatement() {
        try (var context = TransactionDemoConfiguration.openContext()) {
            AuthorQueryService service = context.getBean(AuthorQueryService.class);
            service.seedDeterministicData();
            Statistics statistics = context.getBean(jakarta.persistence.EntityManagerFactory.class)
                    .unwrap(SessionFactory.class)
                    .getStatistics();

            statistics.clear();
            assertEquals(6, service.countBooksNaively());
            assertEquals(4, statistics.getPrepareStatementCount());

            statistics.clear();
            assertEquals(6, service.countBooksWithFetchJoin());
            assertEquals(1, statistics.getPrepareStatementCount());
        }
    }
}