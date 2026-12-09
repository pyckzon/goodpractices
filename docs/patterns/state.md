# State

## Contexto: situación y problema que resuelve
State (estado) representa las distintas situaciones en que puede estar un objeto y qué acciones son válidas en cada una. Una orden, por ejemplo, puede estar pendiente o pagada; pagar una orden pendiente cambia su estado, mientras que pagarla otra vez no debería crear una transición nueva.

El patrón permite mover reglas de cada estado a objetos separados en vez de acumular muchos `if` dentro del objeto principal.

## Cómo comparar las variantes
- **Jr:** muestra una transición sencilla de `Pending` a `Paid`. Es suficiente para visualizar la regla, aunque el estado todavía se usa directamente.
- **Senior:** `Order` conserva el estado actual y le delega la transición. Llamar a `pay()` dos veces no vuelve a crear otro estado pagado.
- **Error común:** usa dos booleanos independientes. La línea comentada deja ambos en `true`, combinación que el dominio considera contradictoria.

## Cuándo usarlo o evitarlo
- Úsalo cuando el comportamiento de un objeto cambie claramente según su estado y haya transiciones que conviene hacer explícitas.
- Evítalo para dos valores simples que no cambian las reglas del objeto; un `enum` o una condición pequeña podría ser más claro.
- Define qué ocurre si alguien intenta una acción no permitida, como cancelar una orden ya enviada.

## Errores comunes
- **Varios booleanos independientes:** con `paid` y `cancelled` se pueden representar combinaciones imposibles.
- **Transiciones sin reglas:** si todo estado acepta cualquier acción, el patrón no está protegiendo el dominio.
- **Crear una clase por estado sin beneficio:** la cantidad de clases debe responder a diferencias de comportamiento, no solo al nombre del estado.

## Variantes
- **Jr:** [transición explícita](../../src/main/java/com/casl/examples/patterns/state/StateDemos.java#L38) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L38)).
- **Senior:** [estado delega el comportamiento](../../src/main/java/com/casl/examples/patterns/state/StateDemos.java#L47) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L47)).
- **Error común:** [flags contradictorios](../../src/main/java/com/casl/examples/patterns/state/StateDemos.java#L69) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L69)).