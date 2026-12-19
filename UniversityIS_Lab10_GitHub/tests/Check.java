import java.util.Date;

public class Check {
    private static void reject(Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Ожидался отказ");
    }

    public static void main(String[] args) {
        University u = new University("ВГУ");
        Lecturer l = new Lecturer(1, "Иван", "ivan@example.org", "Математика");
        u.addEmployee(l);
        reject(() -> u.addEmployee(l));
        assert u.findEmployee(1) == l && Employee.getCounter() == 1;
        Institute i = new Institute("Кафедра", "Корпус 1");
        i.addResearcher(l);
        reject(() -> i.addResearcher(l));
        Course c = new Course(1, "Анализ", 2);
        l.addCourse(c);
        reject(() -> l.addCourse(c));
        reject(() -> new Course(2, "Курс", Float.NaN));
        reject(() -> new Project("Проект", new Date(2), new Date(1)));
        Project a = new Project("А", new Date(1), new Date(2));
        Project b = new Project("Б", new Date(1), new Date(2));
        reject(() -> l.joinProject(a, 0));
        l.joinProject(a, 20);
        l.joinProject(b, 40);
        reject(() -> l.joinProject(a, 10));
        assert a.getParticipants().size() == 1;
        assert a.getParticipants().get(0).getHours() == 20;
        assert b.getParticipants().get(0).getHours() == 40;
        System.out.println("Проверки модели пройдены.");
    }
}
