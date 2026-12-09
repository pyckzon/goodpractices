# Factory Method

Factory Method define un método de creación que las subclases implementan para que un algoritmo utilice productos variables sin conocer sus clases concretas.

## Cuándo usarlo o evitarlo
- Úsalo si la extensión mediante creadores sustituibles forma parte del diseño.
- Evítalo si una fábrica simple resuelve la selección sin requerir una jerarquía adicional.

## Errores comunes
- Instanciar el producto concreto desde el flujo estable del creador.
- Añadir subclases de fábrica sin variaciones reales de producto.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L35), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L42), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L59).
- **Jr:** [creador concreto y método de fábrica](../../src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L35).
- **Senior:** [flujo estable con productos intercambiables](../../src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L42).
- **Error común:** [creador acoplado a clase concreta](../../src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L59).