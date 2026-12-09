# Prototype

## Contexto: situación y problema que resuelve
Prototype (prototipo) crea un objeto nuevo copiando otro objeto que ya existe. Puede ser práctico cuando un objeto parte de una configuración común que luego se modifica.

Al copiar, importa saber si también se copian los objetos internos. Una **copia superficial** crea un objeto exterior nuevo pero puede compartir sus listas; una **copia profunda** crea copias independientes de los objetos mutables internos que se necesitan.

## Cómo comparar las variantes
- **Jr:** crea un perfil nuevo, pero reutiliza la misma lista mutable `roles`. Es una copia superficial intencional para ver que cambiar la lista también cambia lo que se observa desde el original.
- **Senior:** crea una lista nueva y copia sus elementos. Como los elementos son `String` inmutables, esa copia basta para este ejemplo.
- **Error común:** asigna `copy = original`; ambas variables apuntan al mismo perfil. La línea comentada demuestra que ni siquiera se creó otro objeto.

## Cuándo usarlo o evitarlo
- Considera el patrón si crear un objeto desde cero cuesta mucho y existe una forma clara de duplicar una configuración ya válida.
- Evítalo si no está claro quién es dueño de los datos mutables o si copiar el objeto requiere una cantidad de reglas difícil de mantener.
- No supongas que `clone()` produce automáticamente una copia profunda; define qué partes del modelo se comparten y cuáles deben duplicarse.

## Errores comunes
- **Compartir listas mutables sin querer:** modificar la “copia” cambia el objeto original porque ambos usan la misma lista.
- **Copiar solo la referencia:** nombrar una variable `copy` no crea un objeto nuevo; comprueba la identidad si importa.
- **Copiar todo sin necesidad:** duplicar objetos inmutables o recursos que deben compartirse puede aumentar trabajo o romper su ciclo de vida.

## Variantes
- **Jr:** [copia superficial](../../src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L24)).
- **Senior:** [copia independiente de lista mutable](../../src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L35) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L35)).
- **Error común:** [misma referencia](../../src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L46) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L46)).