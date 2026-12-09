# Delegator

La delegación transfiere una operación a otro objeto que realiza el trabajo. Se presenta aquí como técnica/patrón de diseño, no como un patrón GoF clásico.

## Cuándo usarla o evitarla
- Úsala para separar responsabilidades, reutilizar comportamiento o envolver una colaboración.
- Evita capas de delegación que no añaden claridad ni comportamiento propio.

## Errores comunes
- Mantener una referencia al delegado pero no invocarla.
- Confundir delegación con herencia o esconder el flujo de llamadas.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L21), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L35), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L53).
- **Jr:** [delegación explícita](../../src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L21).
- **Senior:** [delegación con auditoría](../../src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L35).
- **Error común:** [delegado no invocado](../../src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L53).