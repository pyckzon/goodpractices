# Template Method

Template Method fija el orden de un algoritmo y permite que subclases implementen pasos seleccionados.

## Cuándo usarlo o evitarlo
- Úsalo cuando exista un flujo común estable con variaciones acotadas.
- Evítalo si la herencia obliga a subclases a conocer demasiados detalles o si la composición es más flexible.

## Errores comunes
- Permitir que una subclase sustituya el flujo completo y omita pasos críticos.
- Añadir hooks sin necesidad que hagan difícil entender el orden de ejecución.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L23), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L35), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L53).
- **Jr:** [esqueleto con formato variable](../../src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L23).
- **Senior:** [hooks controlados](../../src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L35).
- **Error común:** [algoritmo alternativo que omite validación](../../src/main/java/com/casl/examples/patterns/template/TemplateMethodDemos.java#L53).