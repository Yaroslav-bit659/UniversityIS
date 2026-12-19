public class Course {
    private final String name;
    private final int id;
    private final float hours;

    public Course(int id, String name, float hours) {
        if (id <= 0 || name.trim().isEmpty() || !Float.isFinite(hours) || hours <= 0 || hours > 168)
            throw new IllegalArgumentException("Проверьте номер курса, название и часы в неделю (до 168).");
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public float getHours() { return hours; }
    public String toString() { return id + "  " + name + " (" + hours + " ч/нед.)"; }
}
