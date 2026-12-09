# Circuit breaker

## Contexto: situación y problema que resuelve
Un circuit breaker (interruptor automático) protege una aplicación cuando otra dependencia falla repetidamente. En vez de seguir enviando llamadas que probablemente también fallarán, abre el circuito y las rechaza o desvía durante un tiempo.

Suele describirse con tres estados: **CLOSED** permite llamadas y registra resultados; **OPEN** bloquea llamadas; **HALF_OPEN** deja pasar unas pocas pruebas para saber si la dependencia se recuperó.

## Cómo comparar las variantes
- **Jr:** compara un contador de fallos con un umbral y muestra si el circuito debe abrirse. Es una ilustración pequeña, no una máquina de estados completa.
- **Senior:** representa CLOSED, OPEN y HALF_OPEN y muestra una prueba de recuperación antes de volver a CLOSED.
- **Error común:** mantiene el valor `open`, pero aumenta las llamadas a la dependencia sin consultarlo. El comentario del incremento marca la línea que ignora la protección.

## Cuándo usarlo o evitarlo
- Considera un circuit breaker si una dependencia externa falla repetidamente y las llamadas pueden ocupar hilos, conexiones u otros recursos durante demasiado tiempo.
- No reemplaza un timeout: un circuito puede seguir cerrado mientras una llamada se queda bloqueada si no hay límite de espera.
- Tampoco sustituye retry, límites de concurrencia o una respuesta de fallback. Cada mecanismo resuelve un problema relacionado, pero distinto.

## Errores comunes
- **Ignorar OPEN:** si el caller sigue llamando, el breaker no protege a la dependencia ni al servicio.
- **Umbral elegido al azar:** una ventana o un número de fallos que no corresponden al tráfico puede abrir el circuito demasiado pronto o demasiado tarde.
- **Confundir la demo con una librería:** este ejemplo no modela ventanas temporales, concurrencia ni reloj; una implementación real debe definirlos.

## Variantes
- **Jr:** [umbral y apertura](../../src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L12)).
- **Senior:** [CLOSED, OPEN y HALF_OPEN](../../src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L23) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L23)).
- **Error común:** [llamada pese a OPEN](../../src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L66) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L66)).