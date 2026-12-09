# Abstract Factory

Abstract Factory proporciona una interfaz para crear familias de productos relacionados y ayuda a mantenerlos compatibles entre sí.

## Cuándo usarla o evitarla
- Úsala si el cliente debe variar familias enteras de productos coherentes.
- Evítala si solo existe un producto variable o si las familias cambian con tanta frecuencia que la abstracción se vuelve rígida.

## Errores comunes
- Mezclar productos de familias incompatibles.
- Confundir la fábrica de familias con un único método de creación.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L45), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L53), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L61).
- **Jr:** [fábrica concreta de familia](../../src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L45).
- **Senior:** [productos de una familia consistente](../../src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L53).
- **Error común:** [mezcla de familias](../../src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L61).