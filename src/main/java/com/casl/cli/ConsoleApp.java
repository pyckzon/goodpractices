package com.casl.cli;

import com.casl.catalog.Concept;
import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.ExampleVariant;
import com.casl.catalog.Perspective;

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
    private final ConsoleRenderer renderer;

    public ConsoleApp(ConceptCatalog catalog, Scanner input, PrintStream output, Path projectRoot) {
        this(catalog, input, output, projectRoot, false);
    }

    public ConsoleApp(ConceptCatalog catalog, Scanner input, PrintStream output, Path projectRoot,
                      boolean colorsEnabled) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.input = Objects.requireNonNull(input, "input");
        this.output = Objects.requireNonNull(output, "output");
        this.projectRoot = Objects.requireNonNull(projectRoot, "projectRoot");
        this.sourceReader = new VariantSourceReader(projectRoot);
        this.renderer = new ConsoleRenderer(colorsEnabled);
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
            output.println("\n" + renderer.heading("=== Categorías de ejemplos Java ==="));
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
            output.printf("\n%s%n", renderer.heading("=== " + category + " ==="));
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
        output.printf("\n%s%n%s%n", renderer.heading(concept.name()), concept.summary());
        showDocumentation(concept);

        while (true) {
            output.println("Variantes:");
            for (int i = 0; i < concept.variants().size(); i++) {
                ExampleVariant variant = concept.variants().get(i);
                String description = variant.perspective() == Perspective.COMMON_MISTAKE
                        ? "Ver el código y después la explicación"
                        : variant.description();
                output.printf("%d. %s — %s%n", i + 1, variant.perspective().label(), description);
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
        output.printf("\n%s%n", renderer.variantHeading(
                "=== Código fuente: " + concept.name() + " — " + variant.perspective().label() + " ===",
                variant.perspective()
        ));
        try {
            output.println(renderer.source(sourceReader.readSource(concept, variant), variant.perspective()));
        } catch (IOException exception) {
            output.println("No fue posible leer el código fuente: " + exception.getMessage());
        }
        output.println("--- Fin del código fuente ---");
        if (variant.perspective() == Perspective.COMMON_MISTAKE) {
            showCommonMistakes(concept);
        }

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
                output.println(renderer.markdown(documentationBeforeMistakes(Files.readString(documentation))));
                output.println("--- Fin de la ficha ---");
            }
        } catch (IOException exception) {
            output.println("No fue posible leer la ficha; consulta la ruta indicada.");
        }
    }

    private void showCommonMistakes(Concept concept) {
        Path documentation = projectRoot.resolve(concept.documentationPath()).normalize();
        try {
            if (Files.isRegularFile(documentation)) {
                String errors = section(Files.readString(documentation), "## Errores comunes");
                if (!errors.isBlank()) {
                    output.println("--- Explicación de errores comunes ---");
                    output.println(renderer.markdown(errors));
                    output.println("--- Fin de la explicación ---");
                }
            }
        } catch (IOException exception) {
            output.println("No fue posible leer la explicación de errores: " + exception.getMessage());
        }
    }

    private String documentationBeforeMistakes(String markdown) {
        String withoutErrors = markdown;
        int errorsStart = markdown.indexOf("## Errores comunes");
        if (errorsStart >= 0) {
            int nextSection = markdown.indexOf("\n## ", errorsStart + "## Errores comunes".length());
            withoutErrors = nextSection < 0
                    ? markdown.substring(0, errorsStart)
                    : markdown.substring(0, errorsStart) + markdown.substring(nextSection + 1);
        }
        return withoutErrors.lines()
                .filter(line -> !line.stripLeading().startsWith("- **Error común:**"))
                .collect(Collectors.joining("\n"));
    }

    private String section(String markdown, String heading) {
        int sectionStart = markdown.indexOf(heading);
        if (sectionStart < 0) {
            return "";
        }
        int contentStart = sectionStart + heading.length();
        int nextSection = markdown.indexOf("\n## ", contentStart);
        return markdown.substring(sectionStart, nextSection < 0 ? markdown.length() : nextSection).strip();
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