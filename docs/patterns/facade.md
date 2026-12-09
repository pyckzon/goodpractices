# Facade

Facade ofrece una interfaz de alto nivel que coordina uno o más subsistemas, simplificando tareas frecuentes sin necesariamente ocultar toda su funcionalidad.

## Cuándo usarlo o evitarlo
- Úsalo para proporcionar un flujo común a clientes que no necesitan coordinar detalles internos.
- Evítalo si solo duplica la API de cada subsistema o se convierte en un objeto que concentra responsabilidades no relacionadas.

## Errores comunes
- Crear un facade que expone cada operación interna y no reduce el acoplamiento.
- Hacer que el facade sea un punto obligatorio para casos que necesitan control directo del subsistema.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L11), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L36), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L60).
- **Jr:** [coordinación de subsistemas](../../src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L11).
- **Senior:** [entrada de alto nivel con colaboradores](../../src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L36).
- **Error común:** [facade que no simplifica](../../src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L60).