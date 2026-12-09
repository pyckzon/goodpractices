# Strategy

## Contexto: situación y problema que resuelve
Strategy (estrategia) convierte una regla o algoritmo en algo que se puede intercambiar. Por ejemplo, distintos tipos de cliente pueden usar descuentos distintos, pero todos reciben el mismo precio y devuelven un precio calculado.

La clase que necesita el resultado conoce el contrato de la estrategia, no necesariamente los detalles de cada cálculo.

## Cómo comparar las variantes
- **Jr:** representa un descuento con una función sencilla. Es una forma directa de tratar el algoritmo como valor intercambiable.
- **Senior:** registra varias políticas y selecciona una por tipo de cliente. La lógica de cada descuento queda separada de la selección.
- **Error común:** agrega las reglas `member` y `premium` dentro de `Checkout`. El comentario marca el primer condicional; nuevas políticas seguirían haciendo crecer ese método.

## Cuándo usarlo o evitarlo
- Úsalo si hay políticas que realmente se pueden intercambiar, como métodos de cálculo, tarifas o formas de ordenar.
- Evítalo si solo hay una condición sencilla y estable; crear muchas clases para una variación que no existe puede distraer.
- Mantén la selección cerca del lugar donde se conoce el contexto, pero el cálculo dentro de la estrategia correspondiente.

## Errores comunes
- **Condicionales crecientes:** cada política nueva obliga a modificar el mismo método y puede introducir regresiones en las anteriores.
- **Estrategias duplicadas:** si varias implementaciones hacen exactamente lo mismo, quizá no representan variaciones reales.
- **Selección sin alternativa definida:** decide qué hacer cuando llega un tipo de cliente desconocido, en lugar de depender de una coincidencia accidental.

## Variantes
- **Jr:** [algoritmo como estrategia](../../src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L18) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L18)).
- **Senior:** [políticas seleccionables](../../src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L27) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L27)).
- **Error común:** [condicionales en el checkout](../../src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L40) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L40)).