package com.casl;

import com.casl.catalog.ConceptCatalog;
import com.casl.cli.ConsoleApp;
import com.casl.cli.ConsoleRenderer;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        new ConsoleApp(ConceptCatalog.defaultCatalog(), new Scanner(System.in), System.out, Path.of("."),
                ConsoleRenderer.colorsEnabledFromEnvironment())
                .run();
    }
}