package resumeforge.model;

import java.util.ArrayList;
import java.util.List;

public class Skill extends Section {
    private String category;
    private String items;

    public Skill(String category, String items) {
        super("Skills");
        this.category = category;
        this.items = items;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }

    @Override
    public List<String> getLines() {
        List<String> lines = new ArrayList<>();
        List<String> parts = new ArrayList<>();
        if (category != null && !category.trim().isEmpty()) {
            parts.add(category.trim());
        }
        if (items != null && !items.trim().isEmpty()) {
            parts.add(items.trim());
        }
        if (!parts.isEmpty()) {
            lines.add(String.join(": ", parts));
        }
        return lines;
    }
}
