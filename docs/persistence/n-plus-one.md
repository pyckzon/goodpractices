# N+1

El problema N+1 aparece cuando una consulta carga N entidades y luego cada acceso a una relación dispara otra consulta, aumentando el total con el número de resultados.

## Cuándo importa y cómo corregirlo
- Mídelo en el caso de uso y con datos representativos; importa cuando el crecimiento de consultas afecta latencia o carga.
- Considera `fetch join`, `EntityGraph` o proyecciones según los datos requeridos y el tamaño del resultado.
- Evita convertir todas las relaciones a `EAGER`: el comportamiento depende de la consulta y puede cargar datos innecesarios.

## Errores comunes
- Acceder a relaciones lazy dentro de un ciclo sin inspeccionar el SQL producido.
- Corregir el conteo sin revisar duplicados, paginación o memoria al hacer fetch de colecciones.
- Depender de `open-in-view` para ocultar el límite de persistencia.

## Variantes
- **Jr:** [carga lazy ingenua](../../src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L15) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L15)).
- **Senior:** [consulta con fetch join](../../src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L22) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L22)).
- **Error común:** [consulta por autor sin medir](../../src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L29) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L29)).

La medición se basa en `Hibernate Statistics` con datos deterministas: tres autores y dos libros por autor.