# Composición

## Contexto: situación y problema que resuelve
Componer es construir un objeto usando otros objetos como colaboradores. En vez de decir “mi clase es una clase de este otro tipo” mediante herencia, decimos “mi clase tiene una parte que hace este trabajo”. Por ejemplo, un auto **tiene** un motor y puede pedirle que arranque.

La composición ayuda a dividir responsabilidades y a cambiar una parte sin tener que reescribir todo el objeto que la usa.

## Cómo comparar las variantes
- **Jr:** `Car` crea dentro de sí un `Engine` concreto. Esto deja clara la relación “tiene un motor”, aunque cambiar el motor requiere modificar `Car`.
- **Senior:** `Car` recibe un `Engine` mediante una interfaz. El objeto puede usar otro motor sin conocer su clase concreta; esa flexibilidad es útil cuando existe una necesidad real de sustitución.
- **Error común:** `Car` hereda de `ArrayList`. Un auto no puede cumplir las operaciones que cualquier consumidor espera de una lista; reutilizar código no convierte dos conceptos en una relación de tipo.

## Cuándo usarla o evitarla
- Úsala cuando una clase delegue una tarea a otra, o cuando el colaborador necesite intercambiarse.
- La herencia tiene sentido si existe una relación genuina “es un” y el subtipo puede sustituir al tipo base sin romper expectativas.
- No agregues interfaces o inyección solo por parecer más avanzado: el ejemplo Jr es suficiente cuando el colaborador no necesita variar.

## Errores comunes
- **Herencia por conveniencia:** el objeto hijo hereda operaciones que no tienen sentido para su dominio, como agregar elementos a un auto.
- **Acoplamiento innecesario:** crear el colaborador concreto dentro de la clase puede dificultar pruebas o cambios si de verdad se necesita intercambiarlo.

## Variantes
- **Jr:** [colaborador contenido](../../src/main/java/com/casl/examples/oop/CompositionDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L12)).
- **Senior:** [colaborador sustituible detrás de interfaz](../../src/main/java/com/casl/examples/oop/CompositionDemos.java#L32) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L32)).
- **Error común:** [herencia sin relación de sustitución](../../src/main/java/com/casl/examples/oop/CompositionDemos.java#L59) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L59)).