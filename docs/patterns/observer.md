# Observer

Observer define una relación de suscripción para notificar a varios observadores cuando ocurre un cambio o evento.

## Cuándo usarlo o evitarlo
- Úsalo si productores y consumidores deben permanecer desacoplados y varios interesados reaccionan a eventos.
- Evítalo para llamadas síncronas simples cuando el flujo directo sea más claro.

## Errores comunes
- No ofrecer cancelación de suscripción y retener objetos indefinidamente.
- Suponer que notificar observadores equivale a mensajería durable o distribuida.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L15), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L24), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L50).
- **Jr:** [publicador y suscriptor](../../src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L15).
- **Senior:** [suscripción cancelable](../../src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L24).
- **Error común:** [notificación incompleta](../../src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L50).