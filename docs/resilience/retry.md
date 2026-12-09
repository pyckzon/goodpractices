# Retry

## Contexto: situación y problema que resuelve
Retry significa intentar de nuevo una operación que falló. Puede ayudar si el fallo fue temporal, por ejemplo una conexión interrumpida por un instante. No arregla una contraseña incorrecta, una petición inválida ni un servicio permanentemente caído.

Cada reintento agrega trabajo. Por eso se necesita un máximo de intentos y, normalmente, una pausa creciente (**backoff**) para no presionar todavía más una dependencia que ya está fallando.

## Cómo comparar las variantes
- **Jr:** deja ver un número máximo de intentos y el resultado de cada uno, sin introducir pausas reales.
- **Senior:** conserva ese límite y calcula un backoff exponencial (cada pausa crece respecto de la anterior). El ejemplo muestra el cálculo, no espera para mantener rápida la demo.
- **Error común:** el primer intento incrementa el saldo pero el cliente cree que hubo timeout y reintenta. La línea comentada vuelve a aplicar el efecto y duplica el cobro.

## Cuándo usarlo o evitarlo
- Úsalo para fallos que probablemente sean temporales y con un presupuesto de intentos/tiempo definido.
- Es más seguro cuando la operación es idempotente: repetirla produce el mismo efecto que ejecutarla una vez. Para operaciones con efectos laterales, usa una clave de idempotencia u otra protección.
- Evítalo para errores permanentes, cuando ya venció el plazo total de la solicitud o cuando cada intento aumenta la saturación.

## Errores comunes
- **Reintentar sin límite o sin pausa:** muchas solicitudes pueden multiplicarse y empeorar la caída.
- **Duplicar efectos:** una respuesta perdida no prueba que la operación no se ejecutó; podría haberse completado antes del timeout.
- **No limitar el tiempo total:** tres reintentos largos pueden superar el plazo que el usuario estaba dispuesto a esperar.

## Variantes
- **Jr:** [máximo de intentos](../../src/main/java/com/casl/examples/resilience/RetryDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L12)).
- **Senior:** [backoff exponencial calculado](../../src/main/java/com/casl/examples/resilience/RetryDemos.java#L26) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L26)).
- **Error común:** [efecto lateral duplicado](../../src/main/java/com/casl/examples/resilience/RetryDemos.java#L42) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L42)).