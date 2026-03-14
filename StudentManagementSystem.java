import java.util.*;

class Student {
    private final int rollNo;
    private String name;
    private String branch;
    private double cgpa;

    public Student(int rollNo, String name, String branch, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getBranch() { return branch; }
    public double getCgpa() { return cgpa; }

    public void setName(String name) { this.name = name; }
    public void setBranch(String branch) { this.branch = branch; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public void display() {
        System.out.println("Roll No: " + rollNo +
                ", Name: " + name +
                ", Branch: " + branch +
                ", CGPA: " + cgpa);
    }
}

public class StudentManagementSystem {

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> addStudent();

                case 2 -> viewStudents();

                case 3 -> searchStudent();

                case 4 -> updateStudent();

                case 5 -> deleteStudent();

                case 6 -> {
                    try (sc) {
                        System.out.println("Exiting program...");
                    }
                    return;
                }


                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        students.add(new Student(roll, name, branch, cgpa));

        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    private static void searchStudent() {

        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    private static void updateStudent() {

        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.getRollNo() == roll) {

                System.out.print("Enter new Name: ");
                s.setName(sc.nextLine());

                System.out.print("Enter new Branch: ");
                s.setBranch(sc.nextLine());

                System.out.print("Enter new CGPA: ");
                s.setCgpa(sc.nextDouble());

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    private static void deleteStudent() {

        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {

            Student s = it.next();

            if (s.getRollNo() == roll) {
                it.remove();
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }
}