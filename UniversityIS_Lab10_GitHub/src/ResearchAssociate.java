public class ResearchAssociate extends Employee {
    private final String fieldOfStudy;

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        if (fieldOfStudy.trim().isEmpty()) throw new IllegalArgumentException("Укажите область исследований.");
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() { return fieldOfStudy; }

    public void joinProject(Project project, int hours) {
        project.addParticipant(this, hours);
    }
}
