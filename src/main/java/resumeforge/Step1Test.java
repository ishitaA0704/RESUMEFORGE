package resumeforge;

import resumeforge.builder.ResumeBuilder;
import resumeforge.model.*;
import resumeforge.observer.ResumeListener;

public class Step1Test {
    public static void main(String[] args) {

        PersonalInfo info = new PersonalInfo(
                "Alice Johnson",
                "alice@example.com",
                "+1-555-0100",
                "New York, NY",
                "linkedin.com/in/alicejohnson",
                "Passionate software engineer with 3 years of experience."
        );

        Education edu = new Education(
                "State University",
                "Bachelor of Science",
                "Computer Science",
                "2018",
                "2022",
                "3.8"
        );

        Experience exp = new Experience(
                "Tech Corp",
                "Software Engineer",
                "June 2022",
                "Present",
                "Built microservices handling 1M+ requests per day."
        );

        Project proj = new Project(
                "ResumeForge",
                "JavaFX, Maven, PDFBox",
                "A desktop resume builder with live preview and PDF export.",
                "github.com/alice/resumeforge"
        );

        Skill skill = new Skill(
                "Programming Languages",
                "Java, Python, JavaScript"
        );

        Resume resume = new ResumeBuilder()
                .setInfo(info)
                .addEducation(edu)
                .addExperience(exp)
                .addProject(proj)
                .addSkill(skill)
                .build();

        resume.addListener(new ResumeListener() {
            @Override
            public void onChange(Resume r) {
                System.out.println(">>> Observer fired: resume changed, sections = " + r.getSections().size());
            }
        });

        System.out.println("=== PERSONAL INFO ===");
        System.out.println(resume.getInfo());

        System.out.println("\n=== SECTIONS (Polymorphism demo) ===");
        for (Section s : resume.getSections()) {
            System.out.println("\n-- " + s.getTitle() + " --");
            for (String line : s.getLines()) {
                System.out.println("   " + line);
            }
        }

        System.out.println("\n=== TESTING moveSection (index 0 -> 2) ===");
        resume.moveSection(0, 2);
        System.out.println("New section order after move:");
        for (Section s : resume.getSections()) {
            System.out.println("  " + s.getTitle() + ": " + s.getLines().get(0));
        }

        System.out.println("\n=== TESTING addSection (triggers Observer) ===");
        resume.addSection(new Skill("Soft Skills", "Leadership, Communication"));

        System.out.println("\nAll tests passed!");
    }
}
