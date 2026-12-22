package com.parabox.theme;


public final class DefaultThemeFactory implements ThemeFactory {
    @Override
    public ThemeAssets createAssets() {
        return new ThemeAssets(
                ThemeResourceLoader.load("/resources/images/default theme/PLAYER.png"),
                ThemeResourceLoader.load("/resources/images/default theme/BOX.png"),
                ThemeResourceLoader.load("/resources/images/default theme/WALL.png"),
                ThemeResourceLoader.load("/resources/images/default theme/GOAL.png"));
    }
}
