# Delegator

## Contexto: situación y problema que resuelve
La delegación ocurre cuando un objeto recibe una solicitud y le pasa el trabajo a otro objeto que sabe hacerlo. En el ejemplo, `PrintingService` recibe texto y lo reenvía a `ConsolePrinter`.

Se presenta como una técnica o patrón de diseño de delegación; no es uno de los patrones GoF clásicos.

## Cómo comparar las variantes
- **Jr:** muestra el reenvío directo al colaborador. El servicio no implementa por sí mismo la impresión.
- **Senior:** recibe el delegado desde fuera y agrega una auditoría antes de llamarlo. El colaborador se puede sustituir y el servicio aporta un comportamiento propio.
- **Error común:** guarda un `delegate`, pero el método `print` nunca lo llama. La línea comentada marca la salida que sustituye incorrectamente la responsabilidad original.

## Cuándo usarla o evitarla
- Úsala para separar responsabilidades, reutilizar una colaboración o añadir un comportamiento alrededor de otro objeto.
- Evita encadenar capas que solo reenvían llamadas sin mejorar claridad, política o comportamiento.
- La delegación y la herencia no son lo mismo: en la primera, un objeto contiene otro y le encarga una operación.

## Errores comunes
- **Guardar sin delegar:** el método parece tener una colaboración, pero el trabajo real nunca llega al objeto que lo realiza.
- **Ocultar demasiado el recorrido:** si hay muchos delegados, documenta quién llama a quién para facilitar el diagnóstico.
- **Confundir “es un” con “usa a”:** elige herencia solo cuando la sustitución por el tipo base tenga sentido.

## Variantes
- **Jr:** [delegación explícita](../../src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L22) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L22)).
- **Senior:** [delegación con auditoría](../../src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L37) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L37)).
- **Error común:** [delegado no invocado](../../src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L56) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L56)).