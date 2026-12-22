package com.parabox.theme;


public final class IceThemeFactory implements ThemeFactory {
    @Override
    public ThemeAssets createAssets() {
        ThemeAssets defaultAssets = new DefaultThemeFactory().createAssets();
        return new ThemeAssets(
                ThemeResourceLoader.load("/resources/images/ice theme/player.png"),
                ThemeResourceLoader.load("/resources/images/ice theme/box.png"),
                ThemeResourceLoader.load("/resources/images/ice theme/wall.png"),
                defaultAssets.goal());
    }
}
