package com.casl.examples.patterns.template;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class TemplateMethodDemos {
    private abstract static class ReportGenerator {
        final String generate() {
            return validate() + "; " + format();
        }

        String validate() {
            return "datos validados";
        }

        abstract String format();
    }

    private TemplateMethodDemos() {
    }

    // Jr: usa el esqueleto común y solo define el formato que cambia entre reportes.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            ReportGenerator csv = new ReportGenerator() {
                String format() {
                    return "reporte CSV";
                }
            };
            output.println(csv.generate());
        }
    }

    // Senior personaliza un hook de validación sin reemplazar el orden protegido por generate().
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class JsonReport extends ReportGenerator {
                @Override
                String format() {
                    return "reporte JSON";
                }

                @Override
                String validate() {
                    return "validación JSON y datos";
                }
            }
            output.println("Esqueleto común con hooks controlados: " + new JsonReport().generate());
        }
    }

    // Error común: ofrecer otro método que salta el paso validate() del algoritmo común.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class UnsafeReport extends ReportGenerator {
                String generateUnsafely() {
                    return format(); // Línea del error: se omite validate() y solo se ejecuta el formato.
                }

                String format() {
                    return "reporte sin validación";
                }
            }
            output.println("Error: la subclase reemplaza el algoritmo y omite pasos comunes = "
                    + new UnsafeReport().generateUnsafely());
        }
    }
}