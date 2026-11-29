package resumeforge.builder;

import resumeforge.model.PersonalInfo;
import resumeforge.model.Resume;
import resumeforge.model.Section;

public class ResumeBuilder {
    private Resume resume = new Resume();

    public ResumeBuilder setInfo(PersonalInfo info) {
        resume.setInfo(info);
        return this;
    }

    public ResumeBuilder addSection(Section section) {
        resume.getSections().add(section);
        return this;
    }

    public Resume build() {
        return resume;
    }
}
