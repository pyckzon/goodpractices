package com.casl.catalog;

public enum Perspective {
    JR("Jr"),
    SENIOR("Senior"),
    COMMON_MISTAKE("Error común");

    private final String label;

    Perspective(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}