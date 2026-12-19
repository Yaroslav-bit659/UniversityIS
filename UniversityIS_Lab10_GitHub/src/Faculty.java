import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Faculty {
    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = Objects.requireNonNull(dean);
    }

    public String getName() { return name; }
    public void setDean(Employee dean) { this.dean = Objects.requireNonNull(dean); }
    public Employee getDean() { return dean; }
    public List<Institute> getInstitutes() { return java.util.Collections.unmodifiableList(new ArrayList<>(institutes)); }

    public void addInstitute(Institute institute) {
        if (institutes.contains(institute)) throw new IllegalArgumentException("Кафедра уже добавлена.");
        institutes.add(institute);
    }
}
