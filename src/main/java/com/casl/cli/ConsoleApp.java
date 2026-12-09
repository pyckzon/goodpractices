package com.casl.cli;

import com.casl.catalog.Concept;
import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.ExampleVariant;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

public final class ConsoleApp {
    private final ConceptCatalog catalog;
    private final Scanner input;
    private final PrintStream output;
    private final Path projectRoot;
    private final VariantSourceReader sourceReader;

    public ConsoleApp(ConceptCatalog catalog, Scanner input, PrintStream output, Path projectRoot) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.input = Objects.requireNonNull(input, "input");
        this.output = Objects.requireNonNull(output, "output");
        this.projectRoot = Objects.requireNonNull(projectRoot, "projectRoot");
        this.sourceReader = new VariantSourceReader(projectRoot);
    }

    public void run() {
        Map<String, List<Concept>> conceptsByCategory = catalog.concepts().stream()
                .collect(Collectors.groupingBy(
                        Concept::category,
                        () -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER),
                        Collectors.toList()
                ));
        List<String> categories = List.copyOf(conceptsByCategory.keySet());

        while (true) {
            output.println("\n=== Categorías de ejemplos Java ===");
            for (int i = 0; i < categories.size(); i++) {
                String category = categories.get(i);
                int conceptCount = conceptsByCategory.get(category).size();
                String conceptLabel = conceptCount == 1 ? "concepto" : "conceptos";
                output.printf("%d. %s (%d %s)%n", i + 1, category, conceptCount, conceptLabel);
            }
            output.println("0. Salir");

            Integer selection = readSelection("Selecciona una categoría: ", categories.size());
            if (selection == null || selection == 0) {
                output.println("Hasta luego.");
                return;
            }
            if (!isValidSelection(selection, categories.size())) {
                output.println("Selección inválida. Inténtalo de nuevo.");
                continue;
            }
            String category = categories.get(selection - 1);
            browseCategory(category, conceptsByCategory.get(category));
        }
    }

    private void browseCategory(String category, List<Concept> concepts) {
        while (true) {
            output.printf("\n=== %s ===%n", category);
            for (int i = 0; i < concepts.size(); i++) {
                output.printf("%d. %s%n", i + 1, concepts.get(i).name());
            }
            output.println("0. Volver a categorías");

            Integer selection = readSelection("Selecciona un concepto: ", concepts.size());
            if (selection == null || selection == 0) {
                return;
            }
            if (!isValidSelection(selection, concepts.size())) {
                output.println("Selección inválida. Inténtalo de nuevo.");
                continue;
            }
            browse(concepts.get(selection - 1));
        }
    }

    private void browse(Concept concept) {
        output.printf("\n%s%n%s%n", concept.name(), concept.summary());
        showDocumentation(concept);

        while (true) {
            output.println("Variantes:");
            for (int i = 0; i < concept.variants().size(); i++) {
                ExampleVariant variant = concept.variants().get(i);
                output.printf("%d. %s — %s%n", i + 1, variant.perspective().label(), variant.description());
            }
            output.println("0. Volver a categoría");

            Integer selection = readSelection("Selecciona una variante: ", concept.variants().size());
            if (selection == null || selection == 0) {
                return;
            }
            if (!isValidSelection(selection, concept.variants().size())) {
                output.println("Selección inválida. Inténtalo de nuevo.");
                continue;
            }
            browseVariant(concept, concept.variants().get(selection - 1));
        }
    }

    private void browseVariant(Concept concept, ExampleVariant variant) {
        output.printf("\n=== Código fuente: %s — %s ===%n", concept.name(), variant.perspective().label());
        try {
            output.println(sourceReader.readSource(concept, variant));
        } catch (IOException exception) {
            output.println("No fue posible leer el código fuente: " + exception.getMessage());
        }
        output.println("--- Fin del código fuente ---");

        while (true) {
            output.println("1. Ejecutar demo");
            output.println("0. Volver a variantes");
            Integer selection = readSelection("Selecciona una opción: ", 1);
            if (selection == null || selection == 0) {
                return;
            }
            if (!isValidSelection(selection, 1)) {
                output.println("Selección inválida. Inténtalo de nuevo.");
                continue;
            }
            output.println("\n--- Ejecución de la variante ---");
            variant.run(output);
        }
    }

    private void showDocumentation(Concept concept) {
        output.println("Ficha: " + concept.documentationPath());
        Path documentation = projectRoot.resolve(concept.documentationPath()).normalize();
        try {
            if (Files.isRegularFile(documentation)) {
                output.println("--- Contenido de la ficha ---");
                output.println(Files.readString(documentation));
                output.println("--- Fin de la ficha ---");
            }
        } catch (IOException exception) {
            output.println("No fue posible leer la ficha; consulta la ruta indicada.");
        }
    }

    private Integer readSelection(String prompt, int maximum) {
        output.print(prompt);
        if (!input.hasNextLine()) {
            return null;
        }
        String value = input.nextLine().trim();
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            return -1;
        }
    }

    private boolean isValidSelection(int selection, int maximum) {
        return selection > 0 && selection <= maximum;
    }
}