import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void addCourse(Course course) {
        for (Course c : courses)
            if (c.getId() == course.getId()) throw new IllegalArgumentException("Курс уже назначен.");
        courses.add(course);
    }

    public List<Course> getCourses() { return java.util.Collections.unmodifiableList(new ArrayList<>(courses)); }
}
