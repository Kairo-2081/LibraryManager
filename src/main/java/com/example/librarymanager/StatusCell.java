package com.example.librarymanager;

import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;

/**
 * Shows a book's status as a small coloured tag instead of plain text:
 * Available (teal), Issued (ochre), "N days remaining" (cobalt), "Overdue by N days" (coral).
 * Colours live in style.css under .tag-*.
 */
public class StatusCell<S> extends TableCell<S, String> {
    private final Label tag = new Label();

    public StatusCell() {
        setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
    }

    @Override
    protected void updateItem(String status, boolean empty) {
        super.updateItem(status, empty);
        if (empty || status == null || status.isBlank()) {
            setGraphic(null);
            setText(null);
            return;
        }
        tag.setText(status);
        tag.getStyleClass().setAll("label", "tag", kindOf(status));
        setText(status); // keeps copy/paste and accessibility text
        setGraphic(tag);
    }

    static String kindOf(String status) {
        String s = status.toLowerCase();
        if (s.startsWith("overdue")) return "tag-overdue";
        if (s.contains("remaining")) return "tag-due";
        if (s.startsWith("issued")) return "tag-issued";
        return "tag-available";
    }
}
