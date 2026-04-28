package OOPs.studentrecords;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Record System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student by Roll No");
            System.out.println("5. Save to File");
            System.out.println("6. Load from File");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();  // clear newline

            switch (choice) {
                case 1:
                    System.out.print("Enter roll no: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    Student s = new Student(roll, name, age);
                    manager.addStudent(s);
                    break;
                case 2:
                    manager.displayStudents();
                    break;
                case 3:
                    System.out.print("Enter roll no to search: ");
                    int sr = sc.nextInt();
                    manager.searchStudent(sr);
                    break;
                case 4:
                    System.out.print("Enter roll no to delete: ");
                    int dr = sc.nextInt();
                    manager.deleteStudent(dr);
                    break;
                case 5:
                    manager.saveToFile("students.txt");
                    break;
                case 6:
                    manager.loadFromFile("students.txt");
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}

