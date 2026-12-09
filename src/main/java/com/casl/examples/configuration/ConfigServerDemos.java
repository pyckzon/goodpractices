package com.casl.examples.configuration;

import com.casl.catalog.ExampleDemo;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.PrintStream;

public final class ConfigServerDemos {
    private ConfigServerDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runClient(output, false);
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runClient(output, true);
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Error común: sin spring.config.import el cliente no consulta el Config Server "
                    + "y conserva solo su configuración local.");
        }
    }

    private static void runClient(PrintStream output, boolean verifyLoopbackPort) {
        try (ConfigurableApplicationContext server = ConfigServerRuntime.startServer()) {
            int port = server.getEnvironment().getProperty("local.server.port", Integer.class, -1);
            if (port < 1) {
                throw new IllegalStateException("El servidor local no asignó un puerto efímero");
            }
            try (ConfigurableApplicationContext client = ConfigServerRuntime.startClient(port)) {
                String value = client.getEnvironment().getRequiredProperty("demo.remote-value");
                if (verifyLoopbackPort && !server.getEnvironment().getProperty("server.address", "")
                        .equals("127.0.0.1")) {
                    throw new IllegalStateException("El Config Server debe enlazarse a loopback");
                }
                output.println("Propiedad remota cargada: " + value);
                if (verifyLoopbackPort) {
                    output.println("Config Server local en puerto efímero " + port + "; cliente cerrado al terminar.");
                }
            }
        }
    }
}