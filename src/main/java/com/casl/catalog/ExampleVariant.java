package com.casl.catalog;

import java.io.PrintStream;
import java.util.Objects;
import java.util.function.Supplier;

public record ExampleVariant(Perspective perspective, String description, Supplier<ExampleDemo> demoFactory) {
    public ExampleVariant {
        Objects.requireNonNull(perspective, "perspective");
        Objects.requireNonNull(description, "description");
        Objects.requireNonNull(demoFactory, "demoFactory");
        if (description.isBlank()) {
            throw new IllegalArgumentException("La descripción de la variante no puede estar vacía");
        }
    }

    public void run(PrintStream output) {
        Objects.requireNonNull(output, "output");
        ExampleDemo demo = Objects.requireNonNull(demoFactory.get(), "La fábrica devolvió una demo nula");
        demo.run(output);
    }
}