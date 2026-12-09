package com.casl.cli;

import com.casl.catalog.ConceptCatalog;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleAppTest {
    @Test
    void mainMenuShowsCategoriesInsteadOfEveryConcept() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             Scanner input = new Scanner("0\n")) {
            new ConsoleApp(ConceptCatalog.defaultCatalog(), input, output, Path.of(".")).run();
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("POO"));
        assertTrue(text.contains("Caché"));
        assertTrue(text.contains("Patrones de diseño"));
        assertFalse(text.contains("Singleton"));
        assertFalse(text.contains("N+1"));
    }

    @Test
    void navigatesToSingletonDocumentationAndRunsSelectedVariant() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             Scanner input = new Scanner("4\n1\n1\n1\n0\n0\n0\n")) {
            new ConsoleApp(ConceptCatalog.defaultCatalog(), input, output, Path.of(".")).run();
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("docs/patterns/singleton.md"));
        assertTrue(text.contains("Singleton eager"));
        assertTrue(text.contains("Cuándo usarlo o evitarlo"));
        assertTrue(text.contains("public final class JuniorSingletonDemo"));
        assertTrue(text.contains("private static final JuniorSingletonDemo INSTANCE"));
    }

    @Test
    void colorsDocumentationHeadingsAndJavaCommentsByMeaningAndPerspective() {
        ConsoleRenderer renderer = new ConsoleRenderer(true);

        String markdown = renderer.markdown("# Singleton\n\n## Qué significa\nExplicación sencilla.");
        assertTrue(markdown.contains("\u001B[1m\u001B[36m# Singleton\u001B[0m"));
        assertTrue(markdown.contains("\u001B[1m\u001B[34m## Qué significa\u001B[0m"));
        assertTrue(markdown.contains("Explicación sencilla."));

        String source = renderer.source("""
                class Junior {
                    // Jr: solución clara y fácil de seguir.
                    String url = "https://example.test/a//b";
                }
                class Senior {
                    // Senior separa responsabilidades.
                    void run() {}
                }
                class CommonMistake {
                    int balance; // Error: este campo permite valores inválidos.
                }
                """, com.casl.catalog.Perspective.JR);
        assertTrue(source.contains("\u001B[36mclass Junior {"));
        assertTrue(source.contains("\u001B[32m// Jr: solución clara y fácil de seguir.\u001B[0m"));
        assertTrue(source.contains("\u001B[34mclass Senior {"));
        assertTrue(source.contains("\u001B[32m// Senior separa responsabilidades.\u001B[0m"));
        assertTrue(source.contains("\u001B[33mclass CommonMistake {"));
        assertTrue(source.contains("\u001B[31m// Error: este campo permite valores inválidos.\u001B[0m"));
        assertTrue(source.contains("https://example.test/a//b"));
        assertFalse(source.contains("\u001B[32m/b\u001B[0m"));
    }

    @Test
    void cliDisplaysColoredDocumentationAndSelectedSource() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             Scanner input = new Scanner("4\n1\n1\n0\n0\n0\n")) {
            new ConsoleApp(ConceptCatalog.defaultCatalog(), input, output, Path.of("."), true).run();
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("\u001B[1m\u001B[36m# Singleton\u001B[0m"));
        assertTrue(text.contains("\u001B[1m\u001B[36m=== Código fuente: Singleton — Jr ===\u001B[0m"));
        assertTrue(text.contains("\u001B[36mpublic final class JuniorSingletonDemo"));
    }

    @Test
    void showsContextThenJrAndSeniorCodeBeforeCommonMistakeExplanation() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             Scanner input = new Scanner("4\n1\n1\n0\n2\n0\n3\n0\n0\n0\n0\n")) {
            new ConsoleApp(ConceptCatalog.defaultCatalog(), input, output, Path.of(".")).run();
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        int context = text.indexOf("## Contexto: situación y problema que resuelve");
        int juniorCode = text.indexOf("=== Código fuente: Singleton — Jr ===");
        int seniorCode = text.indexOf("=== Código fuente: Singleton — Senior ===");
        int commonMistakeCode = text.indexOf("=== Código fuente: Singleton — Error común ===");
        int commonMistakes = text.lastIndexOf("## Errores comunes");

        assertTrue(context >= 0 && context < juniorCode);
        assertTrue(juniorCode < seniorCode && seniorCode < commonMistakeCode);
        assertTrue(commonMistakeCode < commonMistakes);
        assertFalse(text.substring(0, juniorCode).contains("## Errores comunes"));
        assertFalse(text.substring(0, commonMistakeCode).contains("crea una instancia nueva en cada llamada"));
        assertTrue(text.substring(commonMistakes).contains("Crear una instancia por llamada"));
    }

    @Test
    void rendererLeavesMarkdownAndSourceUnchangedWhenColorsAreDisabled() {
        ConsoleRenderer renderer = new ConsoleRenderer(false);
        String markdown = "# Título\nTexto";
        String source = "// comentario\nclass Example {}";

        assertTrue(renderer.markdown(markdown).equals(markdown));
        assertTrue(renderer.source(source, com.casl.catalog.Perspective.SENIOR).equals(source));
    }

    @Test
    void navigatesBackFromSourceToVariantConceptAndCategory() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             Scanner input = new Scanner("4\n1\n1\n0\n0\n0\n")) {
            new ConsoleApp(ConceptCatalog.defaultCatalog(), input, output, Path.of(".")).run();
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("0. Volver a variantes"));
        assertTrue(text.contains("0. Volver a categoría"));
        assertTrue(text.contains("0. Volver a categorías"));
        assertTrue(text.contains("Hasta luego."));
    }

    @Test
    void everyCatalogVariantHasReadableSourceCode() throws Exception {
        VariantSourceReader sourceReader = new VariantSourceReader(Path.of("."));
        ConsoleRenderer renderer = new ConsoleRenderer(true);

        for (var concept : ConceptCatalog.defaultCatalog().concepts()) {
            for (var variant : concept.variants()) {
                String source = sourceReader.readSource(concept, variant);
                assertTrue(source.contains("class "), concept.name() + " / " + variant.perspective());
                assertTrue(renderer.source(source, variant.perspective()).contains("\u001B["),
                        concept.name() + " / " + variant.perspective() + " no se resaltó");
            }
        }
    }

    @Test
    void invalidSelectionDoesNotTerminateTheCli() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             Scanner input = new Scanner("999\n0\n")) {
            new ConsoleApp(ConceptCatalog.defaultCatalog(), input, output, Path.of(".")).run();
        }

        assertTrue(bytes.toString(StandardCharsets.UTF_8).contains("Selección inválida"));
    }
}