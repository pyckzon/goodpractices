# Command

Command convierte una solicitud en un objeto, desacoplando a quien la invoca de quien ejecuta la acción.

## Cuándo usarlo o evitarlo
- Úsalo si se necesitan colas, historial, reintentos o acciones reversibles.
- Evítalo si la indirección no aporta ninguna capacidad que el sistema necesite.

## Errores comunes
- Mantener acoplamiento directo entre el invocador y el receptor.
- Llamar «undo» a una compensación que no puede revertir efectos ya confirmados.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L33), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L43), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L56).
- **Jr:** [acción encapsulada](../../src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L33).
- **Senior:** [historial y compensación](../../src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L43).
- **Error común:** [invocador acoplado al receptor](../../src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L56).