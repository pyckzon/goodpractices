# Facade

## Contexto: situación y problema que resuelve
Facade (fachada) ofrece una operación sencilla que coordina varias partes internas. En el ejemplo de cine en casa, el cliente quiere “ver una película”; el facade enciende el proyector y luego inicia el reproductor.

La fachada reduce el trabajo que el cliente debe conocer, pero no tiene que eliminar el acceso directo a los subsistemas cuando otro caso realmente lo necesita.

## Cómo comparar las variantes
- **Jr:** crea proyector y reproductor dentro de `HomeTheaterFacade` y los coordina en `watch()`.
- **Senior:** recibe las operaciones como colaboradores. Así el flujo de alto nivel no depende de implementaciones concretas y se puede variar lo que realiza cada paso.
- **Error común:** la salida explica una fachada que solo expone operaciones internas y no simplifica nada. La línea comentada señala que este ejemplo describe el error de forma segura, sin fingir que hay subsistemas reales.

## Cuándo usarlo o evitarlo
- Úsalo si varios clientes repiten la misma coordinación y no necesitan conocer cada paso interno.
- Evítalo si solo reenvía todas las operaciones una por una o termina acumulando responsabilidades sin relación.
- Conserva una forma de acceder a los subsistemas para casos avanzados si la aplicación lo necesita; la fachada es una puerta cómoda, no necesariamente la única.

## Errores comunes
- **Fachada sin simplificación:** obliga al consumidor a hacer la misma coordinación que antes.
- **Objeto “Dios”:** una fachada puede crecer hasta concentrar demasiadas decisiones distintas; divídela por tarea o área.
- **Ocultar errores importantes:** si los pasos fallan, la fachada debe dejar claro qué se completó y qué no.

## Variantes
- **Jr:** [coordinación de subsistemas](../../src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L12)).
- **Senior:** [entrada de alto nivel con colaboradores](../../src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L38) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L38)).
- **Error común:** [fachada que no simplifica](../../src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L63) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L63)).