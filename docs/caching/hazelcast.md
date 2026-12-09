# Hazelcast embebido

## Contexto: situación y problema que resuelve
Hazelcast ofrece estructuras de datos —por ejemplo, mapas— que pueden compartirse entre miembros de un clúster. Un **miembro** es un proceso que participa en ese clúster. En esta demo el miembro corre dentro de la misma aplicación Java y solo se comunica por la interfaz local del equipo; por eso sirve para aprender la API, pero no prueba un clúster distribuido real.

Piensa en una pizarra compartida por varias instancias: cada una puede leer o escribir valores, pero hay que decidir qué ocurre si una instancia se desconecta o dos cambian el mismo dato.

## Cómo comparar las variantes
- **Jr:** inicia el miembro y guarda/lee un valor en un `IMap`, el mapa distribuido de Hazelcast. La configuración de red ya está limitada a loopback para que la demo sea segura.
- **Senior:** agrega una comprobación explícita de que la interfaz `127.0.0.1` esté configurada antes de iniciar el miembro; hace visible esa condición en vez de solo asumirla.
- **Error común:** dejar un miembro vivo puede mantener hilos y sockets activos. La demo explica el problema, pero cierra el miembro de forma segura en sus ejemplos ejecutables.

## Cuándo usarlo o evitarlo
- Evalúalo si varias instancias necesitan compartir o coordinar datos y las garantías de Hazelcast encajan con el caso.
- Si solo hay una instancia y un `Map` basta, una solución local puede ser más simple.
- Antes de usarlo, entiende la disponibilidad, particiones de red, serialización y ciclo de vida; un mapa distribuido no elimina esas decisiones.

## Errores comunes
- **No cerrar el miembro:** el proceso puede seguir usando recursos después de terminar la tarea que lo creó.
- **Suponer que un miembro equivale a un clúster:** esta demo tiene un solo miembro; no enseña tolerancia a fallos ni operación remota.
- **Exponer el miembro a la red sin necesidad:** el alcance de red debe estar configurado de acuerdo con el entorno.

## Variantes
- **Jr:** [miembro embebido y mapa](../../src/main/java/com/casl/examples/caching/HazelcastDemos.java#L16) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L16)).
- **Senior:** [red local restringida y cierre determinista](../../src/main/java/com/casl/examples/caching/HazelcastDemos.java#L24) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L24)).
- **Error común:** [riesgo de dejar recursos abiertos](../../src/main/java/com/casl/examples/caching/HazelcastDemos.java#L32) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L32)).