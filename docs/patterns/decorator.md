# Decorator

## Contexto: situación y problema que resuelve
Decorator (decorador) envuelve un objeto con otro que ofrece la misma interfaz. El envoltorio puede añadir una responsabilidad y luego delegar el trabajo al objeto envuelto. Es como agregar ingredientes a un café: el café básico sigue existiendo, y cada extra modifica el resultado sin necesitar una clase para cada combinación.

## Cómo comparar las variantes
- **Jr:** `Milk` envuelve cualquier `Coffee`, suma su costo y conserva el método `cost()`.
- **Senior:** anida dos decoradores para combinar extras. Cada envoltorio agrega una parte del comportamiento sin cambiar el café básico.
- **Error común:** el cliente suma los extras directamente. La línea comentada codifica la regla fuera de los decoradores y obliga a modificar clientes cuando aparecen combinaciones nuevas.

## Cuándo usarlo o evitarlo
- Úsalo si las responsabilidades opcionales se pueden combinar en distintas formas y quieres elegirlas al ejecutar el programa.
- Evítalo si el envoltorio solo agrega una llamada difícil de entender o si una cadena larga de decoradores hace opaco el comportamiento.
- Cada decorador debe respetar el contrato del objeto que envuelve para que el cliente pueda intercambiarlos.

## Errores comunes
- **Lógica de extras en el cliente:** distintas pantallas pueden calcular distinto o duplicar las mismas reglas.
- **Cambiar el contrato:** un decorador que devuelve resultados incompatibles sorprende al código que esperaba el componente original.
- **Demasiadas capas:** muchas envolturas pueden dificultar depurar qué objeto produjo cada resultado.

## Variantes
- **Jr:** [decorador de leche](../../src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L34) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L34)).
- **Senior:** [composición de decoradores](../../src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L42) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L42)).
- **Error común:** [extras implementados en el cliente](../../src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L51) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L51)).