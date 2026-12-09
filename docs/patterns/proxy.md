# Proxy

## Contexto: situación y problema que resuelve
Proxy (intermediario) es un objeto que ofrece la misma interfaz que otro objeto y controla cómo se accede a él. Puede retrasar la creación del objeto real hasta que haga falta o aplicar una comprobación antes de permitir una operación.

La clave es que el cliente use el proxy como si fuera el objeto real, sin tener que cambiar su forma de llamar al método.

## Cómo comparar las variantes
- **Jr:** `LazyImageProxy` crea `RealImage` solo la primera vez que se llama `display()`. Si nunca se muestra, no se crea la imagen real.
- **Senior:** comprueba si la llamada está autorizada antes de delegar. El booleano simplifica la demo y no es una política de seguridad real.
- **Error común:** obtiene `RealImage` directamente y llama al objeto protegido sin pasar por el proxy. Esa línea evita por completo el control.

## Cuándo usarlo o evitarlo
- Úsalo si hace falta controlar acceso, retrasar una carga costosa o añadir medición conservando la interfaz que usa el cliente.
- Evítalo si no tiene una política clara y solo agrega una capa que dificulta encontrar el objeto real.
- Un proxy en memoria no reemplaza autenticación, autorización de servidor ni una frontera de seguridad. Todas las rutas de acceso deben estar protegidas.

## Errores comunes
- **Acceso directo al objeto real:** si cualquier consumidor puede obtener el objetivo, puede saltarse las reglas del proxy.
- **Creer que el proxy es seguridad completa:** los permisos deben aplicarse en el lugar apropiado y no depender de una bandera local controlable por el cliente.
- **Carga diferida insegura:** si se usa desde varios hilos, decide cómo evitar crear el objeto más de una vez si eso importa.

## Variantes
- **Jr:** [proxy de carga diferida](../../src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L28) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L28)).
- **Senior:** [proxy de control de acceso](../../src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L51) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L51)).
- **Error común:** [acceso que omite el proxy](../../src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L72) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L72)).