
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<student> students = FileHandler.loadStudents();

    // Safe integer input
    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.");
            }
        }
    }

    public static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    public static void main(String[] args) {

        System.out.println("Previous Records Loaded: " + students.size());

        int choice;

        do {
            System.out.println("\n===============================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("----------------------------------");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1: {
                    int id = readInt("Enter ID: ");

                    if (id <= 0) {
                        System.out.println("ID must be positive!");
                        break;
                    }

                    boolean exists = false;

                    for (student st : students) {
                        if (st.getId() == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("ID Already Exists!");
                        break;
                    }

                    String name = readText("Enter Name: ");
                    int age = readInt("Enter Age: ");

                    if (age <= 0 || age > 120) {
                        System.out.println("Enter a valid age!");
                        break;
                    }

                    String department = readText("Enter Department: ");

                    students.add(new student(id, name, age, department));
                    FileHandler.saveStudents(students);

                    System.out.println("Student Added Successfully!");
                    break;
                }

                case 2: {
                    if (students.isEmpty()) {
                        System.out.println("No Records Found!");
                    } else {
                        System.out.println("\n===== STUDENT DETAILS =====");

                        for (student st : students) {
                            st.display();
                            System.out.println("----------------------");
                        }
                    }
                    break;
                }

                case 3: {
                    int searchId = readInt("Enter ID to Search: ");
                    boolean found = false;

                    for (student st : students) {
                        if (st.getId() == searchId) {
                            System.out.println("\nStudent Found!");
                            st.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;
                }

                case 4: {
                    int updateId = readInt("Enter ID to Update: ");
                    boolean found = false;

                    for (student st : students) {
                        if (st.getId() == updateId) {

                            String name = readText("Enter New Name: ");
                            int age = readInt("Enter New Age: ");

                            if (age <= 0 || age > 120) {
                                System.out.println("Invalid Age! Update Cancelled.");
                                found = true;
                                break;
                            }

                            String department = readText("Enter New Department: ");

                            st.setName(name);
                            st.setAge(age);
                            st.setDepartment(department);

                            FileHandler.saveStudents(students);
                            System.out.println("Student Updated Successfully!");

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;
                }

                case 5: {
                    int deleteId = readInt("Enter ID to Delete: ");
                    boolean found = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getId() == deleteId) {
                            students.remove(i);
                            FileHandler.saveStudents(students);

                            System.out.println("Student Deleted Successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;
                }

                case 6:
                    System.out.println("Thank You!");
                    System.out.println("Application Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice! Select 1 to 6.");
            }

        } while (choice != 6);

        sc.close();
    }
}
