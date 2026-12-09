# Encapsulación

## Contexto: situación y problema que resuelve
La encapsulación consiste en proteger los datos internos de un objeto y permitir cambios mediante operaciones que mantienen sus reglas. Una cuenta, por ejemplo, puede guardar su saldo de forma privada y ofrecer un método para depositar dinero, en lugar de dejar que cualquier código escriba cualquier número.

Una regla que siempre debe cumplirse se llama **invariante**. En una cuenta, “el saldo no puede ser negativo” podría ser una de esas reglas.

## Cómo comparar las variantes
- **Jr:** el saldo es privado y se modifica mediante `deposit`; la operación ignora depósitos no positivos. Es una primera barrera sencilla.
- **Senior:** además rechaza explícitamente un depósito inválido y usa una suma que detecta desbordamiento numérico. La diferencia no es tener más código por sí mismo, sino hacer visible qué regla se protege.
- **Error común:** un campo público permite asignar `-25` directamente y saltarse por completo la operación que debía cuidar el saldo.

## Cuándo usarla o evitarla
- Protege los datos cuando el objeto debe asegurar reglas que no deben depender de quién lo usa.
- Evita exponer campos mutables o crear getters/setters que solo abren el estado sin proteger ninguna regla.
- La validación no debería existir únicamente en una pantalla: otras partes del programa pueden llamar al objeto sin pasar por esa pantalla.

## Errores comunes
- **Estado público:** cualquier consumidor puede dejar el objeto en un estado inválido; en el código, el campo `balance` es la línea que permite ese acceso.
- **Validar demasiado lejos:** si solo la interfaz valida, una tarea por lotes u otra API podría guardar valores incorrectos.
- **Ocultar reglas sin explicarlas:** encapsular no significa esconder todo, sino ofrecer operaciones claras que expresen qué cambios son válidos.

## Variantes
- **Jr:** [operaciones sobre estado privado](../../src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L12)).
- **Senior:** [validación de invariantes](../../src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L35) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L35)).
- **Error común:** [estado público inválido](../../src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L59) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L59)).