package com.casl.examples.patterns.singleton;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

// Jr: instancia eager sencilla; se crea al cargar la clase aunque nadie la solicite.
public final class JuniorSingletonDemo implements ExampleDemo {
    private static final JuniorSingletonDemo INSTANCE = new JuniorSingletonDemo();

    private JuniorSingletonDemo() {
    }

    public static JuniorSingletonDemo getInstance() {
        return INSTANCE;
    }

    @Override
    public void run(PrintStream output) {
        output.println("Singleton eager: ambas referencias apuntan a la misma instancia = "
                + (getInstance() == getInstance()));
    }
}