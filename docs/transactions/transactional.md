# `@Transactional`

## Contexto: situación y problema que resuelve
Una transacción agrupa cambios que deben confirmarse juntos. En una transferencia bancaria, por ejemplo, se descuenta dinero de una cuenta y se agrega a otra; si falla el segundo paso, normalmente no queremos conservar solo el primero.

En Spring, `@Transactional` marca una llamada para que el framework abra y cierre una transacción alrededor de ella. El **commit** confirma los cambios; el **rollback** los revierte. Spring suele aplicar esta regla mediante un proxy que envuelve al servicio.

## Cómo comparar las variantes
- **Jr:** guarda una cuenta y observa que el cambio se confirma cuando termina correctamente la llamada transaccional.
- **Senior:** fuerza una excepción después de persistir y comprueba que la excepción no controlada provoca rollback en esta configuración.
- **Error común:** llama a `save()` desde otro método del mismo objeto. Esa auto-invocación no atraviesa el proxy de Spring; las líneas 31–32 de `AccountService` muestran el punto exacto.

## Cuándo usarlo o evitarlo
- Úsalo en un método de servicio que representa una unidad de trabajo coherente con la base de datos.
- Mantén la transacción breve: no incluyas esperas largas, llamadas HTTP o trabajo externo lento dentro de ella sin entender el costo.
- Una transacción local de base de datos no hace que una operación entre varios microservicios sea atómica.

## Errores comunes
- **Auto-invocación:** la llamada interna no pasa por el proxy, así que la anotación del método llamado puede no aplicarse como se esperaba.
- **Capturar la excepción:** si el método atrapa el error y retorna normalmente, Spring puede ver una ejecución exitosa y confirmar los cambios; las reglas también dependen del tipo de excepción y configuración.
- **Esperar coordinación distribuida:** confirmar una base de datos no confirma automáticamente un mensaje enviado a otro servicio.

## Variantes
- **Jr:** [commit desde un servicio transaccional](../../src/main/java/com/casl/examples/transactions/TransactionDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L12)).
- **Senior:** [rollback ante excepción](../../src/main/java/com/casl/examples/transactions/TransactionDemos.java#L21) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L21)).
- **Error común:** [self-invocation sin proxy](../../src/main/java/com/casl/examples/transactions/TransactionDemos.java#L35) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L35)); la llamada directa está en [`AccountService`](../../src/main/java/com/casl/examples/transactions/AccountService.java).