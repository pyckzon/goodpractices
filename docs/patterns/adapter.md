# Adapter

Adapter traduce una interfaz existente al contrato que necesita el cliente, permitiendo colaborar a componentes con APIs incompatibles.

## Cuándo usarlo o evitarlo
- Úsalo para integrar librerías heredadas o externas sin contaminar el dominio con sus contratos.
- Evítalo si puedes corregir directamente una API propia que todavía no tiene consumidores.

## Errores comunes
- Exponer al cliente el contrato antiguo y dejar la traducción dispersa.
- Hacer que el adaptador cambie semántica además de transformar la interfaz.

## Variantes
Código en GitHub: [Jr](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L21), [Senior](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L30), [Error común](https://github.com/pyckzon/goodpractices/blob/main/src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L49).
- **Jr:** [adaptador funcional de temperatura](../../src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L21).
- **Senior:** [adaptador de objeto con interfaz destino](../../src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L30).
- **Error común:** [cliente acoplado a API legacy](../../src/main/java/com/casl/examples/patterns/adapter/AdapterDemos.java#L49).