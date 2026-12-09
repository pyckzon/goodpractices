# Configuración de JPA/Hibernate

## Contexto: situación y problema que resuelve
JPA define una forma estándar de representar y guardar objetos Java en una base de datos. Hibernate es una implementación de ese estándar: convierte operaciones con entidades en consultas SQL. La configuración conecta tres piezas: el **datasource** (cómo llegar a la base), el **perfil** (qué valores corresponden al entorno) y las opciones de Hibernate.

Esta demo usa H2 en memoria, así que los datos viven solo durante la ejecución local. El dialecto se detecta a partir de la conexión; no hace falta fijarlo a mano si no existe un motivo concreto.

## Cómo comparar las variantes
- **Jr:** abre el perfil `demo` y confirma que JPA puede usar el datasource local.
- **Senior:** inspecciona el tipo de URL JDBC, el `EntityManagerFactory` y el perfil activo. Así se comprueba la configuración efectiva, no solo que una consulta haya funcionado.
- **Error común:** explica por qué activar `create` contra una base compartida puede borrar tablas. El riesgo se describe, pero la demo no ejecuta esa configuración peligrosa.

## Cuándo usarla o evitarla
- Define por entorno la conexión, el perfil, las reglas de esquema y las propiedades que afectan el comportamiento de persistencia.
- Deja que Hibernate detecte el dialecto si no hay una razón concreta para forzarlo; una configuración explícita innecesaria puede quedar desactualizada.
- `create-drop` sirve para pruebas desechables que deben empezar limpias. No lo uses sobre una base cuyos datos deban conservarse.

## Errores comunes
- **Borrar o recrear el esquema en el entorno equivocado:** `create` y `create-drop` pueden eliminar tablas o datos; comprueba el perfil y la URL antes de habilitarlos.
- **Perfiles confusos:** una propiedad de pruebas puede terminar aplicándose fuera de pruebas si el perfil no está bien controlado.
- **Creer que JPA oculta SQL:** el ORM genera consultas y participa en transacciones; entenderlas sigue siendo necesario para diagnosticar rendimiento y consistencia.

## Variantes
- **Jr:** [perfil demo y H2 en memoria](../../src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L16) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L16)).
- **Senior:** [verificación de datasource y EntityManagerFactory](../../src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L27) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L27)).
- **Error común:** [riesgo de `create` en base compartida](../../src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L41) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L41)).

La configuración local está en [`application-demo.properties`](../../src/main/resources/application-demo.properties) y el contexto que la consume en [`TransactionDemoConfiguration`](../../src/main/java/com/casl/examples/transactions/TransactionDemoConfiguration.java).