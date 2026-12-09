package com.casl.examples.caching;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public final class CacheDemos {
    private CacheDemos() {
    }

    // Jr: un mapa simple deja visible cómo se guarda y reutiliza un resultado.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Map<String, String> cache = new java.util.HashMap<>();
            Function<String, String> loader = key -> "value-" + key;
            String value = cache.computeIfAbsent("a", loader);
            output.println("Caché local reutiliza el resultado: " + value.equals(cache.computeIfAbsent("a", loader)));
        }
    }

    // Senior amplía el ejemplo Jr con vencimiento y límite para controlar datos viejos y crecimiento.
    public static final class Senior implements ExampleDemo {
        private record Entry(String value, long expiresAt) {
        }

        @Override
        public void run(PrintStream output) {
            Map<String, Entry> cache = new LinkedHashMap<>(16, 0.75f, true);
            long now = 1_000;
            cache.put("a", new Entry("value-a", now + 30));
            String value = cache.get("a").expiresAt() > now ? cache.get("a").value() : null;
            output.println("Entrada vigente con expiración explícita: " + value);

            cache.put("b", new Entry("value-b", now + 30));
            cache.put("c", new Entry("value-c", now + 30));
            if (cache.size() > 2) {
                cache.remove(cache.keySet().iterator().next());
            }
            output.println("Capacidad actual: " + cache.size());
        }
    }

    // Error común: conservar el valor aunque cambie la fuente y no exista invalidación.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Map<String, String> cache = new java.util.HashMap<>();
            cache.put("price", "10");
            String databaseValue = "12"; // Error: cambia el origen, pero el valor "10" sigue en la caché.
            output.println("Error: dato cacheado queda obsoleto tras actualizar origen (cache="
                    + cache.get("price") + ", origen=" + databaseValue + ")");
        }
    }
}