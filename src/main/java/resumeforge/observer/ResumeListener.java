package resumeforge.observer;

import resumeforge.model.Resume;

public interface ResumeListener {
    void onChange(Resume resume);
}
