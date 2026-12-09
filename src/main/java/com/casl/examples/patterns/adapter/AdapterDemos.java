package com.casl.examples.patterns.adapter;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class AdapterDemos {
    private interface CelsiusSensor {
        double celsius();
    }

    private record LegacyFahrenheitSensor(double fahrenheit) {
        double readFahrenheit() {
            return fahrenheit;
        }
    }

    private AdapterDemos() {
    }

    // Jr: una función pequeña traduce la medida; el cliente sigue viendo cómo se adapta.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            LegacyFahrenheitSensor legacy = new LegacyFahrenheitSensor(77);
            CelsiusSensor adapter = () -> (legacy.readFahrenheit() - 32) * 5 / 9;
            output.println("Adaptación a Celsius: " + adapter.celsius());
        }
    }

    // Senior encapsula la traducción en un objeto que cumple la interfaz CelsiusSensor.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class SensorAdapter implements CelsiusSensor {
                private final LegacyFahrenheitSensor legacy;

                SensorAdapter(LegacyFahrenheitSensor legacy) {
                    this.legacy = legacy;
                }

                public double celsius() {
                    return (legacy.readFahrenheit() - 32) * 5 / 9;
                }
            }
            output.println("Adaptador aislado detrás de la interfaz destino: "
                    + new SensorAdapter(new LegacyFahrenheitSensor(77)).celsius());
        }
    }

    // Error común: el consumidor recibe la API Fahrenheit original en vez de la interfaz esperada.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            LegacyFahrenheitSensor legacy = new LegacyFahrenheitSensor(77);
            output.println("Error: se expone el contrato antiguo al cliente, sin adaptación = " // Línea del error: el cliente recibe grados Fahrenheit, no Celsius.
                    + legacy.readFahrenheit() + " °F");
        }
    }
}