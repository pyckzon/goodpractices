# Caché local

## Contexto: situación y problema que resuelve
Una caché es un lugar donde guardamos temporalmente un resultado para no volver a calcularlo o pedirlo a la base de datos cada vez. Si se busca una clave y el resultado ya está guardado, hay un **acierto**; si no está, hay un **fallo de caché** y la aplicación debe obtenerlo de su fuente y guardarlo.

Por ejemplo, una tienda puede guardar por un rato la descripción de un producto que muchas personas consultan. La caché reduce trabajo, pero no se convierte automáticamente en la fuente oficial: la base de datos sigue siendo la que tiene el dato definitivo.

## Cómo comparar las variantes
- **Jr:** usa un `Map` y `computeIfAbsent` para mostrar que la misma clave reutiliza el valor. Es fácil de seguir, pero no decide cuánto tiempo mantener la entrada ni cuántas guardar.
- **Senior:** agrega una hora de vencimiento y un límite ilustrativo de entradas. El comentario del código explica por qué esas reglas importan; el ejemplo no pretende ser una biblioteca de caché lista para producción.
- **Error común:** cambia el precio en el origen, pero deja el valor anterior en el mapa. La línea comentada muestra la causa del dato obsoleto.

## Cuándo usarla o evitarla
- Considera una caché cuando leer o calcular algo cuesta bastante, se repite con frecuencia y puedes aceptar una regla concreta para refrescarlo.
- No la agregues si consultar la fuente ya es barato, si el dato debe ser siempre exacto al instante o si no sabes cuándo invalidar una entrada.
- Una caché en memoria vive dentro de una sola JVM. Dos instancias de la aplicación pueden tener copias distintas y no se actualizan entre sí automáticamente.

## Errores comunes
- **Dato obsoleto:** actualizar la base de datos sin actualizar o eliminar la entrada cacheada; distintas personas pueden ver valores diferentes.
- **Sin límite:** guardar claves indefinidamente puede consumir toda la memoria del proceso.
- **Confundir caché local con distribuida:** cada proceso mantiene su propio mapa; compartirlo requiere otra solución y nuevas decisiones de consistencia.

## Variantes
- **Jr:** [mapa local básico](../../src/main/java/com/casl/examples/caching/CacheDemos.java#L15) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L15)).
- **Senior:** [expiración y límite ilustrados](../../src/main/java/com/casl/examples/caching/CacheDemos.java#L26) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L26)).
- **Error común:** [dato obsoleto](../../src/main/java/com/casl/examples/caching/CacheDemos.java#L48) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L48)).