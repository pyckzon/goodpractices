package com.casl.examples.patterns.singleton;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class CommonMistakeSingletonDemo implements ExampleDemo {
    private static final class Registry {
        private Registry() {
        }

        private static Registry getInstance() {
            return new Registry();
        }
    }

    @Override
    public void run(PrintStream output) {
        output.println("Implementación incorrecta: getInstance crea una instancia nueva = "
                + (Registry.getInstance() != Registry.getInstance()));
    }
}