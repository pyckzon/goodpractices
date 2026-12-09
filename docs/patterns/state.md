# State

State encapsula el comportamiento asociado al estado actual y sus transiciones, en vez de dispersar condiciones por el objeto.

## Cuándo usarlo o evitarlo
- Úsalo si el comportamiento varía claramente con estados y transiciones del dominio.
- Evítalo si solo hay dos estados simples sin comportamiento distinto.

## Errores comunes
- Mantener múltiples booleanos que permiten combinaciones contradictorias.
- Implementar transiciones sin definir qué ocurre ante una acción no permitida.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L37), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L45), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L66).
- **Jr:** [transición explícita](../../src/main/java/com/casl/examples/patterns/state/StateDemos.java#L37).
- **Senior:** [estado delega el comportamiento](../../src/main/java/com/casl/examples/patterns/state/StateDemos.java#L45).
- **Error común:** [flags contradictorios](../../src/main/java/com/casl/examples/patterns/state/StateDemos.java#L66).