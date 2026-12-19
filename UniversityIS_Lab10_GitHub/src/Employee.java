public abstract class Employee {
    private final int ssNo;
    private final String name;
    private final String email;
    private static int counter;

    protected Employee(int ssNo, String name, String email) {
        if (ssNo <= 0 || name.trim().isEmpty() || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"))
            throw new IllegalArgumentException("Проверьте код, имя и электронную почту.");
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
    }

    // Считаем зарегистрированных сотрудников после проверки уникальности кода.
    static void registered() { counter++; }
    public static int getCounter() { return counter; }
    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public String toString() { return ssNo + "  " + name + "  " + email; }
}
