package com.casl.examples.patterns.delegator;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class DelegatorDemos {
    private interface Printer {
        String print(String text);
    }

    private record ConsolePrinter() implements Printer {
        public String print(String text) {
            return "imprime: " + text;
        }
    }

    private DelegatorDemos() {
    }

    // Jr: el servicio reenvía la solicitud al objeto que sabe imprimirla.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class PrintingService implements Printer {
                private final Printer delegate = new ConsolePrinter();

                public String print(String text) {
                    return delegate.print(text);
                }
            }
            output.println("Delegación explícita: " + new PrintingService().print("reporte"));
        }
    }

    // Senior recibe el colaborador y añade auditoría antes de delegar, facilitando sustituciones.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class AuditingPrinter implements Printer {
                private final Printer delegate;

                AuditingPrinter(Printer delegate) {
                    this.delegate = delegate;
                }

                public String print(String text) {
                    return "auditoría registrada; " + delegate.print(text);
                }
            }
            output.println(new AuditingPrinter(new ConsolePrinter()).print("reporte"));
        }
    }

    // Error común: guardar un delegado sin invocarlo deja la responsabilidad sin cumplir.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class BrokenPrinter implements Printer {
                private final Printer delegate = new ConsolePrinter();

                public String print(String text) {
                    return "delegación incompleta: " + text; // Error: retorna sin llamar a delegate.print(text).
                }
            }
            output.println("Error: el objeto delegado nunca se invoca = " + new BrokenPrinter().print("reporte"));
        }
    }
}