package com.casl.examples.caching;

import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.Perspective;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CacheAndHazelcastTest {
    @Test
    void localCacheVariantsShowReuseExpiryAndStaleDataRisk() {
        assertDemoContains("cache", Perspective.JR, "reutiliza el resultado");
        assertDemoContains("cache", Perspective.SENIOR, "expiración explícita");
        assertDemoContains("cache", Perspective.SENIOR, "Capacidad actual: 2");
        assertDemoContains("cache", Perspective.COMMON_MISTAKE, "dato cacheado queda obsoleto");
    }

    @Test
    @Timeout(30)
    void embeddedHazelcastMemberStoresValueAndCloses() {
        String output = runDemo("hazelcast", Perspective.JR);

        assertTrue(output.contains("hola desde Hazelcast"));
        assertTrue(output.contains("Miembro Hazelcast cerrado."));
    }

    private static void assertDemoContains(String conceptId, Perspective perspective, String expected) {
        assertTrue(runDemo(conceptId, perspective).contains(expected));
    }

    private static String runDemo(String conceptId, Perspective perspective) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            ConceptCatalog.defaultCatalog().findById(conceptId).variant(perspective).run(output);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }
}