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
        assertTrue(text.contains("Cuándo usarlo y cuándo evitarlo"));
        assertTrue(text.contains("public final class JuniorSingletonDemo"));
        assertTrue(text.contains("private static final JuniorSingletonDemo INSTANCE"));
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

        for (var concept : ConceptCatalog.defaultCatalog().concepts()) {
            for (var variant : concept.variants()) {
                String source = sourceReader.readSource(concept, variant);
                assertTrue(source.contains("class "), concept.name() + " / " + variant.perspective());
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