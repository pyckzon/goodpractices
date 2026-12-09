# Fábrica simple

## Contexto: situación y problema que resuelve
Una fábrica simple concentra en un lugar la decisión de qué implementación crear. Por ejemplo, si el cliente pide “email”, la fábrica devuelve un emisor de correo; si pide “sms”, devuelve uno de mensajes de texto.

Es una técnica común de programación, no un patrón GoF formal. A diferencia de Factory Method, no requiere una jerarquía de creadores; a diferencia de Abstract Factory, no necesariamente crea familias de objetos.

## Cómo comparar las variantes
- **Jr:** una condición sencilla selecciona entre dos emisores. Es suficiente si hay pocas opciones y la regla es estable.
- **Senior:** registra funciones creadoras en un mapa para que la selección quede separada de cada implementación. El ejemplo usa una clave conocida; en una aplicación real también se debe decidir cómo tratar claves desconocidas.
- **Error común:** el `default -> null` devuelve un valor vacío para un tipo no soportado. El comentario marca esa línea; el problema puede aparecer más tarde como un `NullPointerException`.

## Cuándo usarla o evitarla
- Úsala si varios clientes repiten la misma lógica de creación o quieres concentrar la selección de producto.
- Evítala si solo envuelve una creación trivial que ocurre en un lugar y no se espera que cambie.
- Cuando las opciones crezcan, decide si un registro, inyección de dependencias u otra estructura expresa mejor cómo se agregan implementaciones.

## Errores comunes
- **Devolver `null` ante una opción desconocida:** el error se descubre lejos del punto donde se recibió la clave incorrecta. Es más claro rechazarla con un error explícito o un tipo de resultado apropiado.
- **Elegir silenciosamente una opción por defecto:** puede producir un comportamiento válido en apariencia, pero distinto de lo que el solicitante pidió.
- **Confundir los tipos de fábrica:** una fábrica simple centraliza selección; Factory Method delega la creación a subclases; Abstract Factory produce familias compatibles.

## Variantes
- **Jr:** [selección simple](../../src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L30) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L30)).
- **Senior:** [registro de creadores](../../src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L40) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L40)).
- **Error común:** [tipo desconocido sin manejo](../../src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L53) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L53)).