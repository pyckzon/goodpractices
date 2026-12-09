# Singleton

El Singleton restringe una clase a una instancia compartida y ofrece un punto de acceso común. Puede ser útil para recursos que realmente tienen una única identidad dentro del proceso, pero suele ser preferible inyectar dependencias explícitas para facilitar pruebas y controlar el ciclo de vida.

## Cuándo usarlo y cuándo evitarlo

- Considerarlo cuando la unicidad sea una regla real del dominio o del recurso dentro de una JVM.
- Evitarlo como contenedor genérico de estado mutable global; puede ocultar dependencias, complicar pruebas y crear acoplamiento.
- Un Singleton por proceso no coordina instancias en otras JVM ni sustituye mecanismos distribuidos.

## Errores comunes

- Crear una instancia nueva dentro de `getInstance()` y creer que el nombre del método garantiza unicidad.
- Implementar inicialización lazy sin sincronización y permitir instancias duplicadas bajo concurrencia.
- Confundir una instancia única con una solución de configuración, persistencia o coordinación entre servicios.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/JuniorSingletonDemo.java#L7), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/SeniorSingletonDemo.java#L7), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/CommonMistakeSingletonDemo.java#L7).

- **Jr:** [Singleton eager](../../src/main/java/com/casl/examples/patterns/singleton/JuniorSingletonDemo.java#L7) usa una instancia estática inicializada al cargar la clase; es simple, aunque siempre se crea.
- **Senior:** [Singleton enum](../../src/main/java/com/casl/examples/patterns/singleton/SeniorSingletonDemo.java#L7) aprovecha garantías del lenguaje frente a concurrencia y serialización; sigue siendo estado global y no siempre es la mejor elección.
- **Error común:** [Fábrica que crea instancias repetidas](../../src/main/java/com/casl/examples/patterns/singleton/CommonMistakeSingletonDemo.java#L7) muestra que el nombre `getInstance` no implementa por sí solo el patrón.