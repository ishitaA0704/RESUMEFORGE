package resumeforge.template;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import resumeforge.model.PersonalInfo;
import resumeforge.model.Resume;
import resumeforge.model.Section;

public class ClassicTemplate implements ResumeTemplate {

    @Override
    public String getName() {
        return "Classic";
    }

    @Override
    public Node render(Resume resume) {
        VBox sheet = new VBox(8);
        sheet.setPrefWidth(640);
        sheet.setMaxWidth(640);
        sheet.setPadding(new Insets(50, 55, 50, 55));
        sheet.setStyle(
            "-fx-background-color: white;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 12, 0, 0, 3);"
        );

        PersonalInfo info = resume.getInfo();
        if (info != null) {
            String name = info.getName() != null ? info.getName() : "";
            Label nameLabel = new Label(name);
            nameLabel.setStyle(
                "-fx-font-size: 26px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #111111;"
            );
            nameLabel.setWrapText(true);
            sheet.getChildren().add(nameLabel);

            StringBuilder contact = new StringBuilder();
            if (notEmpty(info.getEmail())) contact.append(info.getEmail());
            if (notEmpty(info.getPhone())) {
                if (contact.length() > 0) contact.append("  \u2022  ");
                contact.append(info.getPhone());
            }
            if (notEmpty(info.getAddress())) {
                if (contact.length() > 0) contact.append("  \u2022  ");
                contact.append(info.getAddress());
            }
            if (contact.length() > 0) {
                Label cl = new Label(contact.toString());
                cl.setStyle("-fx-text-fill: #555555; -fx-font-size: 12px;");
                sheet.getChildren().add(cl);
            }

            if (notEmpty(info.getSummary())) {
                VBox.setMargin(sheet, new Insets(4, 0, 0, 0));
                Label sl = new Label(info.getSummary());
                sl.setWrapText(true);
                sl.setStyle("-fx-font-style: italic; -fx-text-fill: #444444; -fx-font-size: 12px;");
                sheet.getChildren().add(sl);
            }
        }

        for (Section s : resume.getSections()) {
            Separator sep = new Separator();
            sep.setStyle("-fx-border-color: #aaaaaa;");
            VBox.setMargin(sep, new Insets(4, 0, 2, 0));
            sheet.getChildren().add(sep);

            Label titleLabel = new Label(s.getTitle().toUpperCase());
            titleLabel.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-font-size: 10.5px;" +
                "-fx-text-fill: #111111;" +
                "-fx-letter-spacing: 1.5;"
            );
            sheet.getChildren().add(titleLabel);

            boolean first = true;
            for (String line : s.getLines()) {
                Label ll = new Label(line);
                ll.setWrapText(true);
                if (first) {
                    ll.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #222222;");
                    first = false;
                } else {
                    ll.setStyle("-fx-font-size: 12px; -fx-text-fill: #333333;");
                }
                ll.setPadding(new Insets(0, 0, 0, 10));
                sheet.getChildren().add(ll);
            }
        }

        return sheet;
    }

    private boolean notEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
