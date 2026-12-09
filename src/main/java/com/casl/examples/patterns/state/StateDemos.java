package com.casl.examples.patterns.state;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class StateDemos {
    private interface OrderState {
        OrderState pay();

        String name();
    }

    private record Pending() implements OrderState {
        public OrderState pay() {
            return new Paid();
        }

        public String name() {
            return "pendiente";
        }
    }

    private record Paid() implements OrderState {
        public OrderState pay() {
            return this;
        }

        public String name() {
            return "pagado";
        }
    }

    private StateDemos() {
    }

    // Jr: muestra una transición sencilla de pendiente a pagado sin separar aún el estado en otro objeto.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            OrderState state = new Pending();
            output.println("Transición explícita: " + state.pay().name());
        }
    }

    // Senior guarda el estado dentro de Order y delega en él la transición, evitando condiciones dispersas.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Order {
                private OrderState state = new Pending();

                void pay() {
                    state = state.pay();
                }

                String state() {
                    return state.name();
                }
            }
            Order order = new Order();
            order.pay();
            order.pay();
            output.println("Comportamiento encapsulado y repetible: " + order.state());
        }
    }

    // Error común: dos booleanos independientes permiten combinaciones que el dominio prohíbe.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            boolean paid = false;
            boolean cancelled = false;
            paid = true;
            cancelled = true; // Línea del error: el pedido queda pagado y cancelado a la vez.
            output.println("Error: flags permiten estados contradictorios = " + (paid && cancelled));
        }
    }
}