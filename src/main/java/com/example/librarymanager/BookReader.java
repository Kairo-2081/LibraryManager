package com.example.librarymanager;

import javafx.application.HostServices;
import javafx.concurrent.Worker;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

import java.util.regex.Pattern;

/**
 * Opens a book's page from the dashboard's suggestions.
 *
 * On a computer it opens in the system browser through JavaFX's HostServices. The old code
 * used java.awt.Desktop, which from a JavaFX app often does nothing at all (no supported
 * desktop on Linux and WSL, a silent failure on the JavaFX thread elsewhere).
 *
 * When the app is streamed by LiveNiro's Run live (LN_LIVE=1), a system browser would open on
 * the server, not on the visitor's screen, so the page opens in a window inside the app.
 * Some sites answer an embedded browser with a "are you human" check; the window then says
 * so instead of showing that page.
 */
public final class BookReader {
    /** Set by HelloApplication at start-up. */
    static HostServices hostServices;

    private static final Pattern BLOCKED = Pattern.compile(
            "just a moment|human verification|attention required|access denied|page not found|not found",
            Pattern.CASE_INSENSITIVE);

    private BookReader() { }

    public static void open(String title, String author, String url) {
        boolean streamed = "1".equals(System.getenv("LN_LIVE"));
        if (!streamed && hostServices != null) {
            try {
                hostServices.showDocument(url);
                return;
            } catch (RuntimeException e) {
                System.out.println("Couldn't open the browser, showing the page in the app: " + e.getMessage());
            }
        }
        openInApp(title, author, url, !streamed && hostServices != null);
    }

    private static void openInApp(String title, String author, String url, boolean canUseBrowser) {
        WebView web = new WebView();
        web.getEngine().load(url);

        Label name = new Label(title);
        name.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label by = new Label(author);
        by.setStyle("-fx-font-size: 13px; -fx-text-fill: #CBEFEB;");
        VBox heading = new VBox(2, name, by);

        Button browser = new Button("Open in browser");
        browser.setStyle("-fx-background-color: white; -fx-text-fill: #00524D; -fx-font-weight: bold;"
                + " -fx-background-radius: 16; -fx-padding: 6 16; -fx-cursor: hand;");
        browser.setOnAction(e -> hostServices.showDocument(url));
        browser.setVisible(canUseBrowser);

        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        HBox bar = new HBox(12, heading, gap, browser);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(12, 16, 12, 16));
        bar.setStyle("-fx-background-color: linear-gradient(to right, #48A89A, #00524D);");

        // Shown while the page loads, and instead of it when it can't be shown
        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setMaxSize(48, 48);
        Label status = new Label("Opening " + title + "...");
        status.setStyle("-fx-font-size: 14px; -fx-text-fill: #00524D;");
        status.setWrapText(true);
        status.setMaxWidth(440);
        VBox cover = new VBox(14, spinner, status);
        cover.setAlignment(Pos.CENTER);
        cover.setStyle("-fx-background-color: #F4FBFA;");

        Runnable cantShow = () -> {
            spinner.setVisible(false);
            spinner.setManaged(false);
            status.setText("The book's site doesn't open inside the app right now"
                    + (canUseBrowser ? ". Use Open in browser to read it there." : ". Try again later."));
            cover.setVisible(true);
        };
        web.getEngine().getLoadWorker().stateProperty().addListener((obs, old, state) -> {
            if (state == Worker.State.SUCCEEDED) {
                String pageTitle = web.getEngine().getTitle();
                if (pageTitle != null && BLOCKED.matcher(pageTitle).find()) cantShow.run();
                else cover.setVisible(false);
            } else if (state == Worker.State.FAILED) {
                cantShow.run();
            }
        });

        BorderPane root = new BorderPane(new StackPane(web, cover));
        root.setTop(bar);

        Stage stage = new Stage();
        stage.setTitle(title + " - Bookverse");
        stage.setScene(new Scene(root, 960, 620));
        stage.setOnHidden(e -> web.getEngine().load(null));   // stop the page and free memory
        stage.show();
    }
}
