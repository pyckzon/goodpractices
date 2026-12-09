package com.casl.examples.patterns.decorator;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class DecoratorDemos {
    private interface Coffee {
        int cost();
    }

    private record BasicCoffee() implements Coffee {
        public int cost() {
            return 5;
        }
    }

    private static final class Milk implements Coffee {
        private final Coffee coffee;

        private Milk(Coffee coffee) {
            this.coffee = coffee;
        }

        public int cost() {
            return coffee.cost() + 2;
        }
    }

    private DecoratorDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Decorador añade comportamiento: café con leche cuesta " + new Milk(new BasicCoffee()).cost());
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Coffee coffee = new Milk(new Milk(new BasicCoffee()));
            output.println("Decoradores componibles: doble leche cuesta " + coffee.cost());
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Coffee base = new BasicCoffee();
            int cost = base.cost() + 2 + 2;
            output.println("Error: el cliente codifica los extras y pierde la composición = " + cost);
        }
    }
}