# Factory Method

## Contexto: situación y problema que resuelve
Factory Method (método de fábrica) deja que una subclase decida qué objeto crear. La clase base conserva un flujo de trabajo común y llama a un método de creación; cada creador concreto devuelve el producto que necesita.

En el ejemplo, `Dialog.render()` siempre dibuja un botón, pero `createButton()` permite elegir qué tipo de botón aparece. El flujo no necesita conocer la clase concreta del botón.

## Cómo comparar las variantes
- **Jr:** usa `WebDialog`, que implementa el método de fábrica para crear un botón HTML.
- **Senior:** crea otro tipo de `Dialog` que fabrica un botón móvil. El mismo `render()` funciona con el producto distinto.
- **Error común:** `DialogWithoutFactoryMethod` crea `HtmlButton` directamente dentro del flujo; esa línea ata al creador a una implementación concreta.

## Cuándo usarlo o evitarlo
- Úsalo si esperas que distintas subclases creen productos diferentes mientras el proceso principal se mantiene igual.
- Evítalo si solo necesitas elegir entre unas pocas opciones y una fábrica simple resuelve esa selección sin jerarquías.
- Si crear el producto y usarlo son triviales, una interfaz extra puede complicar más de lo que ayuda.

## Errores comunes
- **Crear directamente el producto concreto:** el algoritmo estable debe cambiar cada vez que aparece una implementación nueva.
- **Subclases sin diferencias reales:** cada nueva clase aumenta el mantenimiento aunque fabrique exactamente lo mismo.
- **Confundir los patrones de fábrica:** Factory Method delega creación a subclases; Abstract Factory crea familias de objetos relacionados.

## Variantes
- **Jr:** [creador concreto y método de fábrica](../../src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L36) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L36)).
- **Senior:** [flujo estable con productos intercambiables](../../src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L44) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L44)).
- **Error común:** [creador acoplado a clase concreta](../../src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L62) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L62)).