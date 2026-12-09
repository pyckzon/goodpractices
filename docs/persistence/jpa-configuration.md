# Configuración de JPA/Hibernate

JPA define el contrato de persistencia y Hibernate implementa el proveedor ORM. Esta demo configura explícitamente un datasource H2 en memoria, un perfil local y propiedades del proveedor; Hibernate detecta el dialecto usando la conexión JDBC.

## Cuándo usarla o evitarla
- Configura datasource, esquema y ciclo de vida de acuerdo con el entorno; permite la autodetección del dialecto si no hay una razón concreta para fijarlo.
- Usa `create-drop` solo para demos o pruebas desechables; no para datos persistentes de producción.

## Errores comunes
- Activar creación/borrado automático de esquema contra una base compartida.
- Dejar propiedades implícitas que cambian según el perfil o habilitar SQL verbose sin necesidad.
- Suponer que JPA elimina la necesidad de entender transacciones y consultas SQL.

## Variantes
- **Jr:** [perfil demo y H2 en memoria](../../src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L15) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L15)).
- **Senior:** [verificación de datasource y EntityManagerFactory](../../src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L25) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L25)).
- **Error común:** [riesgo de `create` en base compartida](../../src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L38) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L38)).

La configuración local está en [`application-demo.properties`](../../src/main/resources/application-demo.properties) y el contexto que la consume en [`TransactionDemoConfiguration`](../../src/main/java/com/casl/examples/transactions/TransactionDemoConfiguration.java).