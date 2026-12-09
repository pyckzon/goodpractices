package com.casl.examples.patterns.prototype;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public final class PrototypeDemos {
    private static final class Profile {
        private final String name;
        private final List<String> roles;

        Profile(String name, List<String> roles) {
            this.name = name;
            this.roles = roles;
        }
    }

    private PrototypeDemos() {
    }

    // Jr: copia los campos, pero conserva la referencia a roles para mostrar una copia superficial.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Profile original = new Profile("Ana", new ArrayList<>(List.of("reader")));
            Profile copy = new Profile(original.name, original.roles);
            copy.roles.add("editor");
            output.println("Copia superficial comparte lista: " + original.roles);
        }
    }

    // Senior crea una lista nueva; como sus elementos son String inmutables, basta una copia de la lista.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Profile original = new Profile("Ana", new ArrayList<>(List.of("reader")));
            Profile copy = new Profile(original.name, new ArrayList<>(original.roles));
            copy.roles.add("editor");
            output.println("Copia independiente: original=" + original.roles + ", copia=" + copy.roles);
        }
    }

    // Error común: asignar el prototipo a otra variable no crea una instancia nueva.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Profile original = new Profile("Ana", new ArrayList<>(List.of("reader")));
            Profile copy = original; // Línea del error: copy y original apuntan al mismo objeto.
            copy.roles.add("editor");
            output.println("Error: el supuesto prototipo es el mismo objeto = " + (copy == original));
        }
    }
}