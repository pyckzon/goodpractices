# goodpractices

Explora conceptos de POO, patrones y prácticas de backend mediante una CLI. La ficha contextual aparece antes del menú, que ofrece el código en orden Jr, Senior y error común; las fichas y los comentarios explican por qué ese último caso falla. Senior no significa automáticamente mejor ni es una recomendación universal para producción.

## Ejecutar

Requiere Java 21 y Maven. Desde la raíz del proyecto:

```powershell
mvn test
mvn exec:java -Dexec.mainClass="com.casl.Main"
```

En la CLI, selecciona una categoría y un concepto para consultar su ficha. Al elegir una variante se muestra el archivo Java completo; desde allí puedes ejecutar la demo o volver a la lista de variantes. La opción `0` regresa al nivel anterior.

## Catálogo de conceptos

Los enlaces de código apuntan a la rama `main` del repositorio. Cada ficha también contiene enlaces a sus implementaciones.

### Java Core

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Bucles | [Ficha](docs/java-core/loops.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/LoopsDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/LoopsDemos.java#L25) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/LoopsDemos.java#L44) |
| Hilos | [Ficha](docs/java-core/threads.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/ThreadsDemos.java#L16) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/ThreadsDemos.java#L35) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/ThreadsDemos.java#L53) |
| Acceso a archivos | [Ficha](docs/java-core/file-access.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/FileAccessDemos.java#L19) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/FileAccessDemos.java#L36) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/core/FileAccessDemos.java#L58) |

### Caché

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Caché local | [Ficha](docs/caching/cache.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L26) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L48) |
| Hazelcast embebido | [Ficha](docs/caching/hazelcast.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L16) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L32) |

### Configuración

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Spring Cloud Config Server | [Ficha](docs/configuration/config-server.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L13) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L21) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L29) |

### Observabilidad

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Observabilidad local | [Ficha](docs/observability/local-telemetry.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L20) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L36) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L54) |

### POO

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Composición | [Ficha](docs/oop/composition.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L32) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L59) |
| Encapsulación | [Ficha](docs/oop/encapsulation.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L35) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L59) |
| Delegator | [Ficha](docs/patterns/delegator.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L22) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L37) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L56) |

### Patrones de diseño

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Abstract Factory | [Ficha](docs/patterns/abstract-factory.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L46) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L55) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L64) |
| Adapter | [Ficha](docs/patterns/adapter.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L22) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L32) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L52) |
| Builder | [Ficha](docs/patterns/builder.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L59) |
| Chain of Responsibility | [Ficha](docs/patterns/chain-of-responsibility.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L16) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L25) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L47) |
| Command | [Ficha](docs/patterns/command.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L34) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L45) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L59) |
| Composite | [Ficha](docs/patterns/composite.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L33) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L44) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L58) |
| Decorator | [Ficha](docs/patterns/decorator.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L34) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L42) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L51) |
| Facade | [Ficha](docs/patterns/facade.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L38) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L63) |
| Fábrica simple | [Ficha](docs/patterns/factory-simple.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L30) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L40) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L53) |
| Factory Method | [Ficha](docs/patterns/factory-method.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L36) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L44) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L62) |
| Observer | [Ficha](docs/patterns/observer.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L16) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L26) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L53) |
| Prototype | [Ficha](docs/patterns/prototype.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L35) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L46) |
| Proxy | [Ficha](docs/patterns/proxy.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L28) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L51) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L72) |
| Singleton | [Ficha](docs/patterns/singleton.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/JuniorSingletonDemo.java#L8) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/SeniorSingletonDemo.java#L8) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/CommonMistakeSingletonDemo.java#L8) |
| State | [Ficha](docs/patterns/state.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L38) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L47) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L69) |
| Strategy | [Ficha](docs/patterns/strategy.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L18) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L27) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L40) |
| Template Method | [Ficha](docs/patterns/template-method.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L37) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L56) |

### Persistencia

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Configuración JPA/Hibernate | [Ficha](docs/persistence/jpa-configuration.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L16) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L27) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L41) |
| N+1 | [Ficha](docs/persistence/n-plus-one.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L16) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L32) |

### Resiliencia

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Circuit breaker | [Ficha](docs/resilience/circuit-breaker.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L23) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L66) |
| Retry | [Ficha](docs/resilience/retry.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L26) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L42) |

### Transacciones

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| `@Transactional` | [Ficha](docs/transactions/transactional.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L21) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L35) |
