package com.casl.catalog;

import com.casl.examples.oop.CompositionDemos;
import com.casl.examples.oop.EncapsulationDemos;
import com.casl.examples.patterns.adapter.AdapterDemos;
import com.casl.examples.patterns.builder.BuilderDemos;
import com.casl.examples.patterns.chain.ChainOfResponsibilityDemos;
import com.casl.examples.patterns.command.CommandDemos;
import com.casl.examples.patterns.composite.CompositeDemos;
import com.casl.examples.patterns.decorator.DecoratorDemos;
import com.casl.examples.patterns.delegator.DelegatorDemos;
import com.casl.examples.patterns.facade.FacadeDemos;
import com.casl.examples.patterns.factory.AbstractFactoryDemos;
import com.casl.examples.patterns.factory.FactoryMethodDemos;
import com.casl.examples.patterns.factory.SimpleFactoryDemos;
import com.casl.examples.caching.CacheDemos;
import com.casl.examples.caching.HazelcastDemos;
import com.casl.examples.configuration.ConfigServerDemos;
import com.casl.examples.core.FileAccessDemos;
import com.casl.examples.core.LoopsDemos;
import com.casl.examples.core.ThreadsDemos;
import com.casl.examples.observability.ObservabilityDemos;
import com.casl.examples.persistence.JpaConfigurationDemos;
import com.casl.examples.persistence.NPlusOneDemos;
import com.casl.examples.patterns.observer.ObserverDemos;
import com.casl.examples.patterns.prototype.PrototypeDemos;
import com.casl.examples.patterns.proxy.ProxyDemos;
import com.casl.examples.patterns.singleton.CommonMistakeSingletonDemo;
import com.casl.examples.patterns.singleton.JuniorSingletonDemo;
import com.casl.examples.patterns.singleton.SeniorSingletonDemo;
import com.casl.examples.patterns.state.StateDemos;
import com.casl.examples.patterns.strategy.StrategyDemos;
import com.casl.examples.patterns.template.TemplateMethodDemos;
import com.casl.examples.resilience.CircuitBreakerDemos;
import com.casl.examples.resilience.RetryDemos;
import com.casl.examples.transactions.TransactionDemos;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class ConceptCatalog {
    private final List<Concept> concepts;

    public ConceptCatalog(List<Concept> concepts) {
        this.concepts = List.copyOf(Objects.requireNonNull(concepts, "concepts"));
        Set<String> ids = new HashSet<>();
        for (Concept concept : this.concepts) {
            Objects.requireNonNull(concept, "concept");
            if (!ids.add(concept.id())) {
                throw new IllegalArgumentException("Identificador de concepto duplicado: " + concept.id());
            }
        }
    }

    public List<Concept> concepts() {
        return concepts;
    }

    public Concept findById(String id) {
        return concepts.stream()
                .filter(concept -> concept.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Concepto no registrado: " + id));
    }

    public static ConceptCatalog defaultCatalog() {
        Concept singleton = new Concept(
                "singleton",
                "Singleton",
                "Patrones de diseño",
                "Garantiza una instancia compartida y un punto de acceso global, con límites importantes de estado global y concurrencia.",
                "docs/patterns/singleton.md",
                List.of(
                        new ExampleVariant(Perspective.JR, "Instancia única con inicialización eager y acceso estático.", JuniorSingletonDemo::getInstance),
                        new ExampleVariant(Perspective.SENIOR, "Singleton enum, seguro ante concurrencia y serialización en Java.", SeniorSingletonDemo::new),
                        new ExampleVariant(Perspective.COMMON_MISTAKE, "Un método llamado getInstance que crea una instancia nueva en cada llamada.", CommonMistakeSingletonDemo::new)
                )
        );
        return new ConceptCatalog(List.of(
                singleton,
                concept("loops", "Bucles", "Java Core", "Repite instrucciones con límites y condiciones explícitas para recorrer datos o esperar un estado.", "docs/java-core/loops.md",
                        variant(Perspective.JR, "Bucle for con índice y límite basado en la longitud del arreglo.", LoopsDemos.Junior::new),
                        variant(Perspective.SENIOR, "for-each para recorrer y while cuando la condición depende del estado.", LoopsDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Límite off-by-one que omite el último elemento.", LoopsDemos.CommonMistake::new)),
                concept("threads", "Hilos", "Java Core", "Ejecuta tareas concurrentes y coordina su finalización con las abstracciones de Java.", "docs/java-core/threads.md",
                        variant(Perspective.JR, "Thread con start y join para iniciar y esperar un hilo.", ThreadsDemos.Junior::new),
                        variant(Perspective.SENIOR, "ExecutorService administra una tarea y devuelve su resultado.", ThreadsDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Llamar run directamente ejecuta la tarea en el hilo actual.", ThreadsDemos.CommonMistake::new)),
                concept("file-access", "Acceso a archivos", "Java Core", "Lee y escribe texto con java.nio.file, codificación explícita y recursos cerrados correctamente.", "docs/java-core/file-access.md",
                        variant(Perspective.JR, "Files.writeString y readString para un archivo pequeño.", FileAccessDemos.Junior::new),
                        variant(Perspective.SENIOR, "BufferedReader con try-with-resources para leer por líneas.", FileAccessDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Asumir que un archivo existe sin manejar NoSuchFileException.", FileAccessDemos.CommonMistake::new)),
                concept("cache", "Caché local", "Caché", "Conserva resultados derivados para reducir trabajo repetido, con decisiones explícitas de expiración e invalidación.", "docs/caching/cache.md",
                        variant(Perspective.JR, "Caché local básica con computeIfAbsent.", CacheDemos.Junior::new),
                        variant(Perspective.SENIOR, "Expiración y límite local ilustrados con entradas deterministas.", CacheDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Dato obsoleto sin estrategia de invalidación.", CacheDemos.CommonMistake::new)),
                concept("hazelcast", "Hazelcast embebido", "Caché", "Ejecuta un miembro Hazelcast local para mostrar un mapa distribuido en una JVM, aislado de clústeres externos.", "docs/caching/hazelcast.md",
                        variant(Perspective.JR, "Miembro embebido con lectura/escritura y cierre.", HazelcastDemos.Junior::new),
                        variant(Perspective.SENIOR, "Miembro limitado a loopback con descubrimiento externo deshabilitado.", HazelcastDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Miembro abierto deja recursos locales vivos.", HazelcastDemos.CommonMistake::new)),
                concept("retry", "Retry", "Resiliencia", "Repite operaciones tras fallos transitorios con límites y pausas, siempre considerando idempotencia.", "docs/resilience/retry.md",
                        variant(Perspective.JR, "Reintentos con máximo de intentos explícito.", RetryDemos.Junior::new),
                        variant(Perspective.SENIOR, "Backoff exponencial calculado y límite de intentos.", RetryDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Reintenta efectos laterales no idempotentes.", RetryDemos.CommonMistake::new)),
                concept("circuit-breaker", "Circuit breaker", "Resiliencia", "Detiene temporalmente llamadas fallidas y permite una prueba controlada de recuperación.", "docs/resilience/circuit-breaker.md",
                        variant(Perspective.JR, "Umbral sencillo que abre el circuito.", CircuitBreakerDemos.Junior::new),
                        variant(Perspective.SENIOR, "Transiciones CLOSED, OPEN y HALF_OPEN observables.", CircuitBreakerDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Caller ignora el circuito abierto y sigue llamando.", CircuitBreakerDemos.CommonMistake::new)),
                concept("transactional", "@Transactional", "Transacciones", "Delimita operaciones atómicas con commit y rollback gestionados por Spring.", "docs/transactions/transactional.md",
                        variant(Perspective.JR, "Servicio Spring transaccional que confirma una fila.", TransactionDemos.Junior::new),
                        variant(Perspective.SENIOR, "Rollback ante una excepción de negocio.", TransactionDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Self-invocation omite el proxy transaccional.", TransactionDemos.CommonMistake::new)),
                concept("jpa-configuration", "Configuración JPA/Hibernate", "Persistencia", "Configura explícitamente datasource local, perfil, esquema y propiedades del proveedor JPA.", "docs/persistence/jpa-configuration.md",
                        variant(Perspective.JR, "Perfil demo y H2 en memoria.", JpaConfigurationDemos.Junior::new),
                        variant(Perspective.SENIOR, "Verifica datasource y EntityManagerFactory activos.", JpaConfigurationDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Advierte sobre create en bases compartidas.", JpaConfigurationDemos.CommonMistake::new)),
                concept("n-plus-one", "N+1", "Persistencia", "Mide cómo una consulta inicial puede disparar consultas adicionales al cargar relaciones lazy.", "docs/persistence/n-plus-one.md",
                        variant(Perspective.JR, "Acceso lazy ingenuo provoca N+1 consultas.", NPlusOneDemos.Junior::new),
                        variant(Perspective.SENIOR, "Fetch join carga relación y reduce consultas.", NPlusOneDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Consultar relaciones por cada autor sin medir.", NPlusOneDemos.CommonMistake::new)),
                concept("config-server", "Spring Cloud Config Server", "Configuración", "Obtiene una propiedad de ejemplo desde un servidor local con repositorio de configuración en classpath.", "docs/configuration/config-server.md",
                        variant(Perspective.JR, "Cliente Spring importa una propiedad del Config Server local.", ConfigServerDemos.Junior::new),
                        variant(Perspective.SENIOR, "Valida loopback, puerto efímero y apagado de contextos.", ConfigServerDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Cliente arranca sin importar la configuración remota.", ConfigServerDemos.CommonMistake::new)),
                concept("observability", "Observabilidad local", "Observabilidad", "Instrumenta operaciones locales con observaciones, métricas y spans correlacionados recogidos en memoria.", "docs/observability/local-telemetry.md",
                        variant(Perspective.JR, "Una operación observada exporta métrica y span local.", ObservabilityDemos.Junior::new),
                        variant(Perspective.SENIOR, "Operaciones anidadas comparten el mismo identificador de correlación.", ObservabilityDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Operaciones relacionadas usan IDs de correlación distintos.", ObservabilityDemos.CommonMistake::new)),
                concept("encapsulation", "Encapsulación", "POO", "Protege el estado y expone operaciones que mantienen las invariantes.", "docs/oop/encapsulation.md",
                        variant(Perspective.JR, "Estado privado con operaciones básicas.", EncapsulationDemos.Junior::new),
                        variant(Perspective.SENIOR, "Invariantes y validación en el límite del objeto.", EncapsulationDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Estado público que permite valores inválidos.", EncapsulationDemos.CommonMistake::new)),
                concept("composition", "Composición", "POO", "Construye comportamiento combinando objetos colaboradores en lugar de heredar por conveniencia.", "docs/oop/composition.md",
                        variant(Perspective.JR, "Un objeto contiene y utiliza un colaborador.", CompositionDemos.Junior::new),
                        variant(Perspective.SENIOR, "Colaborador inyectado detrás de una interfaz.", CompositionDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Herencia sin relación de sustitución.", CompositionDemos.CommonMistake::new)),
                concept("factory-simple", "Fábrica simple", "Patrones de diseño", "Centraliza la selección y creación de una implementación; es un idioma práctico, no un patrón GoF formal.", "docs/patterns/factory-simple.md",
                        variant(Perspective.JR, "Selección explícita de producto concreto.", SimpleFactoryDemos.Junior::new),
                        variant(Perspective.SENIOR, "Registro de creadores que evita condicionales crecientes.", SimpleFactoryDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Un tipo no reconocido produce null.", SimpleFactoryDemos.CommonMistake::new)),
                concept("factory-method", "Factory Method", "Patrones de diseño", "Delega a subclases la creación del producto utilizado por un algoritmo.", "docs/patterns/factory-method.md",
                        variant(Perspective.JR, "Creador concreto implementa el método de creación.", FactoryMethodDemos.Junior::new),
                        variant(Perspective.SENIOR, "Separa el flujo estable de la elección de producto.", FactoryMethodDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "El creador instancia directamente una clase concreta.", FactoryMethodDemos.CommonMistake::new)),
                concept("abstract-factory", "Abstract Factory", "Patrones de diseño", "Crea familias de productos relacionados sin acoplar al cliente a sus clases concretas.", "docs/patterns/abstract-factory.md",
                        variant(Perspective.JR, "Fábrica concreta crea productos de una familia.", AbstractFactoryDemos.Junior::new),
                        variant(Perspective.SENIOR, "Mantiene consistente una familia completa de productos.", AbstractFactoryDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Combina productos de familias incompatibles.", AbstractFactoryDemos.CommonMistake::new)),
                concept("facade", "Facade", "Patrones de diseño", "Ofrece una entrada sencilla a un conjunto de subsistemas sin reemplazar sus capacidades.", "docs/patterns/facade.md",
                        variant(Perspective.JR, "Coordina pasos de varios subsistemas.", FacadeDemos.Junior::new),
                        variant(Perspective.SENIOR, "Expone una operación de alto nivel con colaboradores intercambiables.", FacadeDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Facade que solo reexpone toda la complejidad.", FacadeDemos.CommonMistake::new)),
                concept("delegator", "Delegator", "POO", "Transfiere una operación a un colaborador; es una técnica/patrón de delegación, no un patrón GoF clásico.", "docs/patterns/delegator.md",
                        variant(Perspective.JR, "Delegación explícita de una operación.", DelegatorDemos.Junior::new),
                        variant(Perspective.SENIOR, "Composición de delegación con una responsabilidad adicional.", DelegatorDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "El objeto delegado existe pero nunca se invoca.", DelegatorDemos.CommonMistake::new)),
                concept("prototype", "Prototype", "Patrones de diseño", "Crea objetos copiando un prototipo cuando la construcción directa es costosa o variable.", "docs/patterns/prototype.md",
                        variant(Perspective.JR, "Copia explícita que revela el riesgo de aliasing.", PrototypeDemos.Junior::new),
                        variant(Perspective.SENIOR, "Copia independiente de estructuras mutables anidadas.", PrototypeDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Reutiliza la misma referencia como si fuera una copia.", PrototypeDemos.CommonMistake::new)),
                concept("strategy", "Strategy", "Patrones de diseño", "Encapsula algoritmos intercambiables detrás de un contrato común.", "docs/patterns/strategy.md",
                        variant(Perspective.JR, "Algoritmo representado como estrategia separada.", StrategyDemos.Junior::new),
                        variant(Perspective.SENIOR, "Políticas seleccionables sin modificar el cálculo cliente.", StrategyDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Condicionales de políticas dentro del checkout.", StrategyDemos.CommonMistake::new)),
                concept("adapter", "Adapter", "Patrones de diseño", "Traduce el contrato de un componente existente a la interfaz que espera el cliente.", "docs/patterns/adapter.md",
                        variant(Perspective.JR, "Adaptador funcional para convertir unidades y contratos.", AdapterDemos.Junior::new),
                        variant(Perspective.SENIOR, "Adaptador de objeto aislado detrás de una interfaz destino.", AdapterDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "El cliente queda acoplado a la API antigua.", AdapterDemos.CommonMistake::new)),
                concept("builder", "Builder", "Patrones de diseño", "Construye objetos con opciones legibles cuando hay varios parámetros opcionales o invariantes.", "docs/patterns/builder.md",
                        variant(Perspective.JR, "Construcción directa para un objeto pequeño.", BuilderDemos.Junior::new),
                        variant(Perspective.SENIOR, "Builder fluido que valida al producir el objeto.", BuilderDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Constructor posicional propenso a intercambiar argumentos.", BuilderDemos.CommonMistake::new)),
                concept("decorator", "Decorator", "Patrones de diseño", "Añade responsabilidades envolviendo componentes que comparten una interfaz.", "docs/patterns/decorator.md",
                        variant(Perspective.JR, "Un decorador añade una responsabilidad al objeto.", DecoratorDemos.Junior::new),
                        variant(Perspective.SENIOR, "Combina envoltorios en tiempo de ejecución.", DecoratorDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Extras codificados por el cliente y no componibles.", DecoratorDemos.CommonMistake::new)),
                concept("observer", "Observer", "Patrones de diseño", "Notifica a varios suscriptores cuando cambia el estado o sucede un evento.", "docs/patterns/observer.md",
                        variant(Perspective.JR, "Suscriptores reciben un evento del publicador.", ObserverDemos.Junior::new),
                        variant(Perspective.SENIOR, "Suscripción cancelable y lista segura para iteraciones concurrentes.", ObserverDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Notifica a un único suscriptor y omite el resto.", ObserverDemos.CommonMistake::new)),
                concept("command", "Command", "Patrones de diseño", "Representa una acción como objeto para separarla de quien la solicita.", "docs/patterns/command.md",
                        variant(Perspective.JR, "Acción encapsulada detrás de execute.", CommandDemos.Junior::new),
                        variant(Perspective.SENIOR, "Comandos con historial y compensación.", CommandDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Invocador manipula directamente al receptor.", CommandDemos.CommonMistake::new)),
                concept("state", "State", "Patrones de diseño", "Varía el comportamiento según un estado explícito y sus transiciones permitidas.", "docs/patterns/state.md",
                        variant(Perspective.JR, "Transición de estado explícita.", StateDemos.Junior::new),
                        variant(Perspective.SENIOR, "El objeto delega comportamiento a su estado actual.", StateDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Flags independientes permiten estados contradictorios.", StateDemos.CommonMistake::new)),
                concept("proxy", "Proxy", "Patrones de diseño", "Controla acceso a un objeto manteniendo el mismo contrato.", "docs/patterns/proxy.md",
                        variant(Perspective.JR, "Proxy virtual difiere la creación hasta el primer uso.", ProxyDemos.Junior::new),
                        variant(Perspective.SENIOR, "Proxy aplica una política de acceso en un punto común.", ProxyDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "El cliente puede saltarse el proxy y acceder al destino.", ProxyDemos.CommonMistake::new)),
                concept("template-method", "Template Method", "Patrones de diseño", "Define el esqueleto de un algoritmo y permite variar pasos seleccionados.", "docs/patterns/template-method.md",
                        variant(Perspective.JR, "Algoritmo común delega un paso a la subclase.", TemplateMethodDemos.Junior::new),
                        variant(Perspective.SENIOR, "Hooks controlados preservan el flujo común.", TemplateMethodDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "La subclase omite validaciones al duplicar el algoritmo.", TemplateMethodDemos.CommonMistake::new)),
                concept("chain-of-responsibility", "Chain of Responsibility", "Patrones de diseño", "Pasa una solicitud por manejadores hasta que uno la resuelve o se agota la cadena.", "docs/patterns/chain-of-responsibility.md",
                        variant(Perspective.JR, "Un manejador responde o deja la solicitud sin resolver.", ChainOfResponsibilityDemos.Junior::new),
                        variant(Perspective.SENIOR, "Manejadores encadenados con escalamiento explícito.", ChainOfResponsibilityDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "La cadena continúa aunque una etapa ya resolvió.", ChainOfResponsibilityDemos.CommonMistake::new)),
                concept("composite", "Composite", "Patrones de diseño", "Permite tratar hojas y grupos de una estructura jerárquica mediante el mismo contrato.", "docs/patterns/composite.md",
                        variant(Perspective.JR, "Hoja y grupo comparten una operación.", CompositeDemos.Junior::new),
                        variant(Perspective.SENIOR, "Árboles anidados se recorren recursivamente.", CompositeDemos.Senior::new),
                        variant(Perspective.COMMON_MISTAKE, "Cliente pregunta por el tipo concreto con condicionales.", CompositeDemos.CommonMistake::new))
        ));
    }

    private static Concept concept(
            String id,
            String name,
            String category,
            String summary,
            String documentationPath,
            ExampleVariant junior,
            ExampleVariant senior,
            ExampleVariant commonMistake
    ) {
        return new Concept(id, name, category, summary, documentationPath, List.of(junior, senior, commonMistake));
    }

    private static ExampleVariant variant(
            Perspective perspective,
            String description,
            Supplier<ExampleDemo> demoFactory
    ) {
        return new ExampleVariant(perspective, description, demoFactory);
    }
}