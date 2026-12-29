import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {

        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Student s : students) {
                if (s.getId() == id) {
                    throw new IllegalArgumentException(
                            "Student ID already exists!");
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty() || name.contains(",")) {
                throw new IllegalArgumentException(
                        "Invalid student name!");
            }

            System.out.print("Enter GPA: ");
            double gpa = Double.parseDouble(sc.nextLine());

            if (gpa < 0 || gpa > 10) {
                throw new IllegalArgumentException(
                        "GPA must be between 0 and 10!");
            }

            students.add(new Student(id, name, gpa));

            StudentFileHandler.saveStudents(students);

            System.out.println("Student added successfully!");

        } catch(IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    public static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Student s : students) {

            if (s.getId() == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine().trim();

                System.out.print("Enter New GPA: ");
                double gpa = Double.parseDouble(sc.nextLine());

                if (name.isEmpty() || name.contains(",") ||
                        gpa < 0 || gpa > 10) {
                    System.out.println("Invalid details!");
                    return;
                }

                s.setName(name);
                s.setGpa(gpa);

                StudentFileHandler.saveStudents(students);

                System.out.println("Student updated!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean removed = students.removeIf(
                s -> s.getId() == id
        );

        if (removed) {
            StudentFileHandler.saveStudents(students);
            System.out.println("Student deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void sortStudents() {

        students.sort(
                Comparator.comparingDouble(Student::getGpa)
                        .reversed()
        );

        System.out.println("Students sorted by GPA!");
        viewStudents();
    }

    public static void main(String[] args) {

        StudentFileHandler.loadStudents(students);

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by GPA");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        sortStudents();
                        break;

                    case 7:
                        StudentFileHandler.saveStudents(students);
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}