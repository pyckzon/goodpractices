package com.casl.examples.patterns.singleton;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class SeniorSingletonDemo implements ExampleDemo {
    private enum Registry {
        INSTANCE
    }

    @Override
    public void run(PrintStream output) {
        output.println("Singleton enum: ambas referencias apuntan a la misma instancia = "
                + (Registry.INSTANCE == Registry.INSTANCE));
    }
}