# Composite

## Contexto: situación y problema que resuelve
Composite (composición de objetos) representa elementos y grupos con una misma interfaz. Por ejemplo, un archivo es una hoja y una carpeta contiene archivos u otras carpetas. El cliente puede pedir el tamaño a cualquiera de los dos sin escribir una regla diferente para cada tipo.

La estructura suele ser un árbol: un grupo contiene hijos y cada grupo calcula su resultado combinando los resultados de esos hijos.

## Cómo comparar las variantes
- **Jr:** crea un grupo con dos elementos. Tanto los elementos como el grupo implementan `Node`, cuyo método `cost()` permite tratarlos con el mismo contrato.
- **Senior:** anida un grupo dentro de otro y deja que el cálculo recorra el árbol de forma recursiva.
- **Error común:** pregunta si el nodo es `Item` y decide el cálculo en el cliente. Esa línea rompe el tratamiento uniforme y no contempla correctamente nuevos tipos.

## Cuándo usarlo o evitarlo
- Úsalo si el dominio realmente tiene grupos y elementos individuales que deben responder a operaciones comunes.
- Evítalo si no existe una estructura jerárquica o si grupo y hoja tienen responsabilidades que no pueden compartir un contrato claro.
- Si la estructura debe ser un árbol sin ciclos, define quién puede agregar hijos y cómo evitar referencias circulares.

## Errores comunes
- **Preguntar por la clase concreta:** cada cliente necesita conocer los tipos y cambiar cuando se agregan elementos nuevos.
- **Ciclos en la estructura:** una operación recursiva podría repetirse indefinidamente.
- **Operaciones que no tienen sentido para una hoja:** decide si el contrato común debe ofrecerlas o si el diseño necesita otro modelo.

## Variantes
- **Jr:** [hojas y grupos con contrato común](../../src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L33) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L33)).
- **Senior:** [composición recursiva](../../src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L44) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L44)).
- **Error común:** [condicional por tipo concreto](../../src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L58) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L58)).