package com.casl.examples.observability;

import com.casl.catalog.ExampleDemo;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import io.micrometer.core.instrument.observation.DefaultMeterObservationHandler;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;

import java.io.PrintStream;

public final class ObservabilityDemos {
    private record DemoTelemetry(ObservationRegistry registry, InMemoryTelemetryExporter exporter) {
    }

    private ObservabilityDemos() {
    }

    // Jr: una observación registra una operación y permite ver las señales generadas.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            SimpleMeterRegistry meters = new SimpleMeterRegistry();
            try {
                DemoTelemetry telemetry = register(meters);
                observe(telemetry.registry(), "catalog.request", "trace-jr-001", () -> {
                });
                report(output, meters, telemetry.exporter());
            } finally {
                meters.close();
            }
        }
    }

    // Senior agrega una observación hija y reutiliza el mismo ID para relacionarla con la solicitud padre.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            SimpleMeterRegistry meters = new SimpleMeterRegistry();
            try {
                DemoTelemetry telemetry = register(meters);
                ObservationRegistry registry = telemetry.registry();
                observe(registry, "catalog.request", "trace-senior-001", () ->
                        observe(registry, "catalog.repository.read", "trace-senior-001", () -> {
                        }));
                report(output, meters, telemetry.exporter());
            } finally {
                meters.close();
            }
        }
    }

    // Error común: cada salto crea un ID distinto y rompe la relación entre las partes de una misma solicitud.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            SimpleMeterRegistry meters = new SimpleMeterRegistry();
            try {
                DemoTelemetry telemetry = register(meters);
                ObservationRegistry registry = telemetry.registry();
                observe(registry, "catalog.request", "trace-request-001", () -> {
                });
                observe(registry, "catalog.repository.read", "trace-database-999", () -> { // Error: debe conservar trace-request-001 de la línea anterior.
                });
                report(output, meters, telemetry.exporter());
            } finally {
                meters.close();
            }
        }
    }

    private static DemoTelemetry register(MeterRegistry meters) {
        ObservationRegistry registry = ObservationRegistry.create();
        InMemoryTelemetryExporter exporter = new InMemoryTelemetryExporter(meters);
        registry.observationConfig()
                .observationHandler(new DefaultMeterObservationHandler(meters))
                .observationHandler(exporter);
        return new DemoTelemetry(registry, exporter);
    }

    private static void observe(ObservationRegistry registry, String operation, String correlationId, Runnable work) {
        Observation observation = Observation.createNotStarted(operation, registry)
                .highCardinalityKeyValue("correlation.id", correlationId)
                .start();
        try (Observation.Scope ignored = observation.openScope()) {
            work.run();
        } finally {
            observation.stop();
        }
    }

    private static void report(PrintStream output, MeterRegistry meters, InMemoryTelemetryExporter exporter) {
        long meterCount = meters.getMeters().stream()
                .filter(meter -> meter.getId().getName().equals("demo.observations"))
                .count();
        long distinctCorrelationIds = exporter.spans().stream()
                .map(InMemoryTelemetryExporter.SpanEvent::correlationId)
                .distinct()
                .count();
        output.println("Métricas en memoria=" + meterCount
                + ", eventos métricos=" + exporter.metricEvents()
                + ", spans exportados=" + exporter.spans().size()
                + ", correlaciones distintas=" + distinctCorrelationIds);
        exporter.spans().forEach(span -> output.println(span.operation() + " -> " + span.correlationId()));
    }

}