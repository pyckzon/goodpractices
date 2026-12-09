package com.casl.examples.patterns.observer;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public final class ObserverDemos {
    private ObserverDemos() {
    }

    // Jr: una lista de suscriptores muestra cómo el publicador notifica a quienes esperan el evento.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            List<Consumer<String>> listeners = new ArrayList<>();
            listeners.add(value -> output.println("Suscriptor recibió: " + value));
            listeners.forEach(listener -> listener.accept("pedido creado"));
        }
    }

    // Senior permite agregar y quitar suscriptores; evita retener listeners que ya no se necesitan.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Publisher {
                private final List<Consumer<String>> listeners = new CopyOnWriteArrayList<>();

                void subscribe(Consumer<String> listener) {
                    listeners.add(listener);
                }

                void unsubscribe(Consumer<String> listener) {
                    listeners.remove(listener);
                }

                void publish(String event) {
                    listeners.forEach(listener -> listener.accept(event));
                }
            }
            Publisher publisher = new Publisher();
            Consumer<String> listener = value -> output.println("Suscripción administrable: " + value);
            publisher.subscribe(listener);
            publisher.publish("pedido creado");
            publisher.unsubscribe(listener);
        }
    }

    // Error común: publicar un evento exige recorrer todos los observadores registrados.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            List<Consumer<String>> listeners = List.of(
                    value -> output.println("Primero: " + value),
                    value -> output.println("Segundo: " + value)
            );
            listeners.getFirst().accept("pedido creado"); // Línea del error: solo notifica al primero y deja sin aviso al segundo.
            output.println("Error: notificación incompleta; solo se invocó al primer observador");
        }
    }
}