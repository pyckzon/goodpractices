package com.casl.examples.patterns.singleton;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

// Error común: el nombre getInstance no garantiza unicidad si se crea un objeto nuevo en cada llamada.
public final class CommonMistakeSingletonDemo implements ExampleDemo {
    private static final class Registry {
        private Registry() {
        }

        private static Registry getInstance() {
            return new Registry(); // Línea del error: cada llamada construye una instancia distinta.
        }
    }

    @Override
    public void run(PrintStream output) {
        output.println("Implementación incorrecta: getInstance crea una instancia nueva = "
                + (Registry.getInstance() != Registry.getInstance()));
    }
}