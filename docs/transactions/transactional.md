# `@Transactional`

Spring `@Transactional` demarca una transacción alrededor de una llamada interceptada por el proxy. El commit o rollback depende del resultado y de las reglas de rollback configuradas.

## Cuándo usarlo o evitarlo
- Úsalo en límites de servicio que representen una unidad de trabajo coherente.
- Evita transacciones extensas que incluyan esperas o trabajo externo lento.

## Errores comunes
- Llamar a un método anotado desde otro método de la misma instancia y esperar que el proxy lo intercepte.
- Capturar una excepción dentro del límite y asumir que Spring hará rollback automáticamente.
- Confundir una transacción local con atomicidad entre microservicios.

## Variantes
- **Jr:** [commit desde un servicio transaccional](../../src/main/java/com/casl/examples/transactions/TransactionDemos.java#L11) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L11)).
- **Senior:** [rollback ante excepción](../../src/main/java/com/casl/examples/transactions/TransactionDemos.java#L19) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L19)).
- **Error común:** [self-invocation sin proxy](../../src/main/java/com/casl/examples/transactions/TransactionDemos.java#L32) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L32)).