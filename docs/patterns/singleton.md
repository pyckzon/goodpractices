# Singleton

## Contexto: situación y problema que resuelve
Singleton (instancia única) intenta asegurar que una clase tenga una sola instancia dentro de una aplicación Java y ofrece una forma conocida de obtenerla. Una analogía sería una única configuración compartida dentro de un programa, aunque para configuración normalmente hay alternativas más fáciles de probar.

El alcance importa: un Singleton estático suele ser único **por proceso/JVM**, no por todos los servidores de un sistema distribuido.

## Cómo comparar las variantes
- **Jr:** guarda una instancia estática `eager`, que se crea cuando la clase se carga. El constructor privado impide crear otra desde fuera; es fácil de seguir, aunque la instancia se crea aunque nadie la use.
- **Senior:** usa un `enum` de Java. La JVM ayuda a mantener una sola instancia incluso ante concurrencia y serialización. Aun así, el objeto sigue siendo global y puede dificultar pruebas.
- **Error común:** `getInstance()` ejecuta `new Registry()` cada vez. El comentario señala esa línea: el nombre del método no hace que dos llamadas devuelvan el mismo objeto.

## Cuándo usarlo o evitarlo
- Considera el patrón si la unicidad es una regla real dentro de una JVM y el ciclo de vida del recurso es claro.
- Evítalo como bolsa genérica para estado mutable global: las dependencias quedan ocultas y las pruebas pueden compartir estado accidentalmente.
- Si el framework ya administra el ciclo de vida de un servicio, la inyección de dependencias suele ser una opción más fácil de sustituir y probar.
- No lo uses para coordinar varias JVM, persistir datos ni reemplazar un servicio distribuido.

## Errores comunes
- **Crear una instancia por llamada:** `new Registry()` dentro de `getInstance()` produce objetos distintos.
- **Inicialización lazy insegura:** si varios hilos inicializan al mismo tiempo y no hay sincronización correcta, pueden aparecer varias instancias.
- **Confundir “única” con “global y segura”:** la clase aún puede tener problemas de ciclo de vida, estado mutable compartido o concurrencia.

## Variantes
- **Jr:** [Singleton eager](../../src/main/java/com/casl/examples/patterns/singleton/JuniorSingletonDemo.java#L8) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/JuniorSingletonDemo.java#L8)).
- **Senior:** [Singleton enum](../../src/main/java/com/casl/examples/patterns/singleton/SeniorSingletonDemo.java#L8) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/SeniorSingletonDemo.java#L8)).
- **Error común:** [fábrica que crea instancias repetidas](../../src/main/java/com/casl/examples/patterns/singleton/CommonMistakeSingletonDemo.java#L8) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/CommonMistakeSingletonDemo.java#L8)).