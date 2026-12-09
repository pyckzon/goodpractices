# Caché local

Una caché guarda temporalmente resultados para evitar cálculos o lecturas repetidas. La expiración, el tamaño, la invalidación y la consistencia deben elegirse según el origen de datos y el costo de obtenerlo.

## Cuándo usarla o evitarla
- Úsala cuando la lectura repetida sea costosa y se pueda definir la tolerancia a datos antiguos.
- Evítala si la fuente es barata, el dato cambia constantemente o no existe una estrategia de invalidación aceptable.

## Errores comunes
- Mantener entradas obsoletas sin TTL o invalidación.
- Suponer que una caché local coordina procesos distintos.

## Variantes
- **Jr:** [mapa local básico](../../src/main/java/com/casl/examples/caching/CacheDemos.java#L14) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L14)).
- **Senior:** [expiración y límite ilustrados](../../src/main/java/com/casl/examples/caching/CacheDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L24)).
- **Error común:** [dato obsoleto](../../src/main/java/com/casl/examples/caching/CacheDemos.java#L45) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L45)).