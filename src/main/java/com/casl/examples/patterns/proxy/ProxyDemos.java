package com.casl.examples.patterns.proxy;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class ProxyDemos {
    private interface Image {
        String display();
    }

    private static final class RealImage implements Image {
        private final String file;

        private RealImage(String file) {
            this.file = file;
        }

        public String display() {
            return "imagen mostrada: " + file;
        }
    }

    private ProxyDemos() {
    }

    // Jr: el proxy demora la creación de RealImage hasta la primera llamada a display().
    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class LazyImageProxy implements Image {
                private final String file;
                private RealImage image;

                LazyImageProxy(String file) {
                    this.file = file;
                }

                public String display() {
                    if (image == null) {
                        image = new RealImage(file);
                    }
                    return image.display();
                }
            }
            output.println(new LazyImageProxy("foto.jpg").display());
        }
    }

    // Senior controla el acceso conservando la interfaz Image; el booleano solo simplifica esta demo.
    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class AccessProxy implements Image {
                private final Image target;
                private final boolean authorized;

                AccessProxy(Image target, boolean authorized) {
                    this.target = target;
                    this.authorized = authorized;
                }

                public String display() {
                    return authorized ? target.display() : "acceso denegado";
                }
            }
            output.println("Control en el proxy: " + new AccessProxy(new RealImage("foto.jpg"), false).display());
        }
    }

    // Error común: si el consumidor puede obtener el objeto real, puede saltarse cualquier control del proxy.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Image target = new RealImage("privado.jpg");
            boolean authorized = false;
            output.println("Error: cliente puede omitir el control y acceder al objeto = " + target.display() // Línea del error: se llama al objeto real, no al proxy.
                    + " (autorizado=" + authorized + ")");
        }
    }
}