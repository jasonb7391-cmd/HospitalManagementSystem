public class Person {
    private static int idGenerator = 1;

    protected int id;
    private String name;
    private int age;

    public Person() {
        id = idGenerator;
        idGenerator++;
        name = "Unknown";
        age = 0;
    }

    public Person(String name, int age) {
        this();
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setAge(int age) {
        if (age < 0 || age > 120) {
            return false;
        }
        this.age = age;
        return true;
    }

    String getShortInfo() {
        return "ID " + id + " " + name;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
