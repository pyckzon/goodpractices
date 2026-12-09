package com.casl.examples.patterns.composite;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public final class CompositeDemos {
    private interface Node {
        int cost();
    }

    private record Item(int cost) implements Node {
    }

    private static final class Group implements Node {
        private final List<Node> children = new ArrayList<>();

        void add(Node child) {
            children.add(child);
        }

        public int cost() {
            return children.stream().mapToInt(Node::cost).sum();
        }
    }

    private CompositeDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Group order = new Group();
            order.add(new Item(10));
            order.add(new Item(15));
            output.println("Hoja y grupo comparten operación: total=" + order.cost());
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Group root = new Group();
            Group nested = new Group();
            nested.add(new Item(10));
            nested.add(new Item(15));
            root.add(nested);
            root.add(new Item(5));
            output.println("Árbol recursivo uniforme: total=" + root.cost());
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            Node node = new Item(10);
            int total;
            if (node instanceof Item item) {
                total = item.cost();
            } else {
                total = 0;
            }
            output.println("Error: el cliente pregunta por el tipo concreto = " + total);
        }
    }
}