package resumeforge.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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
    private final StackPane canvas;
    private final ComboBox<ResumeTemplate> templateCombo;
    private ResumeTemplate currentTemplate;
    private Node currentRenderedNode;

    public PreviewPane(Resume resume, Stage stage) {
        this.resume = resume;
        this.stage = stage;

        List<ResumeTemplate> templates = List.of(new ClassicTemplate(), new ModernTemplate());
        currentTemplate = templates.get(0);

        templateCombo = new ComboBox<>();
        templateCombo.setId("templateCombo");
        templateCombo.getItems().addAll(templates);
        templateCombo.setValue(currentTemplate);
        templateCombo.setConverter(new StringConverter<>() {
            @Override
            public String toString(ResumeTemplate template) {
                return template == null ? "" : template.getName();
            }

            @Override
            public ResumeTemplate fromString(String name) {
                return templates.stream()
                        .filter(template -> template.getName().equals(name))
                        .findFirst()
                        .orElse(null);
            }
        });
        templateCombo.setOnAction(event -> {
            ResumeTemplate selected = templateCombo.getValue();
            if (selected != null) {
                currentTemplate = selected;
                render();
            }
        });

        Button exportButton = new Button("Export PNG");
        exportButton.setId("exportButton");
        exportButton.getStyleClass().add("export-button");
        exportButton.setOnAction(event -> {
            if (validateResume()) {
                ResumeExporter.exportPng(currentRenderedNode, stage);
            }
        });

        Button printButton = new Button("Print / Save PDF");
        printButton.setId("printButton");
        printButton.getStyleClass().add("print-button");
        printButton.setOnAction(event -> {
            if (validateResume()) {
                ResumeExporter.print(currentRenderedNode, stage);
            }
        });

        Label templateLabel = new Label("Template:");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox toolbar = new HBox(10, templateLabel, templateCombo, spacer, exportButton, printButton);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.getStyleClass().add("preview-toolbar");

        scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.getStyleClass().add("preview-scroll");

        canvas = new StackPane();
        canvas.getStyleClass().add("preview-canvas");
        canvas.setPadding(new Insets(28));
        canvas.setAlignment(Pos.TOP_CENTER);
        canvas.setMinWidth(696);
        canvas.setPrefWidth(696);
        scrollPane.setContent(canvas);

        root = new VBox(toolbar, scrollPane);
        root.getStyleClass().add("preview-pane");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        render();
    }

    private void render() {
        currentRenderedNode = currentTemplate.render(resume);
        canvas.getChildren().setAll(currentRenderedNode);
    }

    private boolean validateResume() {
        PersonalInfo info = resume.getInfo();
        String name = info == null ? "" : safe(info.getName());
        if (name.isEmpty()) {
            showAlert("Name is required. Please enter your full name.");
            return false;
        }

        String email = info == null ? "" : safe(info.getEmail());
        if (!validEmail(email)) {
            showAlert("A valid email is required. It must contain '@' and a dot after the '@'.");
            return false;
        }
        return true;
    }

    private boolean validEmail(String email) {
        if (email.isEmpty()) {
            return false;
        }
        for (char character : email.toCharArray()) {
            if (Character.isWhitespace(character)) {
                return false;
            }
        }
        int at = email.indexOf('@');
        int dot = email.indexOf('.', at + 1);
        return at > 0 && at == email.lastIndexOf('@') && dot > at + 1 && dot < email.length() - 1;
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.initOwner(stage);
        alert.setTitle("Resume not ready");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void onChange(Resume updatedResume) {
        if (updatedResume == resume) {
            render();
        }
    }

    public VBox getRoot() {
        return root;
    }
}
