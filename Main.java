import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("   STUDENT REGISTRATION SYSTEM (JDBC)   ");
        System.out.println("===========================================\n");

        while (true) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choiceInput = sc.nextLine();

            int ch;
            try {
                ch = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.\n");
                continue;
            }

            switch (ch) {

                case 1:
                    System.out.println("\n--- Add New Student ---");
                    System.out.print("Name   : ");
                    String name = sc.nextLine();

                    System.out.print("Email  : ");
                    String email = sc.nextLine();

                    System.out.print("Course : ");
                    String course = sc.nextLine();

                    System.out.print("Age    : ");
                    String ageInput = sc.nextLine();
                    int age;

                    try {
                        age = Integer.parseInt(ageInput);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Age must be a number.\n");
                        break;
                    }

                    dao.addStudent(name, email, course, age);
                    System.out.println();
                    break;

                case 2:
                    System.out.println("\n--- Student List ---");
                    dao.viewStudents();
                    System.out.println();
                    break;

                case 3:
                    System.out.println("\n--- Update Student Course ---");
                    System.out.print("Student ID : ");
                    int idUpdate = Integer.parseInt(sc.nextLine());

                    System.out.print("New Course : ");
                    String newCourse = sc.nextLine();

                    dao.updateStudent(idUpdate, newCourse);
                    System.out.println();
                    break;

                case 4:
                    System.out.println("\n--- Delete Student ---");
                    System.out.print("Student ID : ");
                    int idDelete = Integer.parseInt(sc.nextLine());

                    dao.deleteStudent(idDelete);
                    System.out.println();
                    break;

                case 5:
                    System.out.println("\nThank you for using Student Registration System.");
                    System.out.println("Exiting application...\n");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice. Please select 1–5.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("----------- MENU -----------");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.println("----------------------------");
    }
}
