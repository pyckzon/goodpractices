package com.casl.examples.patterns.strategy;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.Map;
import java.util.function.IntUnaryOperator;

public final class StrategyDemos {
    private interface Discount {
        int apply(int price);
    }

    private StrategyDemos() {
    }

    // Jr: representa una política con una función sencilla que se puede pasar al cliente.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Discount discount = price -> price - 10;
            output.println("Estrategia de descuento aplicada: " + discount.apply(100));
        }
    }

    // Senior registra varias políticas y selecciona una por tipo sin cambiar el cálculo de cada una.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Map<String, IntUnaryOperator> policies = Map.of(
                    "member", price -> price - 10,
                    "premium", price -> price - 20
            );
            int total = policies.getOrDefault("premium", IntUnaryOperator.identity()).applyAsInt(100);
            output.println("Política seleccionable sin cambiar el cálculo: " + total);
        }
    }

    // Error común: agregar políticas al cliente obliga a modificar este método cada vez.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Checkout {
                int total(int price, String customerType) {
                    if (customerType.equals("member")) { // Línea del error: las reglas de selección y cálculo están acopladas al checkout.
                        return price - 10;
                    }
                    if (customerType.equals("premium")) {
                        return price - 20;
                    }
                    return price;
                }
            }
            output.println("Error: condicionales de políticas dentro del checkout = "
                    + new Checkout().total(100, "member"));
        }
    }
}