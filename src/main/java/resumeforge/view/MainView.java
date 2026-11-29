package resumeforge.view;

import javafx.scene.Parent;
import javafx.scene.control.SplitPane;
import javafx.stage.Stage;
import resumeforge.model.Resume;

public class MainView {
    private final SplitPane root;

    public MainView(Stage stage) {
        Resume resume = new Resume();
        FormPane formPane = new FormPane(resume);
        PreviewPane previewPane = new PreviewPane(resume, stage);

        resume.addListener(previewPane);

        root = new SplitPane();
        root.getStyleClass().add("main-view");
        root.getItems().addAll(formPane.getRoot(), previewPane.getRoot());
        root.setDividerPositions(0.38);
    }

    public Parent getRoot() {
        return root;
    }
}
