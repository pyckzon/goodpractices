# Builder

Builder separa la construcción de un objeto de su representación y permite expresar opciones de forma legible.

## Cuándo usarlo o evitarlo
- Úsalo cuando haya parámetros opcionales, configuraciones graduales o invariantes que comprobar al construir.
- Evítalo para objetos pequeños con pocos campos obligatorios y sin variaciones.

## Errores comunes
- Permitir que `build()` produzca un objeto inválido.
- Reemplazar un constructor sencillo por un builder más complejo que el problema.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L14), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L22), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L56).
- **Jr:** [construcción directa](../../src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L14).
- **Senior:** [builder fluido con validación](../../src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L22).
- **Error común:** [argumentos posicionales ambiguos](../../src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L56).