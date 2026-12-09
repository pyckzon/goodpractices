package com.casl.examples.resilience;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class CircuitBreakerDemos {
    private CircuitBreakerDemos() {
    }

    // Jr: una regla sencilla abre el circuito al alcanzar el umbral de fallos.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            int failures = 2;
            int threshold = 2;
            boolean open = failures >= threshold;
            output.println("Circuit breaker simplificado: estado=" + (open ? "OPEN" : "CLOSED"));
        }
    }

    // Senior modela CLOSED, OPEN y HALF_OPEN para probar recuperación antes de permitir todo el tráfico.
    public static final class Senior implements ExampleDemo {
        private enum State {
            CLOSED,
            OPEN,
            HALF_OPEN
        }

        @Override
        public void run(PrintStream output) {
            class Breaker {
                private State state = State.CLOSED;

                void failure() {
                    state = State.OPEN;
                }

                void permitRecoveryProbe() {
                    if (state == State.OPEN) {
                        state = State.HALF_OPEN;
                    }
                }

                void success() {
                    if (state == State.HALF_OPEN) {
                        state = State.CLOSED;
                    }
                }

                State state() {
                    return state;
                }
            }
            Breaker breaker = new Breaker();
            breaker.failure();
            output.println("Tras fallo: " + breaker.state());
            breaker.permitRecoveryProbe();
            output.println("Prueba de recuperación: " + breaker.state());
            breaker.success();
            output.println("Recuperado: " + breaker.state());
        }
    }

    // Error común: mantener OPEN como dato pero no consultarlo antes de llamar a la dependencia.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            boolean open = true;
            int callsToDependency = 0;
            callsToDependency++; // Línea del error: se llama de nuevo aunque el circuito ya está OPEN.
            output.println("Error: caller ignora OPEN y sigue llamando a dependencia = "
                    + callsToDependency + " (open=" + open + ")");
        }
    }
}