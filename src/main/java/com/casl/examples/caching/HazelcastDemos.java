package com.casl.examples.caching;

import com.casl.catalog.ExampleDemo;
import com.hazelcast.config.Config;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;

import java.io.PrintStream;
import java.util.UUID;

public final class HazelcastDemos {
    private HazelcastDemos() {
    }

    // Jr: crea un miembro embebido con la configuración local segura y usa un mapa distribuido.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runLocalMember(output, "miembro embebido", false);
        }
    }

    // Senior verifica explícitamente la configuración loopback que también se aplica de forma segura en Jr.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            runLocalMember(output, "miembro loopback con descubrimiento externo deshabilitado", true);
        }
    }

    // Error común: olvidar el cierre del miembro; aquí no se filtran recursos para mantener segura la demo.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Error común: no cerrar el miembro deja hilos y sockets activos; esta demo siempre lo cierra."); // El error sería omitir finally y member.shutdown() dentro del helper.
        }
    }

    private static void runLocalMember(PrintStream output, String description, boolean verifyLoopback) {
        Config config = new Config();
        config.setClusterName("didactic-" + UUID.randomUUID());
        config.setProperty("hazelcast.phone.home.enabled", "false");
        config.getNetworkConfig().setPort(0).setPortAutoIncrement(false);
        config.getNetworkConfig().getInterfaces().setEnabled(true).addInterface("127.0.0.1");
        config.getNetworkConfig().getJoin().getAutoDetectionConfig().setEnabled(false);
        config.getNetworkConfig().getJoin().getMulticastConfig().setEnabled(false);
        config.getNetworkConfig().getJoin().getTcpIpConfig().setEnabled(false);
        if (verifyLoopback && !config.getNetworkConfig().getInterfaces().getInterfaces().contains("127.0.0.1")) {
            throw new IllegalStateException("El miembro debe limitarse a loopback");
        }

        HazelcastInstance member = Hazelcast.newHazelcastInstance(config);
        try {
            var map = member.<String, String>getMap("demo-values");
            map.put("saludo", "hola desde Hazelcast");
            output.println(description + ": " + map.get("saludo"));
        } finally {
            member.shutdown();
            output.println("Miembro Hazelcast cerrado.");
        }
    }
}