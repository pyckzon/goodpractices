# Fábrica simple

Una fábrica simple concentra la selección y creación de una implementación. Es un idioma de programación útil, no un patrón GoF formal.

## Cuándo usarla o evitarla
- Úsala cuando varios clientes necesiten la misma lógica de creación o la selección de producto deba centralizarse.
- Evítala si solo añade una capa para una única creación trivial.

## Errores comunes
- Devolver `null` ante un tipo desconocido y dejar que el fallo aparezca mucho después.
- Confundirla con Factory Method o Abstract Factory, que resuelven problemas distintos.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L29), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L38), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L50).
- **Jr:** [selección simple](../../src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L29).
- **Senior:** [registro de creadores](../../src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L38).
- **Error común:** [tipo desconocido sin manejo](../../src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L50).