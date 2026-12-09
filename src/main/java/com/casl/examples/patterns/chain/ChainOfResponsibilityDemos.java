package com.casl.examples.patterns.chain;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class ChainOfResponsibilityDemos {
    private interface Handler {
        String handle(int amount);
    }

    private ChainOfResponsibilityDemos() {
    }

    // Jr: un manejador simple permite ver la decisión de resolver o dejar pasar la solicitud.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Handler chain = amount -> amount <= 10 ? "resuelto por soporte" : "sin respuesta";
            output.println("Cadena de manejadores: " + chain.handle(5));
        }
    }

    // Senior enlaza manejadores: cada nivel resuelve lo que puede y entrega el resto al siguiente.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class LimitHandler implements Handler {
                private final int limit;
                private final Handler next;

                LimitHandler(int limit, Handler next) {
                    this.limit = limit;
                    this.next = next;
                }

                public String handle(int amount) {
                    return amount <= limit ? "resuelto por nivel " + limit : next.handle(amount);
                }
            }
            Handler chain = new LimitHandler(10, new LimitHandler(100, amount -> "escalado"));
            output.println("Propagación hasta el responsable: " + chain.handle(50));
        }
    }

    // Error común: seguir la cadena incluso después de que este manejador ya encontró la respuesta.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class BrokenHandler implements Handler {
                private final Handler next;

                BrokenHandler(Handler next) {
                    this.next = next;
                }

                public String handle(int amount) {
                    String result = amount <= 10 ? "resuelto" : "no resuelto";
                    return result + "; además " + next.handle(amount); // Error: siempre llama a next, incluso si result ya dice "resuelto".
                }
            }
            output.println("Error: sigue propagando incluso después de resolver = "
                    + new BrokenHandler(amount -> "segundo manejador ejecutado").handle(5));
        }
    }
}