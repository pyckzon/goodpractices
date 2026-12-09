# Circuit breaker

Un circuit breaker detiene llamadas a una dependencia que falla repetidamente, permite una prueba de recuperación y reduce fallos en cascada.

## Cuándo usarlo o evitarlo
- Úsalo cuando el fallo repetido de una dependencia externa pueda consumir recursos o propagarse.
- Evítalo como sustituto de timeouts, límites de concurrencia, retry o manejo de errores.

## Errores comunes
- No respetar el estado abierto desde el código que llama al componente.
- Elegir umbrales o ventanas sin atender a la latencia y al patrón real de fallos.

## Variantes
- **Jr:** [umbral y apertura](../../src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L11) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L11)).
- **Senior:** [CLOSED, OPEN y HALF_OPEN](../../src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L21) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L21)).
- **Error común:** [llamada pese a OPEN](../../src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L63) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L63)).