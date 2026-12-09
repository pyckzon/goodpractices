# Decorator

Decorator envuelve un componente con la misma interfaz para añadir comportamiento o responsabilidades de manera componible.

## Cuándo usarlo o evitarlo
- Úsalo cuando combinaciones de responsabilidades deban seleccionarse en tiempo de ejecución.
- Evítalo si la cadena de wrappers se vuelve difícil de inspeccionar o cambia el contrato inesperadamente.

## Errores comunes
- Codificar cada combinación en el cliente en vez de componer decoradores.
- Añadir decoradores que no respetan el contrato del componente envuelto.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L33), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L40), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L48).
- **Jr:** [decorador de leche](../../src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L33).
- **Senior:** [composición de decoradores](../../src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L40).
- **Error común:** [extras implementados en el cliente](../../src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L48).