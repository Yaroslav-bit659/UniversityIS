import java.util.ArrayList;
import java.util.List;

public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();

    public University(String name) { this.name = name; }
    public String getName() { return name; }
    public List<Faculty> getFaculties() { return java.util.Collections.unmodifiableList(new ArrayList<>(faculties)); }
    public List<Employee> getEmployees() { return java.util.Collections.unmodifiableList(new ArrayList<>(employees)); }

    public void addFaculty(Faculty faculty) {
        for (Faculty f : faculties)
            if (f.getName().equalsIgnoreCase(faculty.getName()) || f.getDean() == faculty.getDean())
                throw new IllegalArgumentException("Факультет или декан уже указан.");
        faculties.add(faculty);
    }

    public void assignDean(Faculty faculty, Employee employee) {
        for (Faculty f : faculties)
            if (f != faculty && f.getDean() == employee)
                throw new IllegalArgumentException("Сотрудник уже возглавляет другой факультет.");
        faculty.setDean(employee);
    }

    public void addEmployee(Employee employee) {
        if (findEmployee(employee.getSsNo()) != null)
            throw new IllegalArgumentException("Такой социальный код уже занят.");
        employees.add(employee);
        Employee.registered();
    }

    public Employee findEmployee(int ssNo) {
        for (Employee e : employees)
            if (e.getSsNo() == ssNo) return e;
        return null;
    }

    public void showStructure() {
        System.out.println(name);
        for (Faculty f : faculties) {
            System.out.println(f.getName() + " | Декан: " + f.getDean().getName());
            for (Institute i : f.getInstitutes()) {
                System.out.println("  " + i.getName() + " - " + i.getAddress());
                for (ResearchAssociate r : i.getResearchers())
                    System.out.println("    " + r.getName() + " (" + r.getFieldOfStudy() + ")");
            }
        }
    }
}
