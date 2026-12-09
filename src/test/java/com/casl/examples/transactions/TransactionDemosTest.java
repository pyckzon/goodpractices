package com.casl.examples.transactions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionDemosTest {
    @Test
    void transactionalSaveCommitsAndFailureRollsBack() {
        try (var context = TransactionDemoConfiguration.openContext()) {
            AccountService service = context.getBean(AccountService.class);

            service.save(1, "confirmada");
            assertEquals(1, service.count());
            assertThrows(IllegalStateException.class, () -> service.saveThenFail(2, "revertida"));
            assertEquals(1, service.count());
        }
    }

    @Test
    void selfInvocationDoesNotApplyTransactionalProxy() {
        try (var context = TransactionDemoConfiguration.openContext()) {
            AccountService service = context.getBean(AccountService.class);

            assertThrows(RuntimeException.class, () -> service.saveThroughSelfInvocation(3, "sin proxy"));
            assertEquals(0, service.count());
        }
    }
}