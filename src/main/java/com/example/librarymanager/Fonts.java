package com.example.librarymanager;

import javafx.scene.text.Font;

import java.io.InputStream;

/**
 * Loads the two typefaces bundled with the app, so every screen looks the same
 * on Windows, macOS and Linux whether or not the fonts are installed.
 * Instrument Serif sets page titles; IBM Plex Sans sets everything else.
 * Only Regular and Bold of Plex are bundled: the Medium and SemiBold files register
 * under different family names on each platform, so CSS weights would not find them.
 * Both are under the SIL Open Font License (see resources/.../fonts).
 */
public final class Fonts {
    private static final String[] FILES = {
            "InstrumentSerif-Regular.ttf",
            "InstrumentSerif-Italic.ttf",
            "IBMPlexSans-Regular.ttf",
            "IBMPlexSans-Bold.ttf",
    };
    private static boolean loaded;

    private Fonts() { }

    /** Call once before the first FXML is loaded. Safe to call again. */
    public static synchronized void load() {
        if (loaded) return;
        for (String file : FILES) {
            try (InputStream in = Fonts.class.getResourceAsStream("fonts/" + file)) {
                if (in == null || Font.loadFont(in, 13) == null) {
                    System.err.println("BookVerse: could not load font " + file);
                }
            } catch (Exception e) {
                System.err.println("BookVerse: could not load font " + file + ": " + e.getMessage());
            }
        }
        loaded = true;
    }
}
