import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Worker;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class WebCheck extends Application {
    static final String[] URLS = System.getenv("OL_URLS").split(",");
    int i = 0;
    public void start(Stage stage) {
        WebView web = new WebView();
        stage.setScene(new Scene(web, 960, 560)); stage.show();
        web.getEngine().getLoadWorker().stateProperty().addListener((o, a, s) -> {
            if (s == Worker.State.SUCCEEDED || s == Worker.State.FAILED) {
                new Thread(() -> { try { Thread.sleep(8000); } catch (Exception e) {}
                    Platform.runLater(() -> {
                        Object info = web.getEngine().executeScript("document.title + ' | ' + document.images.length + ' images, ' + document.querySelectorAll('canvas').length + ' canvases, ' + (document.querySelector('.work-title, h1') ? document.querySelector('.work-title, h1').innerText : 'no h1') + ' | body text ' + (document.body ? document.body.innerText.length : 0)");
                        System.out.println("CHECK " + (i + 1) + " " + s + " | " + info);
                        i++;
                        if (i < URLS.length) web.getEngine().load(URLS[i]); else Platform.exit();
                    }); }).start();
            }
        });
        web.getEngine().load(URLS[0]);
    }
}
