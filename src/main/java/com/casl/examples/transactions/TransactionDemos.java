package com.casl.examples.transactions;

import com.casl.catalog.ExampleDemo;
import java.io.PrintStream;
import java.util.function.Consumer;

public final class TransactionDemos {
    private TransactionDemos() {
    }

    // Jr: guarda una cuenta en una transacción y observa el commit al finalizar la llamada.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            withService(service -> service.save(1, "cuenta confirmada"), service ->
                    output.println("Commit visible tras cerrar la transacción: " + service.count()));
        }
    }

    // Senior provoca una excepción después de persistir y comprueba que Spring revierte el cambio.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            withService(service -> {
                try {
                    service.saveThenFail(2, "cuenta revertida");
                } catch (IllegalStateException exception) {
                    output.println("Excepción de negocio propagada: " + exception.getMessage());
                }
            }, service -> output.println("Rollback deja filas persistidas = " + service.count()));
        }
    }

    // Error común: la llamada a un método transaccional desde la misma instancia evita el proxy de Spring.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            withService(service -> {
                try {
                    service.saveThroughSelfInvocation(3, "sin proxy"); // Esta llamada alcanza el caso explicado en AccountService, líneas 31-32.
                } catch (RuntimeException exception) {
                    output.println("Error común de self-invocation: " + exception.getClass().getSimpleName());
                }
            }, service -> output.println("Filas guardadas sin transacción = " + service.count()));
        }
    }

    private static void withService(Consumer<AccountService> action, Consumer<AccountService> afterAction) {
        try (var context = TransactionDemoConfiguration.openContext()) {
            AccountService service = context.getBean(AccountService.class);
            action.accept(service);
            afterAction.accept(service);
        }
    }
}