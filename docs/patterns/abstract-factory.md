# Abstract Factory

## Contexto: situación y problema que resuelve
Abstract Factory crea una **familia de objetos que trabajan juntos**. En el ejemplo, la familia Windows tiene un botón y una casilla Windows; la familia Mac tiene ambos componentes Mac. El cliente pide cada producto a la misma fábrica, en vez de construir clases concretas por su cuenta.

La idea se parece a elegir un conjunto completo de piezas compatibles: si se cambia la familia, se cambia la fábrica que las crea.

## Cómo comparar las variantes
- **Jr:** selecciona `WindowsFactory` y crea los dos productos desde ella. Se ve el contrato común sin agregar una configuración compleja.
- **Senior:** cambia la fábrica para obtener otra familia sin modificar la manera en que el cliente pide botón y casilla. La selección está fijada para esta demo.
- **Error común:** crea un botón Windows y una casilla Mac mezclando dos fábricas. El comentario marca la construcción de la pareja incompatible.

## Cuándo usarla o evitarla
- Úsala cuando hay varias familias alternativas y cada familia contiene varios objetos que deben ser compatibles.
- Evítala si solo hay un objeto que cambia; quizá una fábrica simple sea suficiente.
- Si cada familia agrega continuamente productos nuevos, mantener todas las implementaciones puede volverse costoso. Revisa si la variación realmente aparece en el dominio.

## Errores comunes
- **Mezclar familias:** los objetos pueden tener estilos, formatos o protocolos incompatibles.
- **Confundirla con otro tipo de fábrica:** Abstract Factory crea grupos de productos; Factory Method decide cómo crear un producto mediante una subclase; la fábrica simple centraliza una selección.
- **Agregar abstracción sin variaciones:** si nunca se cambia de familia, la interfaz adicional puede no aportar valor.

## Variantes
- **Jr:** [fábrica concreta de familia](../../src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L46) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L46)).
- **Senior:** [productos de una familia consistente](../../src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L55) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L55)).
- **Error común:** [mezcla de familias](../../src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L64) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L64)).