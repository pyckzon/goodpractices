# Chain of Responsibility

Chain of Responsibility pasa una solicitud por manejadores hasta que uno la resuelve o llega al final de la cadena.

## Cuándo usarla o evitarla
- Úsala cuando varios manejadores independientes puedan procesar solicitudes y el orden importe.
- Evítala si ocultar qué manejador recibirá la solicitud vuelve impredecible el flujo.

## Errores comunes
- Continuar la cadena después de que una etapa ya resolvió la solicitud.
- No definir qué sucede cuando ningún manejador puede responder.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L15), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L23), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L44).
- **Jr:** [manejo básico](../../src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L15).
- **Senior:** [escalamiento entre manejadores](../../src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L23).
- **Error común:** [propagación tras resolver](../../src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L44).