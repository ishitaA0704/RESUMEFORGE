package resumeforge.model;

import resumeforge.observer.ResumeListener;
import java.util.ArrayList;
import java.util.List;

public class Resume {
    private PersonalInfo info;
    private List<Section> sections = new ArrayList<>();
    private List<ResumeListener> listeners = new ArrayList<>();

    public PersonalInfo getInfo() { return info; }
    public void setInfo(PersonalInfo info) { this.info = info; }

    public List<Section> getSections() { return sections; }
    public void setSections(List<Section> sections) { this.sections = sections; }

    public void addSection(Section section) {
        sections.add(section);
        notifyChange();
    }

    public void removeSection(Section section) {
        sections.remove(section);
        notifyChange();
    }

    public void moveSection(int from, int to) {
        Section section = sections.remove(from);
        sections.add(to, section);
        notifyChange();
    }

    public void addListener(ResumeListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ResumeListener listener) {
        listeners.remove(listener);
    }

    public void notifyChange() {
        for (ResumeListener listener : listeners) {
            listener.onChange(this);
        }
    }
}
