# Catálogo didáctico de ejemplos Java

Explora conceptos de POO, patrones y prácticas de backend mediante una CLI. Cada concepto incluye una ficha con contexto, criterios de uso y errores comunes; sus variantes contrastan una solución Jr, una alternativa más elaborada y un error común. La perspectiva Senior no es una recomendación universal para producción.

## Ejecutar

Requiere Java 21 y Maven. Desde la raíz del proyecto:

```powershell
mvn test
mvn exec:java -Dexec.mainClass="com.casl.Main"
```

En la CLI, selecciona una categoría y un concepto para consultar su ficha. Al elegir una variante se muestra el archivo Java completo; desde allí puedes ejecutar la demo o volver a la lista de variantes. La opción `0` regresa al nivel anterior.

## Catálogo de conceptos

Los enlaces de código apuntan a la rama `main` del repositorio. Cada ficha también contiene enlaces a sus implementaciones.

### Caché

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Caché local | [Ficha](docs/caching/cache.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L14) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/CacheDemos.java#L45) |
| Hazelcast embebido | [Ficha](docs/caching/hazelcast.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L22) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/caching/HazelcastDemos.java#L29) |

### Configuración

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Spring Cloud Config Server | [Ficha](docs/configuration/config-server.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L12) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L19) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/configuration/ConfigServerDemos.java#L26) |

### Observabilidad

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Observabilidad local | [Ficha](docs/observability/local-telemetry.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L19) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L34) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L51) |

### POO

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Composición | [Ficha](docs/oop/composition.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L11) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L30) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/CompositionDemos.java#L56) |
| Encapsulación | [Ficha](docs/oop/encapsulation.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L11) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L33) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/oop/EncapsulationDemos.java#L56) |
| Delegator | [Ficha](docs/patterns/delegator.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L21) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L35) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/delegator/DelegatorDemos.java#L53) |

### Patrones de diseño

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Abstract Factory | [Ficha](docs/patterns/abstract-factory.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L45) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L53) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/AbstractFactoryDemos.java#L61) |
| Adapter | [Ficha](docs/patterns/adapter.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L21) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L30) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L49) |
| Builder | [Ficha](docs/patterns/builder.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L14) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L22) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/builder/BuilderDemos.java#L56) |
| Chain of Responsibility | [Ficha](docs/patterns/chain-of-responsibility.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L23) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/chain/ChainOfResponsibilityDemos.java#L44) |
| Command | [Ficha](docs/patterns/command.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L33) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L43) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/command/CommandDemos.java#L56) |
| Composite | [Ficha](docs/patterns/composite.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L32) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L42) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/composite/CompositeDemos.java#L55) |
| Decorator | [Ficha](docs/patterns/decorator.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L33) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L40) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/decorator/DecoratorDemos.java#L48) |
| Facade | [Ficha](docs/patterns/facade.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L11) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L36) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/facade/FacadeDemos.java#L60) |
| Fábrica simple | [Ficha](docs/patterns/factory-simple.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L29) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L38) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/SimpleFactoryDemos.java#L50) |
| Factory Method | [Ficha](docs/patterns/factory-method.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L35) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L42) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/factory/FactoryMethodDemos.java#L59) |
| Observer | [Ficha](docs/patterns/observer.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/observer/ObserverDemos.java#L50) |
| Prototype | [Ficha](docs/patterns/prototype.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L23) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L33) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/prototype/PrototypeDemos.java#L43) |
| Proxy | [Ficha](docs/patterns/proxy.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L27) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L49) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/proxy/ProxyDemos.java#L69) |
| Singleton | [Ficha](docs/patterns/singleton.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/JuniorSingletonDemo.java#L7) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/SeniorSingletonDemo.java#L7) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/singleton/CommonMistakeSingletonDemo.java#L7) |
| State | [Ficha](docs/patterns/state.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L37) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L45) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/state/StateDemos.java#L66) |
| Strategy | [Ficha](docs/patterns/strategy.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L17) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L25) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/strategy/StrategyDemos.java#L37) |
| Template Method | [Ficha](docs/patterns/template-method.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L23) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L35) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L53) |

### Persistencia

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Configuración JPA/Hibernate | [Ficha](docs/persistence/jpa-configuration.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L25) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/JpaConfigurationDemos.java#L38) |
| N+1 | [Ficha](docs/persistence/n-plus-one.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L15) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L22) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/persistence/NPlusOneDemos.java#L29) |

### Resiliencia

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| Circuit breaker | [Ficha](docs/resilience/circuit-breaker.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L11) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L21) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/CircuitBreakerDemos.java#L63) |
| Retry | [Ficha](docs/resilience/retry.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L11) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L24) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/resilience/RetryDemos.java#L39) |

### Transacciones

| Concepto | Ficha | Jr | Senior | Error común |
|---|---|---|---|---|
| `@Transactional` | [Ficha](docs/transactions/transactional.md) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L11) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L19) | [Código](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/transactions/TransactionDemos.java#L32) |