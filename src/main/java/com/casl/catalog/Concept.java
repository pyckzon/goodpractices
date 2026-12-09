package com.casl.catalog;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public record Concept(
        String id,
        String name,
        String category,
        String summary,
        String documentationPath,
        List<ExampleVariant> variants
) {
    public Concept {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(summary, "summary");
        Objects.requireNonNull(documentationPath, "documentationPath");
        Objects.requireNonNull(variants, "variants");
        if (id.isBlank() || name.isBlank() || category.isBlank() || summary.isBlank() || documentationPath.isBlank()) {
            throw new IllegalArgumentException("Los metadatos del concepto no pueden estar vacíos");
        }

        variants = List.copyOf(variants);
        Set<Perspective> perspectives = EnumSet.noneOf(Perspective.class);
        for (ExampleVariant variant : variants) {
            Objects.requireNonNull(variant, "variant");
            if (!perspectives.add(variant.perspective())) {
                throw new IllegalArgumentException("Perspectiva duplicada en " + id + ": " + variant.perspective());
            }
        }
        if (!perspectives.equals(EnumSet.allOf(Perspective.class))) {
            throw new IllegalArgumentException("Cada concepto debe definir las perspectivas Jr, Senior y Error común");
        }
    }

    public ExampleVariant variant(Perspective perspective) {
        return variants.stream()
                .filter(variant -> variant.perspective() == perspective)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Perspectiva no registrada: " + perspective));
    }
}