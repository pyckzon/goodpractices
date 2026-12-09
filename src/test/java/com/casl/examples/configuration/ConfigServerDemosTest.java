package com.casl.examples.configuration;

import com.casl.catalog.ConceptCatalog;
import com.casl.catalog.Perspective;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigServerDemosTest {
    @Test
    @Timeout(30)
    void nativeServerExposesExpectedLocalConfiguration() throws Exception {
        try (ConfigurableApplicationContext server = ConfigServerRuntime.startServer()) {
            int port = server.getEnvironment().getProperty("local.server.port", Integer.class, -1);
            HttpRequest request = HttpRequest.newBuilder(URI.create(
                    "http://127.0.0.1:" + port + "/catalog-client/demo"
            )).GET().build();
            HttpResponse<String> response = HttpClient.newHttpClient().send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            assertEquals(200, response.statusCode());
            assertTrue(response.body().contains("config-server-local-value"), response.body());
        }
    }

    @Test
    @Timeout(60)
    void localClientLoadsPropertyFromServerAndUsesEphemeralPort() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            ConceptCatalog.defaultCatalog().findById("config-server")
                    .variant(Perspective.SENIOR)
                    .run(output);
        }

        String text = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Propiedad remota cargada: config-server-local-value"));
        assertTrue(text.contains("Config Server local en puerto efímero"));
    }
}