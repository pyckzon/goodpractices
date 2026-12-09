# Prototype

Prototype crea una instancia nueva copiando un objeto existente; la profundidad de la copia debe responder a la mutabilidad y al modelo del dominio.

## Cuándo usarlo o evitarlo
- Úsalo cuando construir desde cero sea costoso o existan configuraciones iniciales reutilizables.
- Evítalo si las copias hacen ambiguo quién posee los objetos mutables o requieren clonación compleja.

## Errores comunes
- Copiar solo la referencia a colecciones mutables y crear aliasing inesperado.
- Devolver el mismo objeto y llamarlo copia.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L23), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L33), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L43).
- **Jr:** [copia superficial](../../src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L23).
- **Senior:** [copia independiente de lista mutable](../../src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L33).
- **Error común:** [misma referencia](../../src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L43).