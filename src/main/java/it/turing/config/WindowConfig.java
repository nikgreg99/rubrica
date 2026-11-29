package it.turing.config;

import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;

import javax.swing.*;

public final class WindowConfig {

    private WindowConfig() {
    }

    public static void applyIcon(JFrame window) {
        ImageIcon icon = FontIcon.of(
                FontAwesomeSolid.ADDRESS_BOOK,
                32
        ).toImageIcon();

        window.setIconImage(icon.getImage());
    }

    public static void applyIcon(JDialog window) {
        ImageIcon icon = FontIcon.of(
                FontAwesomeSolid.ADDRESS_BOOK,
                32
        ).toImageIcon();

        window.setIconImage(icon.getImage());
    }
}