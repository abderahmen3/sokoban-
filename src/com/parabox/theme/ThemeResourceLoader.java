package com.parabox.theme;


import java.io.IOException;
import java.io.InputStream;
import javafx.scene.image.Image;

final class ThemeResourceLoader {
    private ThemeResourceLoader() {
    }

    static Image load(String path) {
        try (InputStream stream = ThemeResourceLoader.class.getResourceAsStream(path)) {
            if (stream == null) {
                throw new IllegalArgumentException("Theme image not found: " + path);
            }
            return new Image(stream);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load theme image: " + path, e);
        }
    }
}
