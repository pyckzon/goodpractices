package com.casl.examples.resilience;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class RetryDemos {
    private RetryDemos() {
    }

    // Jr: limita los intentos y muestra el flujo básico sin pausas entre llamadas.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            for (int attempt = 1; attempt <= 3; attempt++) {
                if (attempt < 3) {
                    output.println("Intento " + attempt + " falló; reintento acotado");
                } else {
                    output.println("Intento " + attempt + " tuvo éxito");
                }
            }
        }
    }

    // Senior mantiene el límite y calcula backoff exponencial para no reintentar de inmediato.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            int maximumAttempts = 3;
            for (int attempt = 1; attempt <= maximumAttempts; attempt++) {
                long backoffMillis = 100L << (attempt - 1);
                if (attempt == 2) {
                    output.println("Intento " + attempt + " tuvo éxito; backoff calculado=" + backoffMillis + "ms");
                    return;
                }
                output.println("Intento " + attempt + " falló; backoff=" + backoffMillis + "ms");
            }
        }
    }

    // Error común: repetir una operación con efecto lateral sin una clave idempotente.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            int balance = 0;
            int attempts = 0;
            while (attempts < 2) {
                attempts++;
                balance += 10; // Línea del error: cada intento vuelve a cobrar aunque el primero ya produjo efecto.
                if (attempts == 1) {
                    output.println("El timeout ocurre después del efecto lateral; el cliente reintenta");
                }
            }
            output.println("Error: operación no idempotente duplicó el efecto, balance=" + balance);
        }
    }
}