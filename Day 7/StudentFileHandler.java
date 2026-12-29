import java.io.*;
import java.util.ArrayList;

public class StudentFileHandler {

    private static final String FILE_NAME = "students.txt";

    public static void saveStudents(ArrayList<Student> students) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                writer.write(s.getId() + "," +
                        s.getName() + "," +
                        s.getGpa());

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving students!");
        }
    }

    public static void loadStudents(ArrayList<Student> students) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", 3);

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double gpa = Double.parseDouble(data[2]);

                students.add(new Student(id, name, gpa));
            }

        } catch (IOException | NumberFormatException |
                 ArrayIndexOutOfBoundsException e) {

            System.out.println("Error loading student records!");
        }
    }
}