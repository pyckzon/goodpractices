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

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Image target = new RealImage("privado.jpg");
            boolean authorized = false;
            output.println("Error: cliente puede omitir el control y acceder al objeto = " + target.display()
                    + " (autorizado=" + authorized + ")");
        }
    }
}