# Adapter

## Contexto: situación y problema que resuelve
Adapter (adaptador) traduce una interfaz que ya existe a otra que el cliente espera. Es parecido a un adaptador de enchufe: el aparato conserva su enchufe original y el adaptador lo conecta al formato disponible.

En el ejemplo, el sensor antiguo entrega grados Fahrenheit, pero la aplicación quiere leer Celsius. El adaptador hace la conversión y ofrece el contrato `CelsiusSensor`.

## Cómo comparar las variantes
- **Jr:** usa una función pequeña para convertir la lectura. Es directa, aunque la lógica de adaptación queda junto al cliente.
- **Senior:** crea `SensorAdapter`, que implementa la interfaz destino y contiene la traducción. Así el resto del programa puede depender del contrato Celsius y no de la API antigua.
- **Error común:** entrega `LegacyFahrenheitSensor` directamente al cliente. La línea comentada muestra que la API incompatible sigue expuesta y la conversión no ocurre.

## Cuándo usarlo o evitarlo
- Úsalo para integrar una librería externa o heredada sin repartir sus peculiaridades por el dominio de la aplicación.
- Evítalo si la API todavía es tuya, no tiene consumidores y puede corregirse de forma segura en su origen.
- Mantén la conversión con un significado claro: cambiar unidades, formatos o nombres está bien; cambiar silenciosamente el sentido del dato puede sorprender.

## Errores comunes
- **No adaptar realmente:** los clientes continúan llamando el contrato antiguo y cada uno termina haciendo su propia conversión.
- **Cambiar la semántica:** si el adaptador hace algo más que traducir el contrato, puede ocultar comportamientos inesperados.
- **Duplicar adaptadores:** varias versiones de la misma conversión pueden producir resultados distintos.

## Variantes
- **Jr:** [adaptador funcional de temperatura](../../src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L22) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L22)).
- **Senior:** [adaptador de objeto con interfaz destino](../../src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L32) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L32)).
- **Error común:** [cliente acoplado a API legacy](../../src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L52) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L52)).