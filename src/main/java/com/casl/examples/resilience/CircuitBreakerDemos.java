package com.casl.examples.resilience;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class CircuitBreakerDemos {
    private CircuitBreakerDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            int failures = 2;
            int threshold = 2;
            boolean open = failures >= threshold;
            output.println("Circuit breaker simplificado: estado=" + (open ? "OPEN" : "CLOSED"));
        }
    }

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

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            boolean open = true;
            int callsToDependency = 0;
            callsToDependency++;
            output.println("Error: caller ignora OPEN y sigue llamando a dependencia = "
                    + callsToDependency + " (open=" + open + ")");
        }
    }
}