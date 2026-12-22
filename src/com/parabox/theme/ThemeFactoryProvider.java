package com.parabox.theme;


public final class ThemeFactoryProvider {
    private ThemeFactoryProvider() {
    }

    public static ThemeFactory forTheme(Theme theme) {
        return switch (theme) {
            case DEFAULT -> new DefaultThemeFactory();
            case ICE -> new IceThemeFactory();
        };
    }
}
