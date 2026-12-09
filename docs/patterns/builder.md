# Builder

## Contexto: situación y problema que resuelve
Builder (constructor paso a paso) ayuda a crear un objeto cuando tiene varias opciones. En vez de pasar muchos valores seguidos —donde es fácil confundir el orden— se indican las opciones por nombre y al final se construye el objeto.

La demo crea un reporte con título, formato y compresión. El builder también puede revisar que el reporte cumpla sus reglas antes de entregarlo.

## Cómo comparar las variantes
- **Jr:** crea el `Report` directamente. Con tres valores claros y una configuración fija, esta forma es simple y perfectamente razonable.
- **Senior:** usa llamadas como `.title(...)` y `.compressed(...)`, y `build()` rechaza un título vacío. Es útil cuando hay varias opciones o reglas que validar.
- **Error común:** intercambia título y formato en el constructor. Ambos son `String`, así que el compilador acepta la llamada aunque el reporte quede mal configurado; el comentario señala esa línea.

## Cuándo usarlo o evitarlo
- Considera un builder si hay muchas opciones, varios campos opcionales, construcción por etapas o validaciones que deben cumplirse al crear el objeto.
- Evítalo para un objeto pequeño con pocos valores obligatorios: un constructor o un `record` puede ser más claro.
- Las reglas importantes deben comprobarse al construir, no dejar que se cree un objeto inválido para descubrirlo después.

## Errores comunes
- **Builder sin validación:** si `build()` permite un título vacío, el objeto inválido se distribuye por el programa.
- **Abstracción excesiva:** si el builder tiene más código y conceptos que el propio objeto, quizá no está resolviendo un problema real.
- **Opciones mutables compartidas:** si el builder se reutiliza, asegúrate de que una construcción no herede valores inesperados de la anterior.

## Variantes
- **Jr:** [construcción directa](../../src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L15) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L15)).
- **Senior:** [builder fluido con validación](../../src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L24)).
- **Error común:** [argumentos posicionales ambiguos](../../src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L59) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L59)).