package resumeforge.model;

import java.util.List;

public abstract class Section {
    private String title;

    public Section(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public abstract List<String> getLines();

    @Override
    public String toString() {
        return "[" + title + "] " + getLines();
    }
}
