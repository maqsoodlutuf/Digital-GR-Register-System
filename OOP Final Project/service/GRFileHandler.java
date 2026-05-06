package service;

import model.Student;
import java.io.*;
import java.util.ArrayList;

public class GRFileHandler {

    private String fileName = "gr_records.txt";

    // save data to file
    public void saveToFile(ArrayList<Student> students) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));

            for (Student s : students) {
                bw.write(s.getGrNo() + "," +
                         s.getName() + "," +
                         s.getClassName() + "," +
                         s.getFatherName());
                bw.newLine();
            }

            bw.close();
            System.out.println("Data saved to file.");

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    // load data from file
    public ArrayList<Student> loadFromFile() {
        ArrayList<Student> students = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Student s = new Student(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    data[3]
                );

                students.add(s);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("No file found or error reading file.");
        }

        return students;
    }
}