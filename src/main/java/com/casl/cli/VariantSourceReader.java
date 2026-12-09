package com.casl.cli;

import com.casl.catalog.Concept;
import com.casl.catalog.ExampleVariant;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class VariantSourceReader {
    private static final Pattern VARIANT_LINK = Pattern.compile(
            "\\*\\*([^*]+):\\*\\*\\s*\\[[^]]+\\]\\(([^)#]+\\.java)(?:#L\\d+)?\\)"
    );

    private final Path projectRoot;

    public VariantSourceReader(Path projectRoot) {
        this.projectRoot = Objects.requireNonNull(projectRoot, "projectRoot").toAbsolutePath().normalize();
    }

    public String readSource(Concept concept, ExampleVariant variant) throws IOException {
        Objects.requireNonNull(concept, "concept");
        Objects.requireNonNull(variant, "variant");

        Path documentation = projectRoot.resolve(concept.documentationPath()).normalize();
        if (!documentation.startsWith(projectRoot) || !Files.isRegularFile(documentation)) {
            throw new IOException("No se encontró la ficha del concepto: " + concept.documentationPath());
        }

        for (String line : Files.readAllLines(documentation)) {
            Matcher matcher = VARIANT_LINK.matcher(line);
            if (matcher.find() && matcher.group(1).equals(variant.perspective().label())) {
                Path source = documentation.getParent().resolve(matcher.group(2)).normalize();
                if (!source.startsWith(projectRoot) || !Files.isRegularFile(source)) {
                    throw new IOException("No se encontró el archivo fuente de " + variant.perspective().label());
                }
                return Files.readString(source);
            }
        }

        throw new IOException("La ficha no enlaza el código de " + variant.perspective().label());
    }
}