# Proxy

Proxy implementa el mismo contrato que el objeto real para controlar su acceso, por ejemplo con carga diferida, permisos o métricas.

## Cuándo usarlo o evitarlo
- Úsalo si hace falta controlar acceso o diferir una operación manteniendo el contrato.
- Evítalo si solo añade una capa transparente sin propósito ni política clara.

## Errores comunes
- Permitir que los clientes omitan el proxy y accedan directamente al objeto protegido.
- Confundir el control local de acceso con una frontera completa de seguridad.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L27), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L49), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L69).
- **Jr:** [proxy de carga diferida](../../src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L27).
- **Senior:** [proxy de control de acceso](../../src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L49).
- **Error común:** [acceso que omite el proxy](../../src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L69).