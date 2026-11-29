package resumeforge.model;

import java.util.ArrayList;
import java.util.List;

public class Experience extends Section {
    private String company;
    private String role;
    private String startDate;
    private String endDate;
    private String description;

    public Experience(String company, String role, String startDate, String endDate, String description) {
        super("Experience");
        this.company = company;
        this.role = role;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
    }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public List<String> getLines() {
        List<String> lines = new ArrayList<>();
        lines.add(role + " at " + company);
        lines.add(startDate + " - " + endDate);
        if (description != null && !description.isEmpty()) {
            lines.add(description);
        }
        return lines;
    }
}
