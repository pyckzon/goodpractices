package com.casl.examples.observability;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationHandler;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public final class InMemoryTelemetryExporter implements ObservationHandler<Observation.Context> {
    public record SpanEvent(String operation, String correlationId) {
    }

    private final MeterRegistry meterRegistry;
    private final List<SpanEvent> spans = new CopyOnWriteArrayList<>();
    private final AtomicInteger metricEvents = new AtomicInteger();

    public InMemoryTelemetryExporter(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    @Override
    public boolean supportsContext(Observation.Context context) {
        return true;
    }

    @Override
    public void onStop(Observation.Context context) {
        String correlationId = context.getHighCardinalityKeyValues().stream()
                .filter(keyValue -> keyValue.getKey().equals("correlation.id"))
                .map(io.micrometer.common.KeyValue::getValue)
                .findFirst()
                .orElse("missing");
        spans.add(new SpanEvent(context.getName(), correlationId));
        meterRegistry.counter("demo.observations", "operation", context.getName()).increment();
        metricEvents.incrementAndGet();
    }

    public List<SpanEvent> spans() {
        return List.copyOf(spans);
    }

    public int metricEvents() {
        return metricEvents.get();
    }
}