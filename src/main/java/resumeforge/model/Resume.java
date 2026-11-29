package resumeforge.model;

import resumeforge.observer.ResumeListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Resume {
    private PersonalInfo info = new PersonalInfo();
    private List<Section> sections = new ArrayList<>();
    private List<ResumeListener> listeners = new ArrayList<>();

    public PersonalInfo getInfo() {
        return info;
    }

    public void setInfo(PersonalInfo info) {
        this.info = Objects.requireNonNull(info, "Personal info is required");
        notifyChange();
    }

    public List<Section> getSections() {
        return Collections.unmodifiableList(sections);
    }

    public void setSections(List<Section> sections) {
        List<Section> updatedSections = new ArrayList<>();
        for (Section section : Objects.requireNonNull(sections, "Sections are required")) {
            updatedSections.add(Objects.requireNonNull(section, "Section is required"));
        }
        this.sections = updatedSections;
        notifyChange();
    }

    public void addSection(Section section) {
        sections.add(Objects.requireNonNull(section, "Section is required"));
        notifyChange();
    }

    public void removeSection(Section section) {
        if (sections.remove(section)) {
            notifyChange();
        }
    }

    public void moveSection(int from, int to) {
        if (from < 0 || to < 0 || from >= sections.size() || to >= sections.size() || from == to) {
            return;
        }
        Section section = sections.remove(from);
        sections.add(to, section);
        notifyChange();
    }

    public void addListener(ResumeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(Objects.requireNonNull(listener, "Listener is required"));
        }
    }

    public void removeListener(ResumeListener listener) {
        listeners.remove(listener);
    }

    public void notifyChange() {
        for (ResumeListener listener : new ArrayList<>(listeners)) {
            listener.onChange(this);
        }
    }
}
