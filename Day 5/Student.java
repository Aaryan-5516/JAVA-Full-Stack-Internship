
public class Student implements Comparable<Student> {

    private int id;
    private String name;
    private double gpa;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", GPA: " + gpa;
    }
}
