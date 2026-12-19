import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {
    private final String name;
    private final Date start;
    private final Date end;
    private final List<Participation> participants = new ArrayList<>();

    public Project(String name, Date start, Date end) {
        if (name.trim().isEmpty() || end.before(start))
            throw new IllegalArgumentException("Проверьте название и порядок дат проекта.");
        this.name = name;
        this.start = new Date(start.getTime());
        this.end = new Date(end.getTime());
    }

    public String getName() { return name; }
    public Date getStart() { return new Date(start.getTime()); }
    public Date getEnd() { return new Date(end.getTime()); }
    public List<Participation> getParticipants() { return java.util.Collections.unmodifiableList(new ArrayList<>(participants)); }

    public void addParticipant(ResearchAssociate researcher, int hours) {
        for (Participation p : participants)
            if (p.getResearcher().getSsNo() == researcher.getSsNo())
                throw new IllegalArgumentException("Сотрудник уже участвует в проекте.");
        participants.add(new Participation(researcher, this, hours));
    }
}
