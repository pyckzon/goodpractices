# Encapsulación

La encapsulación protege el estado interno y permite modificarlo mediante operaciones que mantienen las reglas del objeto.

## Cuándo usarla o evitarla
- Úsala para mantener invariantes y limitar dependencias sobre detalles internos.
- Evita convertirla en getters/setters indiscriminados que no protegen ninguna regla.

## Errores comunes
- Exponer campos mutables y permitir que cualquier consumidor corrompa el estado.
- Validar en la interfaz de usuario, pero no en el límite del objeto.

## Variantes
- **Jr:** [operaciones sobre estado privado](../../src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L11) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L11)).
- **Senior:** [validación de invariantes](../../src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L33) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L33)).
- **Error común:** [estado público inválido](../../src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L56) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L56)).