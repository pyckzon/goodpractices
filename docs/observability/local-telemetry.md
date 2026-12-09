# Observabilidad local

Micrometer Observation integra instrumentación con el ecosistema Spring. Esta demo registra observaciones como métricas y spans en un exportador en memoria; no transmite telemetría a un backend.

## Cuándo usarla o evitarla
- Instrumenta operaciones con nombres estables y contexto útil para diagnosticar comportamiento.
- Evita IDs de alta cardinalidad como etiquetas de métricas; se conservan aquí como datos de correlación de span.
- En producción, conecta un exportador compatible con las políticas de privacidad y retención del sistema.

## Errores comunes
- Crear un identificador de correlación nuevo en cada salto y perder la relación entre operaciones.
- Añadir valores únicos por solicitud como etiquetas de métricas y provocar cardinalidad explosiva.
- Dejar registries o exportadores globales que acumulen handlers entre ejecuciones.

## Variantes
- **Jr:** [operación observada y señales en memoria](../../src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L19) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L19)).
- **Senior:** [operaciones anidadas con correlación común](../../src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L34) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L34)).
- **Error común:** [correlaciones incompatibles](../../src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L51) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L51)).