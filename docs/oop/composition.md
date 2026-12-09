# Composición

La composición construye comportamiento combinando objetos colaboradores y suele permitir más flexibilidad que heredar para reutilizar código.

## Cuándo usarla o evitarla
- Úsala cuando una clase necesite delegar responsabilidades o intercambiar colaboradores.
- La herencia sigue siendo válida cuando existe una relación genuina de subtipo y se preserva la sustitución.

## Errores comunes
- Heredar una implementación por conveniencia aunque el subtipo no represente al tipo base.
- Acoplar el objeto compuesto a una implementación concreta sin necesidad.

## Variantes
- **Jr:** [colaborador contenido](../../src/main/java/com/casl/examples/oop/CompositionDemos.java#L11) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L11)).
- **Senior:** [colaborador sustituible detrás de interfaz](../../src/main/java/com/casl/examples/oop/CompositionDemos.java#L30) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L30)).
- **Error común:** [herencia sin relación de sustitución](../../src/main/java/com/casl/examples/oop/CompositionDemos.java#L56) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L56)).