# Strategy

Strategy encapsula algoritmos que comparten un contrato para poder seleccionarlos o sustituirlos sin llenar el cliente de condicionales.

## Cuándo usarlo o evitarlo
- Úsalo cuando existan políticas intercambiables y la variación sea una parte real del dominio.
- Evítalo si una condición sencilla y estable es más clara que varias clases o estrategias.

## Errores comunes
- Dejar la selección de políticas y toda la lógica dentro del cliente.
- Crear estrategias que solo duplican el mismo algoritmo.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L17), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L25), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L37).
- **Jr:** [algoritmo como estrategia](../../src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L17).
- **Senior:** [políticas seleccionables](../../src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L25).
- **Error común:** [condicionales en el checkout](../../src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L37).