package resumeforge;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import resumeforge.view.MainView;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        MainView mainView = new MainView(stage);
        Scene scene = new Scene(mainView.getRoot(), 1200, 760);

        String css = getClass().getResource("/style.css") != null
                ? getClass().getResource("/style.css").toExternalForm()
                : null;
        if (css != null) scene.getStylesheets().add(css);

        stage.setTitle("ResumeForge  —  Resume Builder");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
