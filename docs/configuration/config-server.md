# Spring Cloud Config Server local

## Contexto: situación y problema que resuelve
Spring Cloud Config centraliza propiedades de configuración y permite que distintas aplicaciones cliente las lean al arrancar. Una propiedad es un valor que cambia según el entorno, como el nombre visible de una función o el nivel de logs. El servidor obtiene esos valores de un repositorio configurado; no es, por sí mismo, una bóveda para secretos.

En esta demo el servidor y el cliente se inician localmente. El cliente importa la configuración remota con `spring.config.import`, lee una propiedad de ejemplo y ambos contextos se cierran al terminar.

## Cómo comparar las variantes
- **Jr:** verifica el resultado principal: que el cliente recibió `demo.remote-value` desde el servidor local.
- **Senior:** también comprueba que el servidor esté ligado a `127.0.0.1`, que haya recibido un puerto efímero y que los contextos tengan un ciclo de vida limitado.
- **Error común:** si se omite `spring.config.import`, el cliente no está solicitando esa fuente remota. La variante explica la omisión en vez de arrancar una aplicación mal configurada.

## Cuándo usarlo o evitarlo
- Puede ayudar cuando varios servicios necesitan compartir configuración versionada y se necesita cambiarla sin duplicar archivos en cada servicio.
- No hace falta para un valor fijo que siempre se despliega junto al programa; también agrega un servicio que debe estar disponible y mantenerse.
- No guardes contraseñas o claves privadas en un repositorio de propiedades sin protección. Usa un sistema apropiado para secretos y define quién puede leerlos.

## Errores comunes
- **Olvidar la importación:** el cliente puede arrancar con valores locales y parecer correcto hasta que falta una propiedad esperada. Configura el comportamiento de fallo según la importancia de la configuración.
- **No revisar perfiles y precedencia:** `demo`, `dev` o `prod` pueden aportar valores distintos; confirma cuál ganó al iniciar.
- **Dejar contextos abiertos:** servidores y clientes Spring mantienen recursos; ciérralos cuando termina una demo o prueba.

## Variantes
- **Jr:** [cliente lee propiedad del servidor local](../../src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L13) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L13)).
- **Senior:** [verifica puerto loopback y ciclo de vida](../../src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L21) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L21)).
- **Error común:** [cliente sin importación remota](../../src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L29) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L29)).

El repositorio de ejemplo está en [`config-repo/catalog-client-demo.properties`](../../src/main/resources/config-repo/catalog-client-demo.properties). `ConfigServerRuntime` configura el servidor en loopback, pide un puerto libre al sistema y cierra servidor y cliente.