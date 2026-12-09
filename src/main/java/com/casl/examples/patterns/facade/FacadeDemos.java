package com.casl.examples.patterns.facade;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class FacadeDemos {
    private FacadeDemos() {
    }

    // Jr: el facade coordina proyector y reproductor en una operación fácil de recordar.
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Projector {
                String on() {
                    return "proyector encendido";
                }
            }
            class Player {
                String play() {
                    return "película iniciada";
                }
            }
            class HomeTheaterFacade {
                private final Projector projector = new Projector();
                private final Player player = new Player();

                String watch() {
                    return projector.on() + "; " + player.play();
                }
            }
            output.println(new HomeTheaterFacade().watch());
        }
    }

    // Senior recibe operaciones por contrato para variar colaboradores sin cambiar el flujo watch().
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            interface Operation {
                String run();
            }
            class HomeFacade {
                private final Operation setup;
                private final Operation start;

                HomeFacade(Operation setup, Operation start) {
                    this.setup = setup;
                    this.start = start;
                }

                String watch() {
                    return setup.run() + "; " + start.run();
                }
            }
            HomeFacade facade = new HomeFacade(() -> "sistema preparado", () -> "reproducción iniciada");
            output.println("Un punto de entrada sin ocultar subsistemas: " + facade.watch());
        }
    }

    // Error común: describir un facade que reexpone cada subsistema sin ofrecer una tarea de alto nivel.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            output.println("Error: un facade que expone cada subsistema solo traslada complejidad al cliente"); // Esta línea describe el mal diseño; no inicia un subsistema real.
        }
    }
}