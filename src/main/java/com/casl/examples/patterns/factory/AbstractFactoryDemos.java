package com.casl.examples.patterns.factory;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class AbstractFactoryDemos {
    private interface Button {
        String render();
    }

    private interface Checkbox {
        String render();
    }

    private interface WidgetFactory {
        Button button();

        Checkbox checkbox();
    }

    private record WindowsFactory() implements WidgetFactory {
        public Button button() {
            return () -> "Windows button";
        }

        public Checkbox checkbox() {
            return () -> "Windows checkbox";
        }
    }

    private record MacFactory() implements WidgetFactory {
        public Button button() {
            return () -> "Mac button";
        }

        public Checkbox checkbox() {
            return () -> "Mac checkbox";
        }
    }

    private AbstractFactoryDemos() {
    }

    // Jr: una fábrica concreta crea juntos botón y casilla de la misma familia visual.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            WidgetFactory factory = new WindowsFactory();
            output.println(factory.button().render() + " + " + factory.checkbox().render());
        }
    }

    // Senior mantiene el algoritmo del cliente estable al sustituir la fábrica por otra familia completa.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            WidgetFactory factory = "mac".equals("mac") ? new MacFactory() : new WindowsFactory();
            output.println("Familia consistente: " + factory.button().render() + " + " + factory.checkbox().render());
        }
    }

    // Error común: mezclar productos de fábricas distintas puede dejar estilos o contratos incompatibles.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            WidgetFactory factory = new WindowsFactory();
            output.println("Error: mezclar familias rompe la consistencia = "
                    + factory.button().render() + " + " + new MacFactory().checkbox().render()); // Error: combina botón Windows con casilla Mac.
        }
    }
}