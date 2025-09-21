import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static StudentDAO studentDAO = new StudentDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        studentDAO.addStudent(student);
    }

    private static void viewStudents() {
        List<Student> students = studentDAO.getAllStudents();
        System.out.println("\nID\tName\tEmail\tCourse");
        for (Student s : students) {
            System.out.printf("%d\t%s\t%s\t%s\n", s.getId(), s.getName(), s.getEmail(), s.getCourse());
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        System.out.print("Enter new course: ");
        String course = scanner.nextLine();

        Student student = new Student(id, name, email, course);
        studentDAO.updateStudent(student);
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        studentDAO.deleteStudent(id);
    }
}
