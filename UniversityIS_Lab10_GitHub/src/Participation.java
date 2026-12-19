public class Participation {
    private final ResearchAssociate researcher;
    private final Project project;
    private int hours;

    Participation(ResearchAssociate researcher, Project project, int hours) {
        this.researcher = researcher;
        this.project = project;
        setHours(hours);
    }

    public ResearchAssociate getResearcher() { return researcher; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }

    public void setHours(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными.");
        this.hours = hours;
    }
}
