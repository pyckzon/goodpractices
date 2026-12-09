package com.casl.examples.oop;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class CompositionDemos {
    private CompositionDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Engine {
                String start() {
                    return "motor encendido";
                }
            }
            class Car {
                private final Engine engine = new Engine();

                String start() {
                    return engine.start();
                }
            }
            output.println("Auto compuesto: " + new Car().start());
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            interface Engine {
                String start();
            }
            class ElectricEngine implements Engine {
                public String start() {
                    return "motor eléctrico encendido";
                }
            }
            class Car {
                private final Engine engine;

                Car(Engine engine) {
                    this.engine = engine;
                }

                String start() {
                    return engine.start();
                }
            }
            output.println("Composición con dependencia sustituible: " + new Car(new ElectricEngine()).start());
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Car extends java.util.ArrayList<Object> {
                String start() {
                    return "auto";
                }
            }
            output.println("Herencia sin relación de sustitución: un auto es también una lista = "
                    + (new Car() instanceof java.util.List<?>));
        }
    }
}