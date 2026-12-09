package com.casl.catalog;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConceptCatalogTest {
    @Test
    void defaultCatalogContainsSingletonWithAllPerspectives() {
        Concept concept = ConceptCatalog.defaultCatalog().findById("singleton");

        assertEquals("Singleton", concept.name());
        assertEquals(3, concept.variants().size());
        for (Perspective perspective : Perspective.values()) {
            concept.variant(perspective);
        }
    }

    @Test
    void catalogRejectsDuplicateIdentifiers() {
        Concept concept = ConceptCatalog.defaultCatalog().concepts().getFirst();

        assertThrows(IllegalArgumentException.class, () -> new ConceptCatalog(java.util.List.of(concept, concept)));
    }

    @Test
    void everyConceptHasDocumentationWithValidVariantLinks() throws IOException {
        Pattern javaLink = Pattern.compile("\\]\\((?!https://)([^)#]+\\.java)#L(\\d+)\\)");

        for (Concept concept : ConceptCatalog.defaultCatalog().concepts()) {
            Path documentation = Path.of(concept.documentationPath());
            assertTrue(Files.isRegularFile(documentation), concept.name() + " no tiene ficha");
            String markdown = Files.readString(documentation);
            int contextSection = markdown.indexOf("## Contexto: situación y problema que resuelve");
            int comparisonSection = markdown.indexOf("## Cómo comparar las variantes");
            int variantsSection = markdown.indexOf("## Variantes");
            assertTrue(contextSection >= 0 && contextSection < comparisonSection
                            && comparisonSection < variantsSection,
                    concept.name() + " debe presentar primero el contexto y luego sus variantes");
            assertTrue(markdown.contains("**Jr:**"), concept.name() + " no documenta Jr");
            assertTrue(markdown.contains("**Senior:**"), concept.name() + " no documenta Senior");
            assertTrue(markdown.contains("**Error común:**"), concept.name() + " no documenta el error común");
            assertEquals(java.util.List.of(Perspective.JR, Perspective.SENIOR, Perspective.COMMON_MISTAKE),
                    concept.variants().stream().map(ExampleVariant::perspective).toList(),
                    concept.name() + " debe ofrecer Jr, Senior y error común en ese orden");

            Matcher matcher = javaLink.matcher(markdown);
            int links = 0;
            while (matcher.find()) {
                Path source = documentation.getParent().resolve(matcher.group(1)).normalize();
                int line = Integer.parseInt(matcher.group(2));
                assertTrue(Files.isRegularFile(source), "Código inexistente: " + source);
                java.util.List<String> sourceLines = Files.readAllLines(source);
                assertTrue(sourceLines.size() >= line, "Ancla fuera del archivo: " + source + "#L" + line);
                assertTrue(sourceLines.get(line - 1).contains("class "), "El enlace no apunta a una variante: "
                        + source + "#L" + line);
                String githubLink = "https://github.com/pyckzon/goodpractices/blob/main/"
                        + source.toString().replace('\\', '/') + "#L" + line;
                assertTrue(markdown.contains(githubLink), "Falta enlace GitHub: " + githubLink);
                links++;
            }
            assertEquals(3, links, concept.name() + " debe enlazar a sus tres variantes");
        }
    }

    @Test
    void readmeProvidesDirectGithubLinksForEveryDocumentedVariant() throws IOException {
        String readme = Files.readString(Path.of("README.md"));
        String githubSourcePrefix = "https://github.com/pyckzon/goodpractices/blob/main/";
        Pattern javaLink = Pattern.compile("\\]\\((?!https://)([^)#]+\\.java)#L(\\d+)\\)");

        for (Concept concept : ConceptCatalog.defaultCatalog().concepts()) {
            Path documentation = Path.of(concept.documentationPath());
            assertTrue(readme.contains("[Ficha](" + concept.documentationPath() + ")"),
                    concept.name() + " no aparece en el índice");
            String markdown = Files.readString(documentation);
            Matcher matcher = javaLink.matcher(markdown);
            int links = 0;
            while (matcher.find()) {
                Path source = documentation.getParent().resolve(matcher.group(1)).normalize();
                String githubLink = githubSourcePrefix + source.toString().replace('\\', '/')
                        + "#L" + matcher.group(2);
                assertTrue(readme.contains(githubLink), concept.name() + " no tiene enlace GitHub: " + githubLink);
                links++;
            }
            assertEquals(3, links, concept.name() + " debe tener enlaces directos para sus tres variantes");
        }
    }
}