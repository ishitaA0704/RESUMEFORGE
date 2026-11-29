package resumeforge.view;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import resumeforge.model.*;

public class FormPane {

    private final Resume resume;
    private ScrollPane root;
    private ListView<Section> sectionList;
    private boolean isLoading = false;

    private TextField nameField, emailField, phoneField, addressField, summaryField;
    private TextField eduInst, eduDegree, eduField, eduStart, eduEnd, eduGpa;
    private TextField expCompany, expRole, expStart, expEnd, expDesc;
    private TextField projName, projTech, projDesc, projLink;
    private TextField skillCat, skillItems;

    public FormPane(Resume resume) {
        this.resume = resume;

        VBox content = new VBox(12);
        content.setPadding(new Insets(15));

        content.getChildren().addAll(
                buildPersonalSection(),
                new Separator(),
                buildAddSection(),
                new Separator(),
                buildSectionListSection()
        );

        Button sampleBtn = new Button("\u2b07 Load Sample Resume");
        sampleBtn.setMaxWidth(Double.MAX_VALUE);
        sampleBtn.getStyleClass().add("sample-btn");
        sampleBtn.setOnAction(e -> loadSample());
        content.getChildren().add(sampleBtn);

        resume.addListener(r -> sectionList.getItems().setAll(r.getSections()));

        root = new ScrollPane(content);
        root.setFitToWidth(true);
        root.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.getStyleClass().add("form-scroll");
    }

    private Node buildPersonalSection() {
        VBox box = new VBox(7);

        Label header = new Label("Personal Information");
        header.getStyleClass().add("form-header");

        nameField = new TextField();
        nameField.setPromptText("Full Name *");
        emailField = new TextField();
        emailField.setPromptText("Email Address *");
        phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        addressField = new TextField();
        addressField.setPromptText("City, Country");
        summaryField = new TextField();
        summaryField.setPromptText("Professional Summary");

        nameField.textProperty().addListener((o, old, v) -> updateInfo());
        emailField.textProperty().addListener((o, old, v) -> updateInfo());
        phoneField.textProperty().addListener((o, old, v) -> updateInfo());
        addressField.textProperty().addListener((o, old, v) -> updateInfo());
        summaryField.textProperty().addListener((o, old, v) -> updateInfo());

        box.getChildren().addAll(header, nameField, emailField, phoneField, addressField, summaryField);
        return box;
    }

    private void updateInfo() {
        if (isLoading) return;
        PersonalInfo info = new PersonalInfo();
        info.setName(nameField.getText());
        info.setEmail(emailField.getText());
        info.setPhone(phoneField.getText());
        info.setAddress(addressField.getText());
        info.setSummary(summaryField.getText());
        resume.setInfo(info);
        resume.notifyChange();
    }

    private Node buildAddSection() {
        VBox box = new VBox(7);

        Label header = new Label("Add Section Entry");
        header.getStyleClass().add("form-header");

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(buildEduTab(), buildExpTab(), buildProjTab(), buildSkillTab());

        box.getChildren().addAll(header, tabs);
        return box;
    }

    private Tab buildEduTab() {
        eduInst = field("Institution *");
        eduDegree = field("Degree (e.g. B.Sc.) *");
        eduField = field("Field of Study");
        eduStart = field("Start Year");
        eduEnd = field("End Year");
        eduGpa = field("GPA (optional)");

        Button btn = new Button("+ Add Education");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setOnAction(e -> addEducation());

        VBox box = new VBox(6, eduInst, eduDegree, eduField, eduStart, eduEnd, eduGpa, btn);
        box.setPadding(new Insets(10));
        return new Tab("Education", box);
    }

    private Tab buildExpTab() {
        expCompany = field("Company *");
        expRole = field("Role / Title *");
        expStart = field("Start Date");
        expEnd = field("End Date");
        expDesc = field("Description");

        Button btn = new Button("+ Add Experience");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setOnAction(e -> addExperience());

        VBox box = new VBox(6, expCompany, expRole, expStart, expEnd, expDesc, btn);
        box.setPadding(new Insets(10));
        return new Tab("Experience", box);
    }

    private Tab buildProjTab() {
        projName = field("Project Name *");
        projTech = field("Technologies Used");
        projDesc = field("Description");
        projLink = field("Link (optional)");

        Button btn = new Button("+ Add Project");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setOnAction(e -> addProject());

        VBox box = new VBox(6, projName, projTech, projDesc, projLink, btn);
        box.setPadding(new Insets(10));
        return new Tab("Projects", box);
    }

    private Tab buildSkillTab() {
        skillCat = field("Category (e.g. Languages) *");
        skillItems = field("Skills (comma-separated) *");

        Button btn = new Button("+ Add Skill Group");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setOnAction(e -> addSkill());

        VBox box = new VBox(6, skillCat, skillItems, btn);
        box.setPadding(new Insets(10));
        return new Tab("Skills", box);
    }

    private Node buildSectionListSection() {
        VBox box = new VBox(8);

        Label header = new Label("Resume Sections  (select to reorder or delete)");
        header.getStyleClass().add("form-header");

        sectionList = new ListView<>();
        sectionList.setPrefHeight(165);
        sectionList.setCellFactory(lv -> new ListCell<Section>() {
            @Override
            protected void updateItem(Section s, boolean empty) {
                super.updateItem(s, empty);
                if (empty || s == null) {
                    setText(null);
                } else {
                    setText("[" + s.getTitle() + "]  " + s.getLines().get(0));
                }
            }
        });

        Button upBtn = new Button("\u25b2  Up");
        Button downBtn = new Button("\u25bc  Down");
        Button delBtn = new Button("Delete");

        upBtn.setOnAction(e -> {
            int idx = sectionList.getSelectionModel().getSelectedIndex();
            if (idx > 0) {
                resume.moveSection(idx, idx - 1);
                sectionList.getSelectionModel().select(idx - 1);
            }
        });

        downBtn.setOnAction(e -> {
            int idx = sectionList.getSelectionModel().getSelectedIndex();
            if (idx >= 0 && idx < resume.getSections().size() - 1) {
                resume.moveSection(idx, idx + 1);
                sectionList.getSelectionModel().select(idx + 1);
            }
        });

        delBtn.setOnAction(e -> {
            Section s = sectionList.getSelectionModel().getSelectedItem();
            if (s != null) resume.removeSection(s);
        });

        HBox controls = new HBox(8, upBtn, downBtn, delBtn);
        box.getChildren().addAll(header, sectionList, controls);
        return box;
    }

    private void addEducation() {
        if (blank(eduInst.getText()) || blank(eduDegree.getText())) {
            alert("Institution and Degree are required.");
            return;
        }
        resume.addSection(new Education(
                eduInst.getText(), eduDegree.getText(), eduField.getText(),
                eduStart.getText(), eduEnd.getText(), eduGpa.getText()));
        clear(eduInst, eduDegree, eduField, eduStart, eduEnd, eduGpa);
    }

    private void addExperience() {
        if (blank(expCompany.getText()) || blank(expRole.getText())) {
            alert("Company and Role are required.");
            return;
        }
        resume.addSection(new Experience(
                expCompany.getText(), expRole.getText(),
                expStart.getText(), expEnd.getText(), expDesc.getText()));
        clear(expCompany, expRole, expStart, expEnd, expDesc);
    }

    private void addProject() {
        if (blank(projName.getText())) {
            alert("Project Name is required.");
            return;
        }
        resume.addSection(new Project(
                projName.getText(), projTech.getText(),
                projDesc.getText(), projLink.getText()));
        clear(projName, projTech, projDesc, projLink);
    }

    private void addSkill() {
        if (blank(skillCat.getText()) || blank(skillItems.getText())) {
            alert("Category and skills are required.");
            return;
        }
        resume.addSection(new Skill(skillCat.getText(), skillItems.getText()));
        clear(skillCat, skillItems);
    }

    private void loadSample() {
        isLoading = true;
        nameField.setText("Alice Johnson");
        emailField.setText("alice@example.com");
        phoneField.setText("+1-555-0100");
        addressField.setText("New York, NY");
        summaryField.setText("Passionate software engineer with 3+ years of experience building scalable Java applications.");
        isLoading = false;
        updateInfo();

        resume.getSections().clear();
        resume.addSection(new Education("State University", "Bachelor of Science",
                "Computer Science", "2018", "2022", "3.8"));
        resume.addSection(new Experience("Tech Corp", "Software Engineer",
                "June 2022", "Present", "Built microservices handling 1 M+ requests per day."));
        resume.addSection(new Project("ResumeForge", "JavaFX, Maven",
                "A desktop resume builder with live preview and PDF export.", "github.com/alice/resumeforge"));
        resume.addSection(new Skill("Languages", "Java, Python, JavaScript, SQL"));
        resume.addSection(new Skill("Tools", "Git, Docker, Maven, IntelliJ IDEA"));
    }

    private TextField field(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        return tf;
    }

    private boolean blank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private void alert(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void clear(TextField... fields) {
        for (TextField f : fields) f.clear();
    }

    public Parent getRoot() {
        return root;
    }
}
