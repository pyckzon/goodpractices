package com.casl.examples.resilience;

import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.Perspective;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ResilienceDemosTest {
    @Test
    void retryExamplesBoundAttemptsAndExposeDuplicateSideEffectRisk() {
        assertTrue(run("retry", Perspective.JR).contains("Intento 3 tuvo éxito"));
        assertTrue(run("retry", Perspective.SENIOR).contains("backoff=100ms"));
        assertTrue(run("retry", Perspective.COMMON_MISTAKE).contains("balance=20"));
    }

    @Test
    void circuitBreakerSeniorVariantShowsRecoveryTransitions() {
        String output = run("circuit-breaker", Perspective.SENIOR);

        assertTrue(output.contains("OPEN"));
        assertTrue(output.contains("HALF_OPEN"));
        assertTrue(output.contains("CLOSED"));
    }

    private static String run(String conceptId, Perspective perspective) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            ConceptCatalog.defaultCatalog().findById(conceptId).variant(perspective).run(output);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }
}