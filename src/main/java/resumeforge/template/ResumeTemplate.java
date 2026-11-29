package resumeforge.template;

import javafx.scene.Node;
import resumeforge.model.Resume;

public interface ResumeTemplate {
    String getName();
    Node render(Resume resume);
}
