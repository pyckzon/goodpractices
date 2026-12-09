# Spring Cloud Config Server local

Spring Cloud Config distribuye propiedades versionables desde un servidor hacia clientes. Esta demo inicia un servidor y un cliente dentro del mismo proceso; ambos usan loopback y un puerto efímero, sin repositorios remotos.

## Cuándo usarlo o evitarlo
- Úsalo si varios servicios necesitan configuración externa centralizada y se definen perfiles, disponibilidad y gestión de cambios.
- Evítalo para valores que no cambian fuera del despliegue o para secretos que requieren un almacén especializado.

## Errores comunes
- Olvidar `spring.config.import` y asumir que el cliente obtuvo propiedades remotas.
- Incluir secretos en el repositorio de configuración o no validar perfiles y precedencia.
- Dejar servidor o cliente abiertos después de una ejecución local.

## Variantes
- **Jr:** [cliente lee propiedad del servidor local](../../src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L12) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L12)).
- **Senior:** [verifica puerto loopback y ciclo de vida](../../src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L19) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L19)).
- **Error común:** [cliente no importa configuración remota](../../src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L26) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L26)).

El repositorio está en [`config-repo/catalog-client-demo.properties`](../../src/main/resources/config-repo/catalog-client-demo.properties). `ConfigServerRuntime` enlaza el servidor a `127.0.0.1`, solicita un puerto del sistema y cierra ambos contextos con `try`.