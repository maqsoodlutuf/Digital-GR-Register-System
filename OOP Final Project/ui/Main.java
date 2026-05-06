package ui;

import model.Student;
import service.GRRecord;
import service.GRFileHandler;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GRRecord record = new GRRecord();
        GRFileHandler file = new GRFileHandler();

        // load existing data
        record.getAllStudents().addAll(file.loadFromFile());

        while (true) {

            System.out.println("\n--- GR SYSTEM MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Display All");
            System.out.println("4. Delete Student");
            System.out.println("5. Save & Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("GR No: ");
                int gr = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Class: ");
                String cls = sc.nextLine();

                System.out.print("Father Name: ");
                String father = sc.nextLine();

                record.addStudent(new Student(gr, name, cls, father));
                file.saveToFile(record.getAllStudents());

            } 
            else if (choice == 2) {

                System.out.print("Enter GR No: ");
                int gr = sc.nextInt();

                record.searchStudent(gr);

            } 
            else if (choice == 3) {

                record.displayAllStudents();

            } 
            else if (choice == 4) {

                System.out.print("Enter GR No: ");
                int gr = sc.nextInt();

                record.deleteStudent(gr);
                file.saveToFile(record.getAllStudents());

            } 
            else if (choice == 5) {

                file.saveToFile(record.getAllStudents());
                System.out.println("Exiting...");
                break;

            } 
            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}