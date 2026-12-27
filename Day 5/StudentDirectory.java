
import java.util.*;

public class StudentDirectory {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        HashMap<Integer, Student> studentMap = new HashMap<>();

        HashSet<Integer> studentIds = new HashSet<>();

        addStudent(students, studentMap, studentIds,
                   new Student(101, "Aryan", 8.5));

        addStudent(students, studentMap, studentIds,
                   new Student(102, "Rahul", 9.1));

        addStudent(students, studentMap, studentIds,
                   new Student(103, "Sejal", 8.9));

        System.out.println("Student Directory:");
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\nSearching Student:");
        Student found = studentMap.get(102);

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Student not found");
        }

        int removeId = 101;

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student s = iterator.next();

            if (s.getId() == removeId) {
                iterator.remove();
                studentMap.remove(removeId);
                studentIds.remove(removeId);
                break;
            }
        }

        System.out.println("\nAfter Removing Student:");
        for (Student s : students) {
            System.out.println(s);
        }

        Collections.sort(students);

        System.out.println("\nSorted by GPA (Ascending):");
        for (Student s : students) {
            System.out.println(s);
        }

        students.sort(
            Comparator.comparingDouble(Student::getGpa).reversed()
        );

        System.out.println("\nSorted by GPA (Descending):");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static void addStudent(
        ArrayList<Student> students,
        HashMap<Integer, Student> studentMap,
        HashSet<Integer> studentIds,
        Student student
    ) {

        if (studentIds.contains(student.getId())) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        studentMap.put(student.getId(), student);
        studentIds.add(student.getId());
    }
}
