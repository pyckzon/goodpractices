package com.casl.examples.patterns.factory;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class FactoryMethodDemos {
    private interface Button {
        String render();
    }

    private record HtmlButton() implements Button {
        public String render() {
            return "HTML button";
        }
    }

    private abstract static class Dialog {
        abstract Button createButton();

        String render() {
            return createButton().render();
        }
    }

    private static final class WebDialog extends Dialog {
        Button createButton() {
            return new HtmlButton();
        }
    }

    private FactoryMethodDemos() {
    }

    // Jr: un creador concreto elige el botón; el método render conserva el flujo común.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Factory Method: " + new WebDialog().render());
        }
    }

    // Senior sustituye el producto creando otro Dialog, sin reescribir render().
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class MobileButton implements Button {
                public String render() {
                    return "mobile button";
                }
            }
            Dialog dialog = new Dialog() {
                Button createButton() {
                    return new MobileButton();
                }
            };
            output.println("Factory Method permite variar el producto sin cambiar el flujo: " + dialog.render());
        }
    }

    // Error común: crear HtmlButton directamente impide variar el producto desde el creador.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class DialogWithoutFactoryMethod {
                String render() {
                    return new HtmlButton().render(); // Línea del error: el flujo estable depende de una clase concreta.
                }
            }
            output.println("Error: el creador queda acoplado a un producto concreto = "
                    + new DialogWithoutFactoryMethod().render());
        }
    }
}