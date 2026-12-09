# Command

## Contexto: situación y problema que resuelve
Command (comando) representa una acción como un objeto. En el ejemplo, en vez de pedirle al botón o cliente que conozca directamente una lámpara y cómo encenderla, se le entrega una acción con un método `execute()`.

Al tener una acción como objeto, también es más fácil guardarla, ponerla en una cola o registrar cuándo se ejecutó.

## Cómo comparar las variantes
- **Jr:** convierte “encender la luz” en un `Command` y ejecuta la acción mediante el contrato común.
- **Senior:** agrega una lista de historial y una acción compensatoria para apagar. La demo enseña la idea; no implementa persistencia ni un `undo` completo.
- **Error común:** llama `light.switchOn()` directamente. Esa línea acopla al cliente con `Light` y no permite tratar la acción como comando.

## Cuándo usarlo o evitarlo
- Puede servir si las acciones se deben encolar, registrar, reintentar o deshacer/compensar.
- Si solo hay una llamada directa y ninguna de esas necesidades, un objeto Command puede agregar indirección sin beneficio.
- Antes de ofrecer “deshacer”, define si realmente se puede revertir el efecto. Enviar un correo o cobrar una tarjeta no se deshace simplemente invirtiendo una variable.

## Errores comunes
- **Acoplar el invocador al receptor:** cambiar la acción obliga a modificar al objeto que la dispara.
- **Confundir compensar con revertir:** una acción compensatoria puede reparar parcialmente un resultado, pero no borra lo que ya ocurrió fuera del sistema.
- **Historial solo en memoria:** se pierde al reiniciar el proceso; si debe sobrevivir, necesita persistencia y reglas de recuperación.

## Variantes
- **Jr:** [acción encapsulada](../../src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L34) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L34)).
- **Senior:** [historial y compensación](../../src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L45) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L45)).
- **Error común:** [invocador acoplado al receptor](../../src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L59) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L59)).