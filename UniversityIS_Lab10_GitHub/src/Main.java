import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {
    private static final String ENCODING = System.getProperty("app.encoding", "UTF-8");
    private final University university = new University("Учебный университет");
    private final List<Project> projects = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final Scanner input = new Scanner(System.in, ENCODING);

    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new PrintStream(System.out, true, ENCODING));
        Main app = new Main();
        app.demo();
        app.run();
    }

    private static Date date(String text) {
        try {
            return Date.from(LocalDate.parse(text).atStartOfDay(ZoneId.systemDefault()).toInstant());
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Введите существующую дату в формате ГГГГ-ММ-ДД.");
        }
    }

    private void demo() {
        Employee dean = new AdministrativeEmployee(101, "Ирина Белова", "belova@example.org");
        ResearchAssociate scientist = new ResearchAssociate(102, "Антон Орлов", "orlov@example.org", "Анализ данных");
        Lecturer lecturer = new Lecturer(103, "Анна Волкова", "volkova@example.org", "Моделирование");
        university.addEmployee(dean);
        university.addEmployee(scientist);
        university.addEmployee(lecturer);
        Faculty faculty = new Faculty("Факультет компьютерных наук", dean);
        Institute first = new Institute("Кафедра информационных систем", "Корпус 1, каб. 201");
        Institute second = new Institute("Кафедра анализа данных", "Корпус 1, каб. 305");
        first.addResearcher(lecturer);
        second.addResearcher(scientist);
        faculty.addInstitute(first);
        faculty.addInstitute(second);
        university.addFaculty(faculty);
        Course course = new Course(201, "Моделирование информационных систем", 4);
        lecturer.addCourse(course);
        courses.add(course);
        Project project = new Project("Электронный кампус", date("2026-09-01"), date("2027-06-30"));
        lecturer.joinProject(project, 40);
        projects.add(project);
    }

    private String read(String prompt) {
        System.out.print(prompt + ": ");
        String value = input.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Пустое значение.");
        return value;
    }

    private int number(String prompt) { return Integer.parseInt(read(prompt)); }

    private void run() {
        System.out.println("УНИВЕРСИТЕТСКАЯ ИНФОРМАЦИОННАЯ СИСТЕМА");
        System.out.println("Демонстрационные данные. Изменения действуют до выхода.");
        System.out.println(" 1  Структура университета       6  Создать проект");
        System.out.println(" 2  Добавить сотрудника          7  Назначить на проект");
        System.out.println(" 3  Список сотрудников           8  Создать курс");
        System.out.println(" 4  Назначить декана             9  Назначить преподавателя");
        System.out.println(" 5  Прикрепить к кафедре        10  Статистика");
        System.out.println("11  Проекты и нагрузка          12  Курсы и преподаватели");
        System.out.println(" 0  Выход");
        while (true) {
            try {
                int command = number("\nПункт меню");
                switch (command) {
                    case 0: return;
                    case 1: university.showStructure(); break;
                    case 2: addEmployee(); break;
                    case 3: employees(); break;
                    case 4: assignDean(); break;
                    case 5: institute().addResearcher(researcher()); break;
                    case 6: createProject(); break;
                    case 7: assignProject(); break;
                    case 8: createCourse(); break;
                    case 9: assignCourse(); break;
                    case 10: statistics(); break;
                    case 11: showProjects(); break;
                    case 12: showCourses(); break;
                    default: throw new IllegalArgumentException("Выберите пункт от 0 до 12.");
                }
                if (command == 2 || command >= 4 && command <= 9) System.out.println("Готово.");
            } catch (NumberFormatException ex) {
                System.out.println("Ошибка: проверьте формат числа.");
            } catch (IllegalArgumentException ex) {
                System.out.println("Ошибка: " + ex.getMessage());
            } catch (NoSuchElementException ex) {
                return;
            }
        }
    }

    private void employees() {
        for (Employee e : university.getEmployees()) {
            String role = e instanceof Lecturer ? "Преподаватель" :
                    e instanceof ResearchAssociate ? "Научный сотрудник" : "Администрация";
            System.out.println(e + " | " + role);
        }
    }

    private Employee employee() {
        Employee e = university.findEmployee(number("Код сотрудника (список в пункте 3)"));
        if (e == null) throw new IllegalArgumentException("Сотрудник не найден.");
        return e;
    }

    private ResearchAssociate researcher() {
        Employee e = employee();
        if (!(e instanceof ResearchAssociate))
            throw new IllegalArgumentException("Нужен научный сотрудник или преподаватель.");
        return (ResearchAssociate) e;
    }

    private Lecturer lecturer() {
        Employee e = employee();
        if (!(e instanceof Lecturer)) throw new IllegalArgumentException("Сотрудник не преподаватель.");
        return (Lecturer) e;
    }

    private int index(int size) {
        int position = number("Номер в списке");
        if (position < 1 || position > size) throw new IllegalArgumentException("Нет такого номера.");
        return position - 1;
    }

    private Institute institute() {
        List<Institute> items = new ArrayList<>();
        for (Faculty f : university.getFaculties())
            for (Institute i : f.getInstitutes()) {
                items.add(i);
                System.out.println(items.size() + ". " + i.getName());
            }
        return items.get(index(items.size()));
    }

    private void assignDean() {
        List<Faculty> items = university.getFaculties();
        for (int i = 0; i < items.size(); i++) System.out.println((i + 1) + ". " + items.get(i).getName());
        university.assignDean(items.get(index(items.size())), employee());
    }

    private void addEmployee() {
        int type = number("1 - администрация, 2 - научный сотрудник, 3 - преподаватель");
        if (type < 1 || type > 3) throw new IllegalArgumentException("Неизвестный тип сотрудника.");
        int code = number("Социальный код");
        if (university.findEmployee(code) != null) throw new IllegalArgumentException("Код уже занят.");
        String name = read("ФИО");
        String email = read("Email");
        if (type == 1) {
            university.addEmployee(new AdministrativeEmployee(code, name, email));
            return;
        }
        String field = read("Область исследований");
        ResearchAssociate r = type == 2 ? new ResearchAssociate(code, name, email, field)
                : new Lecturer(code, name, email, field);
        Institute department = institute();
        if (r instanceof Lecturer) ((Lecturer) r).addCourse(course());
        university.addEmployee(r);
        department.addResearcher(r);
    }

    private void createProject() {
        String name = read("Название проекта");
        Date start = date(read("Начало (ГГГГ-ММ-ДД)"));
        Date end = date(read("Окончание (ГГГГ-ММ-ДД)"));
        Project p = new Project(name, start, end);
        System.out.println("Первый участник проекта");
        researcher().joinProject(p, number("Часы"));
        projects.add(p);
    }

    private void assignProject() {
        for (int i = 0; i < projects.size(); i++)
            System.out.println((i + 1) + ". " + projects.get(i).getName());
        Project p = projects.get(index(projects.size()));
        ResearchAssociate r = researcher();
        int hours = number("Часы");
        r.joinProject(p, hours);
        System.out.println(r.getName() + " - проект [" + p.getName() + "], " + hours + " ч.");
    }

    private void showProjects() {
        for (Project p : projects) {
            System.out.printf("%s | %td.%<tm.%<tY - %td.%<tm.%<tY%n", p.getName(), p.getStart(), p.getEnd());
            for (Participation item : p.getParticipants())
                System.out.println("  " + item.getResearcher().getName() + " - " + item.getHours() + " ч.");
        }
    }

    private Course course() {
        for (Course c : courses) System.out.println(c);
        int id = number("ID курса");
        for (Course c : courses) if (c.getId() == id) return c;
        throw new IllegalArgumentException("Курс не найден.");
    }

    private void createCourse() {
        int id = number("ID нового курса");
        for (Course c : courses)
            if (c.getId() == id) throw new IllegalArgumentException("ID курса уже занят.");
        Course c = new Course(id, read("Название"), Float.parseFloat(read("Часов в неделю").replace(',', '.')));
        System.out.println("Первый преподаватель курса");
        lecturer().addCourse(c);
        courses.add(c);
    }

    private void assignCourse() {
        Course c = course();
        lecturer().addCourse(c);
    }

    private void showCourses() {
        for (Course c : courses) {
            System.out.println(c);
            for (Employee e : university.getEmployees())
                if (e instanceof Lecturer && ((Lecturer) e).getCourses().contains(c))
                    System.out.println("  " + e.getName());
        }
    }

    private void statistics() {
        int departments = 0;
        for (Faculty f : university.getFaculties()) departments += f.getInstitutes().size();
        System.out.printf("Факультетов: %d | Кафедр: %d | Сотрудников: %d | Проектов: %d | Курсов: %d%n",
                university.getFaculties().size(), departments, Employee.getCounter(), projects.size(), courses.size());
    }
}
