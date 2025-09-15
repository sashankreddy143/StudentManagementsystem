package studentdata;

import java.util.Scanner;

public class StudentMain {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    sms.addStudent(new Student(id, name, age, course, marks));
                    System.out.println("Student Added!");
                    break;

                case 2:
                    sms.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int sid = sc.nextInt();
                    Student s = sms.searchStudent(sid);
                    if (s != null) System.out.println(s);
                    else System.out.println("Student not found.");
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int did = sc.nextInt();
                    if (sms.deleteStudent(did))
                        System.out.println("Student deleted.");
                    else
                        System.out.println("Student not found.");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
