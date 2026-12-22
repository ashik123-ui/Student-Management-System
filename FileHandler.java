
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    static String fileName = "students.txt";

    // Save student details
    public static void saveStudents(ArrayList<student> students) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (student s : students) {

                bw.write(s.getId() + "|" +
                         s.getName() + "|" +
                         s.getAge() + "|" +
                         s.getDepartment());

                bw.newLine();
            }

            System.out.println("Data Saved Successfully!");

        } catch (IOException e) {
            System.out.println("Error Saving Data: " + e.getMessage());
        }
    }

    // Load student details
    public static ArrayList<student> loadStudents() {

        ArrayList<student> students = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String department = data[3];

                    student s = new student(id, name, age, department);

                    students.add(s);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error Loading Data: " + e.getMessage());
        }

        return students;
    }
}
