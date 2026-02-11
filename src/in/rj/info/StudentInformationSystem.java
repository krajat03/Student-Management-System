package in.rj.info;

import java.util.Scanner;

import in.rj.manager.StudentManager;
import in.rj.valid.ValidationUtils;
import in.rj.frame.Student;


public class StudentInformationSystem {

    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        boolean loop = true;
        while (loop) {
            System.out.println("\n******************** STUDENT INFORMATION SYSTEM ********************");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> {
                    System.out.println("Thanks for using Student Information System!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n******************** ADD NEW STUDENT ********************");
        System.out.print("-> Enter Student Id: ");
        String stdId = scanner.nextLine().toUpperCase();

        while (manager.idExists(stdId)) {
            System.out.println("### Id already exists!");
            System.out.print("-> Enter Student Id: ");
            stdId = scanner.nextLine().toUpperCase();
        }

        System.out.print("-> Enter Student's Name: ");
        String name = scanner.nextLine();

        System.out.print("-> Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        while (!ValidationUtils.isValidAge(age)) {
            System.out.print("Invalid Age! Enter again: ");
            age = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.print("-> Enter Grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        while (!ValidationUtils.isValidGrade(grade)) {
            System.out.print("### Invalid Grade! ");
            System.out.print("-> Enter Grade: ");
            grade = scanner.nextDouble();
            scanner.nextLine();
        }

        System.out.print("-> Enter Contact: ");
        String contact = scanner.nextLine();

        Student student = new Student(stdId, name, age, grade, contact);
        manager.addStudent(student);

        System.out.println("Student added sucessfully!");
    }

    private static void viewAllStudents() {
        if (manager.getStudents().isEmpty()) {
            System.out.println("### No student found!");
            return;
        }
        System.out.println("\n**************************** ALL STUDENTS ****************************");
        System.out.printf("%-15s %-20s %-8s %-8s %-15s\n",
                "Student ID", "Name", "Age", "Grade", "Contact");
        System.out.println("-".repeat(70));

        for (Student student : manager.getStudents()) {
        	System.out.printf("%-15s %-20s %-8d %-8.2f %-15s\n",
                    student.getId(), student.getName(),
                    student.getAge(), student.getGrade(), student.getContact());
        }
    }

    private static void searchStudent() {
        System.out.println("\n**************************** STUDENT DETAILS ****************************");
        System.out.print("Enter Student Id: ");
        String id = scanner.nextLine().toUpperCase();

        Student student = manager.findStudent(id);
        if (student == null) {
            System.out.println("### Student not found!");
            return;
        }

        student.display();
    }

    private static void updateStudent() {
        System.out.print("\nEnter Student Id: ");
        String id = scanner.nextLine().toUpperCase();

        Student student = manager.findStudent(id);
        if (student == null) {
            System.out.println("### Student Id not found!");
            return;
        }

        boolean loop = true;
        while (loop) {
            System.out.println("\n1. Name\n2. Age\n3. Grade\n4. Contact\n5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("-> Enter Name: ");
                	student.setName(scanner.nextLine());
                }
                case 2 -> {
                    System.out.print("-> Enter Age : ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    
                    while(age < 0) {
                    	System.out.println("### Invalid age");
                    	System.out.print("-> Enter Age : ");
                    	age = scanner.nextInt();
                    }
                    student.setAge(age);
                }
                case 3 -> {
                	System.out.print("-> Enter Grade : ");
                    double grade = scanner.nextDouble();
                    scanner.nextLine();
                    
                    while(grade < 0 || grade > 100) {
                    	System.out.println("### Invalid grade");
                    	System.out.print("-> Enter Grade : ");
                    	grade = scanner.nextDouble();
                    }
                    student.setGrade(grade);
                }
                case 4 -> {
                    System.out.print("-> Enter Contact: ");
                	student.setContact(scanner.nextLine());
                }
                case 5 -> {
                    System.out.println("Saving updates...");
                	loop = false;
                }
                default -> System.out.println("Invalid choice! Please try again");
            }
        }
    }
}
