package resumeforge.template;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import resumeforge.model.PersonalInfo;
import resumeforge.model.Resume;
import resumeforge.model.Section;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ClassicTemplate implements ResumeTemplate {

    @Override
    public String getName() {
        return "Classic";
    }

    @Override
    public Node render(Resume resume) {
        VBox sheet = new VBox(7);
        sheet.getStyleClass().addAll("resume-sheet", "classic-sheet");
        sheet.setMinWidth(640);
        sheet.setPrefWidth(640);
        sheet.setMaxWidth(640);

        PersonalInfo info = resume.getInfo();
        if (info != null) {
            VBox header = new VBox(8);
            header.getStyleClass().add("classic-header");

            String name = notEmpty(info.getName()) ? info.getName().trim() : "Your Name";
            header.getChildren().add(label(name, "classic-name", true));

            String contact = contactText(info);
            if (!contact.isEmpty()) {
                header.getChildren().add(label(contact, "classic-contact", true));
            }

            if (notEmpty(info.getSummary())) {
                header.getChildren().add(label(info.getSummary().trim(), "classic-summary", true));
            }

            sheet.getChildren().add(header);
        }

        for (Section section : resume.getSections()) {
            VBox block = new VBox(4);
            block.getStyleClass().add("classic-section");

            String title = section.getTitle() == null ? "" : section.getTitle().trim().toUpperCase(Locale.ROOT);
            block.getChildren().add(label(title, "resume-section-title", true));

            List<String> lines = section.getLines();
            for (int i = 0; i < lines.size(); i++) {
                String style = i == 0 ? "resume-line resume-line-primary" : "resume-line";
                block.getChildren().add(label(lines.get(i), style, true));
            }

            sheet.getChildren().add(block);
        }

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
        return String.join("  •  ", parts);
    }

    private boolean notEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
