package resumeforge.model;

import java.util.ArrayList;
import java.util.List;

public class Education extends Section {
    private String institution;
    private String degree;
    private String field;
    private String startYear;
    private String endYear;
    private String gpa;

    public Education(String institution, String degree, String field, String startYear, String endYear, String gpa) {
        super("Education");
        this.institution = institution;
        this.degree = degree;
        this.field = field;
        this.startYear = startYear;
        this.endYear = endYear;
        this.gpa = gpa;
    }

    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getField() { return field; }
    public void setField(String field) { this.field = field; }

    public String getStartYear() { return startYear; }
    public void setStartYear(String startYear) { this.startYear = startYear; }

    public String getEndYear() { return endYear; }
    public void setEndYear(String endYear) { this.endYear = endYear; }

    public String getGpa() { return gpa; }
    public void setGpa(String gpa) { this.gpa = gpa; }

    @Override
    public List<String> getLines() {
        List<String> lines = new ArrayList<>();
        addLine(lines, join(" in ", degree, field));
        addLine(lines, join("  |  ", institution, join(" - ", startYear, endYear)));
        if (gpa != null && !gpa.trim().isEmpty()) {
            lines.add("GPA: " + gpa.trim());
        }
        return lines;
    }

    private void addLine(List<String> lines, String line) {
        if (!line.isEmpty()) {
            lines.add(line);
        }
    }

    private String join(String separator, String... values) {
        List<String> parts = new ArrayList<>();
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                parts.add(value.trim());
            }
        }
        return String.join(separator, parts);
    }
}
