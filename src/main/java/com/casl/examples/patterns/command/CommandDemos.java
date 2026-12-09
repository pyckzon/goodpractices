package com.casl.examples.patterns.command;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public final class CommandDemos {
    private interface Command {
        void execute();
    }

    private static final class Light {
        private boolean on;

        void switchOn() {
            on = true;
        }

        void switchOff() {
            on = false;
        }

        boolean isOn() {
            return on;
        }
    }

    private CommandDemos() {
    }

    // Jr: encapsula la acción en un comando para que el invocador solo conozca execute().
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Light light = new Light();
            Command command = light::switchOn;
            command.execute();
            output.println("Comando encapsula la acción: luz encendida = " + light.isOn());
        }
    }

    // Senior añade un historial y una acción compensatoria; esta demo no es un historial durable.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Light light = new Light();
            List<Command> history = new ArrayList<>();
            history.add(light::switchOn);
            history.getFirst().execute();
            Command undo = light::switchOff;
            undo.execute();
            output.println("Acción y compensación como comandos: luz encendida = " + light.isOn());
        }
    }

    // Error común: el cliente llama al receptor directamente y no puede sustituir ni registrar la acción.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Light light = new Light();
            light.switchOn(); // Línea del error: el cliente queda acoplado a Light en lugar de invocar un Command.
            output.println("Error: el invocador depende directamente del receptor = " + light.isOn());
        }
    }
}