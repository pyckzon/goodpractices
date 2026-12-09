package com.casl.examples.patterns.builder;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class BuilderDemos {
    private record Report(String title, String format, boolean compressed) {
    }

    private BuilderDemos() {
    }

    // Jr: crea el registro directamente; resulta claro mientras haya pocos valores y opciones.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Report report = new Report("ventas", "csv", false);
            output.println("Configuración explícita: " + report);
        }
    }

    // Senior usa nombres para las opciones y valida el título obligatorio antes de crear el objeto.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class ReportBuilder {
                private String title;
                private String format = "csv";
                private boolean compressed;

                ReportBuilder title(String title) {
                    this.title = title;
                    return this;
                }

                ReportBuilder format(String format) {
                    this.format = format;
                    return this;
                }

                ReportBuilder compressed(boolean compressed) {
                    this.compressed = compressed;
                    return this;
                }

                Report build() {
                    if (title == null || title.isBlank()) {
                        throw new IllegalStateException("El título es obligatorio");
                    }
                    return new Report(title, format, compressed);
                }
            }
            output.println("Builder validado: " + new ReportBuilder().title("ventas").compressed(true).build());
        }
    }

    // Error común: el constructor posicional permite intercambiar valores del mismo tipo sin detectarlo.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Report report = new Report("csv", "ventas", false); // Error: los campos title y format están invertidos.
            output.println("Error: argumentos posicionales intercambiados = " + report);
        }
    }
}