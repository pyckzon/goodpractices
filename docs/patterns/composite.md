# Composite

Composite organiza objetos en árboles y permite tratar hojas y grupos mediante una abstracción común.

## Cuándo usarlo o evitarlo
- Úsalo cuando la jerarquía y las operaciones recursivas sean parte del dominio.
- Evítalo si no hay estructura de árbol o si grupos y hojas tienen contratos incompatibles.

## Errores comunes
- Hacer que cada consumidor pregunte por tipos concretos para recorrer el árbol.
- Permitir ciclos o referencias inválidas cuando el dominio requiere una estructura acíclica.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L32), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L42), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L55).
- **Jr:** [hojas y grupos uniformes](../../src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L32).
- **Senior:** [composición recursiva](../../src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L42).
- **Error común:** [condicional por tipo concreto](../../src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L55).