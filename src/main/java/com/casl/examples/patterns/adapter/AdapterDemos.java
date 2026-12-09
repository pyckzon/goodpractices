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

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            LegacyFahrenheitSensor legacy = new LegacyFahrenheitSensor(77);
            CelsiusSensor adapter = () -> (legacy.readFahrenheit() - 32) * 5 / 9;
            output.println("Adaptación a Celsius: " + adapter.celsius());
        }
    }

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

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            LegacyFahrenheitSensor legacy = new LegacyFahrenheitSensor(77);
            output.println("Error: se expone el contrato antiguo al cliente, sin adaptación = "
                    + legacy.readFahrenheit() + " °F");
        }
    }
}