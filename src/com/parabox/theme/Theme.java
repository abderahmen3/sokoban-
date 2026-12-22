package com.parabox.theme;


public enum Theme {
    DEFAULT("Default"),
    ICE("Ice");

    private final String displayName;

    Theme(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
