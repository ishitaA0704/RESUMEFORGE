package resumeforge.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import resumeforge.export.ResumeExporter;
import resumeforge.model.PersonalInfo;
import resumeforge.model.Resume;
import resumeforge.observer.ResumeListener;
import resumeforge.template.ClassicTemplate;
import resumeforge.template.ModernTemplate;
import resumeforge.template.ResumeTemplate;

import java.util.List;

public class PreviewPane implements ResumeListener {

    private final Resume resume;
    private final Stage stage;
    private final VBox root;
    private final ScrollPane scrollPane;
    private final ComboBox<ResumeTemplate> templateCombo;
    private ResumeTemplate currentTemplate;
    private Node currentRenderedNode;

    public PreviewPane(Resume resume, Stage stage) {
        this.resume = resume;
        this.stage = stage;

        List<ResumeTemplate> templates = List.of(new ClassicTemplate(), new ModernTemplate());
        currentTemplate = templates.get(0);

        templateCombo = new ComboBox<>();
        templateCombo.getItems().addAll(templates);
        templateCombo.setValue(currentTemplate);
        templateCombo.setConverter(new StringConverter<ResumeTemplate>() {
            @Override
            public String toString(ResumeTemplate t) {
                return t != null ? t.getName() : "";
            }
            @Override
            public ResumeTemplate fromString(String s) {
                return null;
            }
        });
        templateCombo.setOnAction(e -> {
            currentTemplate = templateCombo.getValue();
            render();
        });

        Button exportBtn = new Button("Export PNG");
        exportBtn.getStyleClass().add("export-btn");
        exportBtn.setOnAction(e -> {
            if (!validateResume()) return;
            ResumeExporter.exportPng(currentRenderedNode, stage);
        });

        Button printBtn = new Button("Print / PDF");
        printBtn.getStyleClass().add("print-btn");
        printBtn.setOnAction(e -> {
            if (!validateResume()) return;
            ResumeExporter.print(currentTemplate.render(resume), stage);
        });

        Label tLabel = new Label("Template:");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox toolbar = new HBox(10, tLabel, templateCombo, spacer, exportBtn, printBtn);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.getStyleClass().add("preview-toolbar");

        scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("preview-scroll");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        root = new VBox(toolbar, scrollPane);

        render();
    }

    private void render() {
        currentRenderedNode = currentTemplate.render(resume);
        VBox wrapper = new VBox(currentRenderedNode);
        wrapper.setAlignment(Pos.TOP_CENTER);
        wrapper.setPadding(new Insets(25));
        wrapper.setStyle("-fx-background-color: #d0d7de;");
        scrollPane.setContent(wrapper);
    }

    private boolean validateResume() {
        PersonalInfo info = resume.getInfo();
        if (info == null || info.getName() == null || info.getName().trim().isEmpty()) {
            showAlert("Name is required. Please fill in the Name field.");
            return false;
        }
        String email = info.getEmail();
        if (email != null && !email.trim().isEmpty()) {
            if (!email.contains("@") || !email.contains(".")) {
                showAlert("Invalid email format. Email must contain '@' and '.'");
                return false;
            }
        }
        return true;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @Override
    public void onChange(Resume r) {
        render();
    }

    public VBox getRoot() {
        return root;
    }
}
