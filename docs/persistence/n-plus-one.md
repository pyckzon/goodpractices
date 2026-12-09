# N+1

## Contexto: situación y problema que resuelve
N+1 es un problema de rendimiento que ocurre cuando la aplicación hace una consulta para obtener una lista y después hace otra consulta por cada elemento de esa lista. Si trae 3 autores y consulta los libros de cada uno por separado, puede terminar con 1 consulta para autores + 3 para libros: **4 consultas en lugar de una carga planificada**. Con cientos de autores, el costo crece con ellos.

El nombre no significa que siempre haya exactamente N+1 consultas: describe el patrón de una consulta inicial más consultas adicionales repetidas.

## Cómo comparar las variantes
- **Jr:** carga autores y luego accede a cada lista de libros lazy. En `AuthorQueryService.countBooksNaively`, el acceso a `getBooks()` puede disparar una consulta adicional por autor.
- **Senior:** usa `fetch join` para pedir autores y libros en la misma consulta. Es una opción para este caso, no una regla que convenga aplicar a toda relación.
- **Error común:** vuelve a ejecutar la carga ingenua por autor y muestra el número de sentencias para que el costo sea visible. La línea que accede a `getBooks()` tiene un comentario explicativo en `AuthorQueryService.countBooksNaively`.

## Cuándo importa y cómo corregirlo
- Mide el número de consultas en el caso real y con un volumen parecido al esperado; con pocos datos el problema puede no ser visible.
- Según qué datos necesita la pantalla o tarea, considera `fetch join`, `EntityGraph` o una proyección que traiga solo las columnas necesarias.
- No cambies todas las relaciones a `EAGER`: puede cargar información que nadie necesita y trasladar el problema a otros casos.
- Al hacer `fetch join` de colecciones, revisa filas duplicadas, paginación y memoria; una sola consulta no siempre es automáticamente la mejor solución.

## Errores comunes
- **Acceder a relaciones lazy dentro de un ciclo sin mirar el SQL:** cada acceso puede consultar la base otra vez.
- **Corregir solo el conteo:** el resultado también puede duplicar autores o consumir demasiada memoria.
- **Depender de `open-in-view`:** puede ocultar que la aplicación lee la base de datos fuera del límite previsto del servicio.

## Variantes
- **Jr:** [carga lazy ingenua](../../src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L16) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L16)).
- **Senior:** [consulta con fetch join](../../src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L24)).
- **Error común:** [carga ingenua sin revisar consultas](../../src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L32) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L32)).

La prueba usa `Hibernate Statistics` con datos controlados: tres autores y dos libros por autor.