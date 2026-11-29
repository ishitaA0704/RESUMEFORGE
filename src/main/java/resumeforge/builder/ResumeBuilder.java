package resumeforge.builder;

import resumeforge.model.*;

public class ResumeBuilder {
    private Resume resume = new Resume();

    public ResumeBuilder setInfo(PersonalInfo info) {
        resume.setInfo(info);
        return this;
    }

    public ResumeBuilder addEducation(Education education) {
        resume.getSections().add(education);
        return this;
    }

    public ResumeBuilder addExperience(Experience experience) {
        resume.getSections().add(experience);
        return this;
    }

    public ResumeBuilder addProject(Project project) {
        resume.getSections().add(project);
        return this;
    }

    public ResumeBuilder addSkill(Skill skill) {
        resume.getSections().add(skill);
        return this;
    }

    public Resume build() {
        return resume;
    }
}
