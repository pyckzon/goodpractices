# Observer

## Contexto: situación y problema que resuelve
Observer (observador) permite que varios objetos se suscriban a un publicador. Cuando ocurre un evento, como “pedido creado”, el publicador avisa a los observadores registrados sin necesitar conocer los detalles de cada uno.

Se parece a una lista de notificaciones: el publicador anuncia el cambio y cada suscriptor decide qué hacer con él.

## Cómo comparar las variantes
- **Jr:** mantiene una lista pequeña y recorre todos sus listeners para enviar un evento.
- **Senior:** agrega operaciones para suscribirse y cancelar la suscripción. `CopyOnWriteArrayList` sirve como ejemplo de colección segura para iteraciones concurrentes, aunque tiene costos que dependen del uso.
- **Error común:** llama solo al primer listener de la lista; el comentario señala la línea que deja sin notificación al segundo observador.

## Cuándo usarlo o evitarlo
- Úsalo si varios consumidores locales deben reaccionar a un cambio y el productor no debería depender de ellos uno por uno.
- Una llamada directa puede ser más clara cuando solo existe un consumidor y se necesita conocer inmediatamente su resultado.
- Para mensajes que deben sobrevivir reinicios, entregarse entre servicios o reintentarse, usa mensajería durable; esta demo no ofrece esas garantías.

## Errores comunes
- **No cancelar suscripciones:** el publicador mantiene referencias a objetos que ya no se usan y puede impedir que se libere su memoria.
- **No notificar a todos:** recorrer solo una parte de los listeners hace que los consumidores tengan estados distintos.
- **Confundir Observer con un broker:** las notificaciones de esta demo son locales y en memoria, no una cola distribuida.

## Variantes
- **Jr:** [publicador y suscriptor](../../src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L16) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L16)).
- **Senior:** [suscripción cancelable](../../src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L26) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L26)).
- **Error común:** [notificación incompleta](../../src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L53) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L53)).