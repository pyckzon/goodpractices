# Retry

Retry repite una operación que falló por una causa potencialmente transitoria, con un presupuesto limitado y pausas controladas.

## Cuándo usarlo o evitarlo
- Úsalo para fallos transitorios y operaciones idempotentes o protegidas por una clave idempotente.
- Evítalo para errores permanentes, plazos ya agotados o cuando los reintentos amplifiquen una sobrecarga.

## Errores comunes
- Reintentar sin límite o sin backoff y saturar aún más la dependencia.
- Repetir efectos laterales sin idempotencia.

## Variantes
- **Jr:** [máximo de intentos](../../src/main/java/com/casl/examples/resilience/RetryDemos.java#L11) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L11)).
- **Senior:** [backoff exponencial calculado](../../src/main/java/com/casl/examples/resilience/RetryDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L24)).
- **Error común:** [efecto lateral duplicado](../../src/main/java/com/casl/examples/resilience/RetryDemos.java#L39) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L39)).