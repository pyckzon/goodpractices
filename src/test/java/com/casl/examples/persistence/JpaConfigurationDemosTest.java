package com.casl.examples.persistence;

import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.Perspective;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class JpaConfigurationDemosTest {
    @Test
    void seniorVariantVerifiesLocalJpaConfiguration() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            ConceptCatalog.defaultCatalog().findById("jpa-configuration")
                    .variant(Perspective.SENIOR)
                    .run(output);
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Datasource efímero H2=true"));
        assertTrue(text.contains("EntityManagerFactory abierta=true"));
        assertTrue(text.contains("perfil=demo"));
    }
}