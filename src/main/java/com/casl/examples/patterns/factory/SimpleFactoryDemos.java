package com.casl.examples.patterns.factory;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.Map;
import java.util.function.Supplier;

public final class SimpleFactoryDemos {
    private interface Sender {
        String send();
    }

    private record EmailSender() implements Sender {
        public String send() {
            return "correo enviado";
        }
    }

    private record SmsSender() implements Sender {
        public String send() {
            return "SMS enviado";
        }
    }

    private SimpleFactoryDemos() {
    }

    // Jr: una condición centraliza dos opciones y evita repartir la creación entre clientes.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            String type = "email";
            Sender sender = type.equals("email") ? new EmailSender() : new SmsSender();
            output.println("Fábrica simple con selección explícita: " + sender.send());
        }
    }

    // Senior registra funciones creadoras para agregar opciones sin ampliar una cadena de condiciones.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Map<String, Supplier<Sender>> creators = Map.of(
                    "email", EmailSender::new,
                    "sms", SmsSender::new
            );
            Sender sender = creators.getOrDefault("email", EmailSender::new).get();
            output.println("Fábrica simple extensible por registro: " + sender.send());
        }
    }

    // Error común: devolver null para un tipo desconocido oculta el problema hasta que alguien use el resultado.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            String type = "push";
            Sender sender = switch (type) {
                case "email" -> new EmailSender();
                case "sms" -> new SmsSender();
                default -> null; // Línea del error: el llamador recibe null y el fallo aparece lejos de esta selección.
            };
            output.println("Error: tipo desconocido produce un resultado nulo = " + (sender == null));
        }
    }
}