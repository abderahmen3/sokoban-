package com.parabox.factory;


import java.nio.file.Path;

public record LevelEntry(int number, Path path) {
    @Override
    public String toString() {
        return "Level " + number;
    }
}
