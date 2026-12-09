package com.casl.examples.observability;

import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.Perspective;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ObservabilityDemosTest {
    @Test
    void seniorVariantExportsCorrelatedSpansAndMetrics() {
        String output = run(Perspective.SENIOR);

        assertTrue(output.contains("eventos métricos=2"));
        assertTrue(output.contains("spans exportados=2"));
        assertTrue(output.contains("correlaciones distintas=1"));
        assertTrue(output.contains("trace-senior-001"));
    }

    @Test
    void commonMistakeLosesCorrelationAcrossOperations() {
        String output = run(Perspective.COMMON_MISTAKE);

        assertTrue(output.contains("correlaciones distintas=2"));
    }

    private static String run(Perspective perspective) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            ConceptCatalog.defaultCatalog().findById("observability").variant(perspective).run(output);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }
}