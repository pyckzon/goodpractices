# Observabilidad local

## Contexto: situación y problema que resuelve
La observabilidad ayuda a entender qué está pasando dentro de una aplicación mirando las señales que produce. En esta demo se muestran **métricas** (contadores agregados) y **spans** (eventos con duración y relación entre operaciones). Micrometer conecta esas señales con el código Spring; el exportador solo las guarda en memoria y no las envía a Internet.

Imagina una solicitud que pasa por un controlador y luego consulta un repositorio. Una traza permite relacionar esos pasos; una métrica puede contar cuántas consultas ocurrieron sin guardar los detalles de cada persona.

## Cómo comparar las variantes
- **Jr:** observa una sola operación y presenta las señales capturadas.
- **Senior:** agrega una operación hija y comparte el identificador de correlación con la operación padre, de modo que se pueden reconocer como parte de la misma solicitud.
- **Error común:** genera un ID diferente para el acceso al repositorio. Los spans siguen existiendo, pero se pierde la relación que ayudaría a seguir el recorrido completo.

## Cuándo usarla o evitarla
- Instrumenta los límites importantes del sistema con nombres estables y datos que ayuden a responder preguntas operativas.
- En métricas, evita usar como etiqueta un valor distinto por solicitud (por ejemplo, un ID de usuario): crea una serie distinta por valor y puede disparar el uso de memoria.
- En un sistema real, configura un exportador y políticas de retención, privacidad y acceso acordes al entorno.

## Errores comunes
- **Cambiar el ID de correlación en cada salto:** se hace difícil seguir una solicitud de extremo a extremo.
- **Usar IDs únicos como etiquetas de métrica:** las métricas deben agruparse; los valores únicos son más apropiados para datos de traza cuando la política lo permite.
- **Reutilizar registries globales sin control:** cada ejecución de una prueba puede registrar handlers duplicados o conservar datos de la ejecución anterior.

## Variantes
- **Jr:** [una operación observada y señales en memoria](../../src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L20) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L20)).
- **Senior:** [operaciones anidadas con correlación común](../../src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L36) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L36)).
- **Error común:** [correlaciones incompatibles](../../src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L54) ([GitHub](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/observability/ObservabilityDemos.java#L54)).