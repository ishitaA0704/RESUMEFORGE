package resumeforge.template;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import resumeforge.model.PersonalInfo;
import resumeforge.model.Resume;
import resumeforge.model.Section;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ModernTemplate implements ResumeTemplate {

    @Override
    public String getName() {
        return "Modern";
    }

    @Override
    public Node render(Resume resume) {
        VBox sheet = new VBox(0);
        sheet.getStyleClass().addAll("resume-sheet", "modern-sheet");
        sheet.setMinWidth(640);
        sheet.setPrefWidth(640);
        sheet.setMaxWidth(640);

        VBox header = new VBox(7);
        header.getStyleClass().add("modern-header");

        PersonalInfo info = resume.getInfo();
        if (info != null) {
            String name = notEmpty(info.getName()) ? info.getName().trim() : "Your Name";
            header.getChildren().add(label(name, "modern-name", true));

            String contact = contactText(info);
            if (!contact.isEmpty()) {
                header.getChildren().add(label(contact, "modern-contact", true));
            }

            if (notEmpty(info.getSummary())) {
                header.getChildren().add(label(info.getSummary().trim(), "modern-summary", true));
            }
        }

        VBox body = new VBox(18);
        body.getStyleClass().add("modern-body");

        for (Section section : resume.getSections()) {
            VBox block = new VBox(5);
            block.getStyleClass().add("modern-section");

            HBox titleRow = new HBox(10);
            titleRow.setAlignment(Pos.CENTER_LEFT);
            titleRow.getStyleClass().add("modern-title-row");

            Region bar = new Region();
            bar.setPrefWidth(4);
            bar.setPrefHeight(20);
            bar.getStyleClass().add("modern-title-bar");

            String title = section.getTitle() == null ? "" : section.getTitle().trim().toUpperCase(Locale.ROOT);
            Label titleLabel = label(title, "resume-section-title modern-title", true);

            Region line = new Region();
            line.getStyleClass().add("modern-title-line");
            HBox.setHgrow(line, Priority.ALWAYS);

            titleRow.getChildren().addAll(bar, titleLabel, line);
            block.getChildren().add(titleRow);

            List<String> lines = section.getLines();
            for (int i = 0; i < lines.size(); i++) {
                String style = i == 0 ? "resume-line resume-line-primary modern-line modern-line-primary" : "resume-line modern-line";
                block.getChildren().add(label(lines.get(i), style, true));
            }

            body.getChildren().add(block);
        }

        sheet.getChildren().addAll(header, body);
        return sheet;
    }

    private Label label(String text, String style, boolean wrap) {
        Label label = new Label(text);
        label.getStyleClass().add(style);
        label.setWrapText(wrap);
        return label;
    }

    private String contactText(PersonalInfo info) {
        List<String> parts = new ArrayList<>();
        if (notEmpty(info.getEmail())) parts.add(info.getEmail().trim());
        if (notEmpty(info.getPhone())) parts.add(info.getPhone().trim());
        if (notEmpty(info.getAddress())) parts.add(info.getAddress().trim());
        if (notEmpty(info.getLinkedin())) parts.add(info.getLinkedin().trim());
        return String.join("   |   ", parts);
    }

    private boolean notEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
