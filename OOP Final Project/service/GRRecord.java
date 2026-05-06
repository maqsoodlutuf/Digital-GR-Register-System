package service;

import model.Student;
import java.util.ArrayList;

public class GRRecord {

    private ArrayList<Student> students = new ArrayList<>();

    // add student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully.");
    }

    // search student by GR number
    public void searchStudent(int grNo) {
        for (Student s : students) {
            if (s.getGrNo() == grNo) {
                System.out.println("Found Record:");
                System.out.println("GR No: " + s.getGrNo());
                System.out.println("Name: " + s.getName());
                System.out.println("Class: " + s.getClassName());
                System.out.println("Father: " + s.getFatherName());
                return;
            }
        }
        System.out.println("Record not found.");
    }

    // display all students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        for (Student s : students) {
            System.out.println("------------------");
            System.out.println("GR No: " + s.getGrNo());
            System.out.println("Name: " + s.getName());
            System.out.println("Class: " + s.getClassName());
            System.out.println("Father: " + s.getFatherName());
        }
    }

    // delete student
        public void deleteStudent(int grNo) {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getGrNo() == grNo) {
                    students.remove(i);
                    System.out.println("Record deleted.");
                    return;
                }
            }
            System.out.println("Record not found.");
        }

    // getter for file handling later
    public ArrayList<Student> getAllStudents() {
        return students;
    }
}