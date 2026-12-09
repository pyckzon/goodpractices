# Template Method

## Contexto: situación y problema que resuelve
Template Method (método plantilla) define el orden general de un proceso y deja que las subclases personalicen algunos pasos. En la demo, todos los reportes validan datos y luego los formatean; el formato puede ser CSV o JSON.

Es parecido a una receta: los pasos y su orden se mantienen, aunque una parte concreta —como el ingrediente o formato— pueda cambiar.

## Cómo comparar las variantes
- **Jr:** utiliza el flujo `generate()` y define el formato CSV. La clase base conserva el paso de validación.
- **Senior:** también personaliza el hook `validate()` para JSON sin reemplazar el orden protegido por `generate()`.
- **Error común:** agrega `generateUnsafely()` que llama solo a `format()`. La línea comentada omite la validación que debía formar parte del proceso.

## Cuándo usarlo o evitarlo
- Úsalo si varias implementaciones comparten un proceso estable y solo cambian unos pasos acotados.
- Evítalo si la herencia fuerza a las subclases a conocer demasiados detalles o si los pasos cambian en combinaciones independientes; la composición puede ser más flexible.
- Mantén controlados los hooks. Cada punto de personalización hace más difícil saber qué secuencia se ejecuta.

## Errores comunes
- **Saltarse un paso importante:** una subclase o método alternativo puede dejar sin validación, autorización o limpieza a parte del flujo.
- **Demasiados hooks:** el orden termina dependiendo de muchas sobrescrituras difíciles de seguir.
- **Confundir plantilla con cualquier método compartido:** el valor del patrón está en proteger la secuencia y permitir variaciones delimitadas.

## Variantes
- **Jr:** [esqueleto con formato variable](../../src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L24)).
- **Senior:** [hooks controlados](../../src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L37) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L37)).
- **Error común:** [algoritmo alternativo que omite validación](../../src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L56) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L56)).