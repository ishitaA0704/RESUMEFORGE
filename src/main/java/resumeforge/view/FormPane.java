package resumeforge.view;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import resumeforge.builder.ResumeBuilder;
import resumeforge.model.Education;
import resumeforge.model.Experience;
import resumeforge.model.PersonalInfo;
import resumeforge.model.Project;
import resumeforge.model.Resume;
import resumeforge.model.Section;
import resumeforge.model.Skill;

public class FormPane {
    private final Resume resume;
    private final ScrollPane root;
    private final ListView<Section> sectionList = new ListView<>();
    private boolean loading;

    private TextField nameField;
    private TextField emailField;
    private TextField phoneField;
    private TextField addressField;
    private TextField linkedinField;
    private TextArea summaryField;

    private TextField institutionField;
    private TextField degreeField;
    private TextField studyField;
    private TextField startYearField;
    private TextField endYearField;
    private TextField gpaField;

    private TextField companyField;
    private TextField roleField;
    private TextField startDateField;
    private TextField endDateField;
    private TextArea experienceDescriptionField;

    private TextField projectNameField;
    private TextField technologiesField;
    private TextArea projectDescriptionField;
    private TextField projectLinkField;

    private TextField categoryField;
    private TextField skillsField;

    public FormPane(Resume resume) {
        this.resume = resume;

        VBox content = new VBox(16);
        content.getStyleClass().add("form-content");
        content.setPadding(new Insets(18));

        Label title = new Label("ResumeForge");
        title.getStyleClass().add("app-title");
        Label subtitle = new Label("Fill in your details and watch your resume take shape.");
        subtitle.getStyleClass().add("app-subtitle");
        subtitle.setWrapText(true);

        content.getChildren().addAll(
                title,
                subtitle,
                buildPersonalSection(),
                new Separator(),
                buildAddSection(),
                new Separator(),
                buildSectionListSection()
        );

        Button sampleButton = addButton("Load Sample Resume", event -> loadSample());
        sampleButton.getStyleClass().add("sample-button");
        content.getChildren().add(sampleButton);

        root = new ScrollPane(content);
        root.setFitToWidth(true);
        root.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.getStyleClass().add("form-scroll");

        resume.addListener(updated -> refreshSections());
        refreshSections();
    }

    private Node buildPersonalSection() {
        VBox box = sectionBox("Personal Information");

        nameField = field("Full Name *");
        emailField = field("Email Address *");
        phoneField = field("Phone Number");
        addressField = field("City, Country");
        linkedinField = field("LinkedIn or Portfolio (optional)");
        summaryField = area("Professional Summary", 3);

        bindInfo(nameField, emailField, phoneField, addressField, linkedinField, summaryField);

        box.getChildren().addAll(
                nameField,
                emailField,
                phoneField,
                addressField,
                linkedinField,
                summaryField
        );
        return box;
    }

    private void bindInfo(TextInputControl... controls) {
        for (TextInputControl control : controls) {
            control.textProperty().addListener((observable, oldValue, newValue) -> updateInfo());
        }
    }

    private void updateInfo() {
        if (loading) {
            return;
        }
        resume.setInfo(new PersonalInfo(
                text(nameField),
                text(emailField),
                text(phoneField),
                text(addressField),
                text(linkedinField),
                text(summaryField)
        ));
        emailField.getStyleClass().remove("invalid");
        if (!text(emailField).isEmpty() && !validEmail(text(emailField))) {
            emailField.getStyleClass().add("invalid");
        }
    }

    private Node buildAddSection() {
        VBox box = sectionBox("Add Section Entry");

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(
                buildEducationTab(),
                buildExperienceTab(),
                buildProjectTab(),
                buildSkillTab()
        );

        box.getChildren().add(tabs);
        return box;
    }

    private Tab buildEducationTab() {
        institutionField = field("Institution *");
        degreeField = field("Degree (for example, B.Sc.) *");
        studyField = field("Field of Study");
        startYearField = field("Start Year");
        endYearField = field("End Year");
        gpaField = field("GPA (optional)");

        Button button = addButton("Add Education", event -> addEducation());
        VBox box = entryBox(institutionField, degreeField, studyField, startYearField, endYearField, gpaField, button);
        return new Tab("Education", box);
    }

    private Tab buildExperienceTab() {
        companyField = field("Company *");
        roleField = field("Role or Title *");
        startDateField = field("Start Date");
        endDateField = field("End Date");
        experienceDescriptionField = area("Description", 3);

        Button button = addButton("Add Experience", event -> addExperience());
        VBox box = entryBox(companyField, roleField, startDateField, endDateField, experienceDescriptionField, button);
        return new Tab("Experience", box);
    }

    private Tab buildProjectTab() {
        projectNameField = field("Project Name *");
        technologiesField = field("Technologies Used");
        projectDescriptionField = area("Description", 3);
        projectLinkField = field("Project Link (optional)");

        Button button = addButton("Add Project", event -> addProject());
        VBox box = entryBox(projectNameField, technologiesField, projectDescriptionField, projectLinkField, button);
        return new Tab("Projects", box);
    }

    private Tab buildSkillTab() {
        categoryField = field("Category (for example, Languages) *");
        skillsField = field("Skills (comma-separated) *");

        Button button = addButton("Add Skill Group", event -> addSkill());
        VBox box = entryBox(categoryField, skillsField, button);
        return new Tab("Skills", box);
    }

    private Node buildSectionListSection() {
        VBox box = sectionBox("Resume Sections");
        Label hint = new Label("Select an entry to move or delete it.");
        hint.getStyleClass().add("field-hint");

        sectionList.setPrefHeight(180);
        sectionList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Section section, boolean empty) {
                super.updateItem(section, empty);
                if (empty || section == null) {
                    setText(null);
                    return;
                }
                String firstLine = section.getLines().isEmpty() ? "" : section.getLines().get(0);
                setText(firstLine.isEmpty() ? section.getTitle() : section.getTitle() + " - " + firstLine);
            }
        });

        Button upButton = new Button("Up");
        Button downButton = new Button("Down");
        Button deleteButton = new Button("Delete");
        upButton.getStyleClass().add("secondary-button");
        downButton.getStyleClass().add("secondary-button");
        deleteButton.getStyleClass().add("danger-button");

        upButton.setOnAction(event -> moveSelectedSection(-1));
        downButton.setOnAction(event -> moveSelectedSection(1));
        deleteButton.setOnAction(event -> {
            Section selected = sectionList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                resume.removeSection(selected);
            }
        });

        HBox controls = new HBox(8, upButton, downButton, deleteButton);
        box.getChildren().addAll(hint, sectionList, controls);
        return box;
    }

    private void moveSelectedSection(int offset) {
        int index = sectionList.getSelectionModel().getSelectedIndex();
        int target = index + offset;
        if (index >= 0 && target >= 0 && target < resume.getSections().size()) {
            Section selected = sectionList.getSelectionModel().getSelectedItem();
            resume.moveSection(index, target);
            sectionList.getSelectionModel().select(selected);
        }
    }

    private void refreshSections() {
        Section selected = sectionList.getSelectionModel().getSelectedItem();
        sectionList.getItems().setAll(resume.getSections());
        if (selected != null) {
            sectionList.getSelectionModel().select(selected);
        }
    }

    private void addEducation() {
        if (text(institutionField).isEmpty() || text(degreeField).isEmpty()) {
            alert("Institution and Degree are required.");
            return;
        }
        resume.addSection(new Education(
                text(institutionField),
                text(degreeField),
                text(studyField),
                text(startYearField),
                text(endYearField),
                text(gpaField)
        ));
        clear(institutionField, degreeField, studyField, startYearField, endYearField, gpaField);
    }

    private void addExperience() {
        if (text(companyField).isEmpty() || text(roleField).isEmpty()) {
            alert("Company and Role are required.");
            return;
        }
        resume.addSection(new Experience(
                text(companyField),
                text(roleField),
                text(startDateField),
                text(endDateField),
                text(experienceDescriptionField)
        ));
        clear(companyField, roleField, startDateField, endDateField, experienceDescriptionField);
    }

    private void addProject() {
        if (text(projectNameField).isEmpty()) {
            alert("Project Name is required.");
            return;
        }
        resume.addSection(new Project(
                text(projectNameField),
                text(technologiesField),
                text(projectDescriptionField),
                text(projectLinkField)
        ));
        clear(projectNameField, technologiesField, projectDescriptionField, projectLinkField);
    }

    private void addSkill() {
        if (text(categoryField).isEmpty() || text(skillsField).isEmpty()) {
            alert("Category and Skills are required.");
            return;
        }
        resume.addSection(new Skill(text(categoryField), text(skillsField)));
        clear(categoryField, skillsField);
    }

    private void loadSample() {
        Resume sample = new ResumeBuilder()
                .setInfo(new PersonalInfo(
                        "Alice Johnson",
                        "alice.johnson@example.com",
                        "+1 (555) 010-2048",
                        "New York, NY",
                        "linkedin.com/in/alicejohnson",
                        "Software engineer with 4+ years of experience building reliable Java applications and thoughtful user experiences."
                ))
                .addSection(new Education(
                        "State University", "Bachelor of Science", "Computer Science",
                        "2018", "2022", "3.8"
                ))
                .addSection(new Experience(
                        "Tech Corp", "Software Engineer", "Jun 2022", "Present",
                        "Built Java microservices serving more than one million requests per day.\nImproved application performance by 35% through profiling and query optimization."
                ))
                .addSection(new Experience(
                        "Bright Labs", "Java Developer Intern", "Jun 2021", "Dec 2021",
                        "Added validated workflows to a customer portal and automated regression tests."
                ))
                .addSection(new Project(
                        "ResumeForge", "Java, JavaFX",
                        "A desktop resume builder with live preview, templates, PNG export, and PDF printing.",
                        "github.com/alice/resumeforge"
                ))
                .addSection(new Project(
                        "Analytics Dashboard", "Java, SQL, JavaFX",
                        "Designed an operational dashboard with interactive charts and scheduled reports.",
                        "github.com/alice/analytics-dashboard"
                ))
                .addSection(new Skill("Languages", "Java, SQL, JavaScript, Python"))
                .addSection(new Skill("Tools", "JavaFX, Git, Maven, Docker, JUnit"))
                .build();

        loading = true;
        nameField.setText(sample.getInfo().getName());
        emailField.setText(sample.getInfo().getEmail());
        phoneField.setText(sample.getInfo().getPhone());
        addressField.setText(sample.getInfo().getAddress());
        linkedinField.setText(sample.getInfo().getLinkedin());
        summaryField.setText(sample.getInfo().getSummary());
        loading = false;
        emailField.getStyleClass().remove("invalid");

        resume.setInfo(sample.getInfo());
        resume.setSections(sample.getSections());
    }

    private VBox sectionBox(String title) {
        VBox box = new VBox(8);
        box.getStyleClass().add("form-section");
        Label label = new Label(title);
        label.getStyleClass().add("form-header");
        box.getChildren().add(label);
        return box;
    }

    private VBox entryBox(Node... nodes) {
        VBox box = new VBox(8);
        box.getStyleClass().add("entry-form");
        box.setPadding(new Insets(12));
        box.getChildren().addAll(nodes);
        return box;
    }

    private Button addButton(String text, EventHandler<ActionEvent> handler) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(handler);
        return button;
    }

    private TextField field(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        return field;
    }

    private TextArea area(String prompt, int rows) {
        TextArea area = new TextArea();
        area.setPromptText(prompt);
        area.setPrefRowCount(rows);
        area.setWrapText(true);
        return area;
    }

    private String text(TextInputControl control) {
        return control.getText() == null ? "" : control.getText().trim();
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

    private void clear(TextInputControl... controls) {
        for (TextInputControl control : controls) {
            control.clear();
        }
    }

    private void alert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Check your entry");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Parent getRoot() {
        return root;
    }
}
