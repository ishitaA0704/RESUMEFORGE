package resumeforge.model;

import java.util.ArrayList;
import java.util.List;

public class Project extends Section {
    private String projectName;
    private String technologies;
    private String description;
    private String link;

    public Project(String projectName, String technologies, String description, String link) {
        super("Projects");
        this.projectName = projectName;
        this.technologies = technologies;
        this.description = description;
        this.link = link;
    }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getTechnologies() { return technologies; }
    public void setTechnologies(String technologies) { this.technologies = technologies; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    @Override
    public List<String> getLines() {
        List<String> lines = new ArrayList<>();
        lines.add(projectName);
        if (technologies != null && !technologies.isEmpty()) {
            lines.add("Tech: " + technologies);
        }
        if (description != null && !description.isEmpty()) {
            lines.add(description);
        }
        if (link != null && !link.isEmpty()) {
            lines.add(link);
        }
        return lines;
    }
}
