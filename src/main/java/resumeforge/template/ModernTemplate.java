package resumeforge.template;

import javafx.geometry.Insets;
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

public class ModernTemplate implements ResumeTemplate {

    private static final String ACCENT = "#1e3a8a";
    private static final String ACCENT_LIGHT = "#3b82f6";

    @Override
    public String getName() {
        return "Modern";
    }

    @Override
    public Node render(Resume resume) {
        VBox sheet = new VBox();
        sheet.setPrefWidth(640);
        sheet.setMaxWidth(640);
        sheet.setStyle(
            "-fx-background-color: white;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 12, 0, 0, 3);"
        );

        VBox header = new VBox(6);
        header.setPadding(new Insets(38, 50, 38, 50));
        header.setStyle("-fx-background-color: " + ACCENT + ";");

        PersonalInfo info = resume.getInfo();
        if (info != null) {
            String name = info.getName() != null ? info.getName() : "";
            Label nameLabel = new Label(name);
            nameLabel.setStyle(
                "-fx-font-size: 28px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
            );
            nameLabel.setWrapText(true);
            header.getChildren().add(nameLabel);

            StringBuilder contact = new StringBuilder();
            if (notEmpty(info.getEmail())) contact.append(info.getEmail());
            if (notEmpty(info.getPhone())) {
                if (contact.length() > 0) contact.append("   \u007c   ");
                contact.append(info.getPhone());
            }
            if (notEmpty(info.getAddress())) {
                if (contact.length() > 0) contact.append("   \u007c   ");
                contact.append(info.getAddress());
            }
            if (contact.length() > 0) {
                Label cl = new Label(contact.toString());
                cl.setStyle("-fx-text-fill: #93c5fd; -fx-font-size: 12px;");
                header.getChildren().add(cl);
            }

            if (notEmpty(info.getSummary())) {
                Label sl = new Label(info.getSummary());
                sl.setWrapText(true);
                sl.setStyle("-fx-text-fill: #dbeafe; -fx-font-size: 12px;");
                header.getChildren().add(sl);
            }
        }

        VBox body = new VBox(18);
        body.setPadding(new Insets(30, 50, 45, 50));

        for (Section s : resume.getSections()) {
            VBox sectionBox = new VBox(5);

            HBox titleRow = new HBox(10);
            titleRow.setAlignment(Pos.CENTER_LEFT);

            Region bar = new Region();
            bar.setPrefWidth(4);
            bar.setPrefHeight(20);
            bar.setStyle("-fx-background-color: " + ACCENT_LIGHT + "; -fx-background-radius: 2;");

            Label titleLabel = new Label(s.getTitle().toUpperCase());
            titleLabel.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-font-size: 11px;" +
                "-fx-text-fill: " + ACCENT + ";" +
                "-fx-letter-spacing: 1.5;"
            );

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Region line = new Region();
            line.setPrefHeight(1);
            line.setStyle("-fx-background-color: #e2e8f0;");
            HBox.setHgrow(line, Priority.ALWAYS);

            titleRow.getChildren().addAll(bar, titleLabel, spacer, line);
            sectionBox.getChildren().add(titleRow);

            boolean first = true;
            for (String ln : s.getLines()) {
                Label ll = new Label(ln);
                ll.setWrapText(true);
                ll.setPadding(new Insets(0, 0, 0, 14));
                if (first) {
                    ll.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");
                    first = false;
                } else {
                    ll.setStyle("-fx-font-size: 12px; -fx-text-fill: #475569;");
                }
                sectionBox.getChildren().add(ll);
            }

            body.getChildren().add(sectionBox);
        }

        sheet.getChildren().addAll(header, body);
        return sheet;
    }

    private boolean notEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
