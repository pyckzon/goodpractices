# Chain of Responsibility

## Contexto: situación y problema que resuelve
Chain of Responsibility (cadena de responsabilidad) pasa una solicitud por una serie de manejadores. Cada uno decide si puede resolverla; si no, la envía al siguiente. Un ejemplo cotidiano es una solicitud de soporte que empieza con una persona de primer nivel y escala a alguien con más permisos si hace falta.

El emisor de la solicitud no necesita conocer de antemano qué manejador la resolverá.

## Cómo comparar las variantes
- **Jr:** usa una regla pequeña para aceptar solicitudes de hasta cierto monto o dejar las demás sin respuesta.
- **Senior:** conecta manejadores con límites distintos. El primero que puede resolver se queda con la solicitud; de lo contrario, la cadena escala.
- **Error común:** concatena la respuesta del siguiente manejador incluso después de que el actual ya resolvió. La línea comentada señala la propagación que no debía ocurrir.

## Cuándo usarla o evitarla
- Úsala si varios manejadores pueden atender la misma solicitud y el orden o la posibilidad de escalar forman parte del proceso.
- Evítala si importa que siempre sea obvio qué componente se ejecuta; una cadena opaca puede hacer difícil diagnosticar el recorrido.
- Define qué respuesta dar si ningún manejador puede hacerse cargo.

## Errores comunes
- **Continuar después de resolver:** puede duplicar acciones, notificaciones o respuestas.
- **No tener un final definido:** una solicitud puede perderse silenciosamente cuando ningún manejador la acepta.
- **Cadena difícil de inspeccionar:** si cambia dinámicamente, registra o expón suficiente información para entender qué camino siguió.

## Variantes
- **Jr:** [manejo básico](../../src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L16) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L16)).
- **Senior:** [escalamiento entre manejadores](../../src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L25) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L25)).
- **Error común:** [propagación tras resolver](../../src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L47) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L47)).