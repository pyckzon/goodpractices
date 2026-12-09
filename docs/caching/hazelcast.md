# Hazelcast embebido

Hazelcast proporciona estructuras de datos distribuidas. Esta demo inicia un único miembro dentro de la JVM y restringe su comunicación a loopback; no representa un clúster de producción.

## Cuándo usarlo o evitarlo
- Evalúalo si se requiere coordinación o almacenamiento distribuido y sus garantías encajan con el sistema.
- Evítalo si un mapa local basta o si no se han definido disponibilidad, particiones, serialización y ciclo de vida.

## Errores comunes
- Dejar miembros abiertos y conservar hilos o puertos después de la demo.
- Suponer que usar un `IMap` local elimina consideraciones de consistencia o configuración de clúster.

## Variantes
- **Jr:** [miembro embebido y mapa](../../src/main/java/com/casl/examples/caching/HazelcastDemos.java#L15) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L15)).
- **Senior:** [red local restringida y cierre determinista](../../src/main/java/com/casl/examples/caching/HazelcastDemos.java#L22) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L22)).
- **Error común:** [recurso no cerrado](../../src/main/java/com/casl/examples/caching/HazelcastDemos.java#L29) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L29)).